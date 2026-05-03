package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.dtos.BingoDto;
import br.ufms.cpcx.api.bingo.models.BingoModel;
import br.ufms.cpcx.api.bingo.models.RoundModel;
import br.ufms.cpcx.api.bingo.models.assembler.BingoRepresentationModelAssembler;
import br.ufms.cpcx.api.bingo.services.BingoFacade;
import br.ufms.cpcx.api.bingo.services.BingoService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/bingo")
public class BingoController {
    final BingoFacade bingoFacade;
    final BingoService bingoService;
    final BingoRepresentationModelAssembler bingoModelAssembler;
    final PagedResourcesAssembler<BingoModel> pagedResourcesAssembler;
    final Pageable pageable = PageRequest.of(0, 10);

    public BingoController(BingoFacade bingoFacade, BingoService bingoService, BingoRepresentationModelAssembler bingoModelAssembler, PagedResourcesAssembler<BingoModel> pagedResourcesAssembler) {
        this.bingoFacade = bingoFacade;
        this.bingoService = bingoService;
        this.bingoModelAssembler = bingoModelAssembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }


   /* @PostMapping
    public ResponseEntity<EntityModel<BingoModel>> saveBingo(@RequestBody @Valid BingoDto bingoDto){
        var bingoModel = new BingoModel();
        BeanUtils.copyProperties(bingoDto, bingoModel);

        bingoModel = bingoFacade.bingoSave(bingoModel);

        EntityModel<BingoModel> entityModel = bingoModelAssembler.toModel(bingoModel)
                .add(linkTo(methodOn(BingoController.class).getAllBingo(pageable)).withRel("all games"));
        return ResponseEntity.status(HttpStatus.CREATED).body(entityModel);
    }*/

    @PostMapping
    public ResponseEntity<EntityModel<BingoModel>> saveBingo(@RequestBody @Valid BingoDto bingoDto){
        var saved = bingoFacade.bingoSave(bingoDto);
        EntityModel<BingoModel> entityModel = bingoModelAssembler.toModel(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(entityModel);

    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<BingoModel>> bingoUpdate(@PathVariable(value = "id") Long id, @RequestBody @Valid BingoDto bingoDto, Errors errors) {
        if (errors.hasErrors()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, errors.toString());
        }

        Optional<BingoModel> bingoModelOptional = bingoFacade.bingoFindById(id);
        if (!bingoModelOptional.isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Game not found.");
        }

        var updated = bingoFacade.bingoUpdate(id, bingoDto);
        EntityModel<BingoModel> entityModel = bingoModelAssembler.toModel(updated);
        return ResponseEntity.ok(entityModel);
    }

    /*@PutMapping("/{id}")
    public ResponseEntity<BingoModel> bingoUpdate(@PathVariable(value = "id") Long id, @RequestBody @Valid BingoDto bingoDto) {
        var updated = bingoFacade.bingoUpdate(id, bingoDto);
        return ResponseEntity.ok(updated);
    }
*/
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteBingo(@PathVariable(value = "id") Long id) {
        Optional<BingoModel> bingoModelOptional = bingoFacade.bingoFindById(id);
        if(!bingoModelOptional.isPresent()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bingo not found");
        }
        bingoFacade.deleteBingo(bingoModelOptional.get().getId());
        return ResponseEntity.status(HttpStatus.OK).body("Bingo deleted successfully.");
    }

    /// IMPLEMENTAÇÃO DO START E FINISH

    @PatchMapping("/{id}/start")
    public ResponseEntity<BingoModel> startBingo(@PathVariable Long id) {
        return ResponseEntity.ok(bingoFacade.startBingo(id));
    }

    @PatchMapping("/{id}/finish")
    public ResponseEntity<BingoModel> finishBingo(@PathVariable Long id) {
        return ResponseEntity.ok(bingoFacade.finishBingo(id));
    }


    @GetMapping
    public ResponseEntity<PagedModel<EntityModel<BingoModel>>> getAllBingo (@PageableDefault (page = 0, size = 10,
            sort = "id", direction = Sort.Direction. ASC) Pageable pageable) {
        var page = bingoFacade.bingoFindAll(pageable);
        PagedModel<EntityModel<BingoModel>> collModel = pagedResourcesAssembler.toModel(page, bingoModelAssembler);
        return new ResponseEntity<>(collModel, HttpStatus.OK);

        //return ResponseEntity.ok(collModel);

        //PagedModel<BingoModel> pagedModel = new PagedModel(page);
        //return ResponseEntity.status(HttpStatus.OK).body(bingoFacade.bingoFindAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<BingoModel>> getBingoById(@PathVariable(value = "id") Long id) {
        return bingoFacade.bingoFindById(id)
                .map(bingoModel -> {
                    EntityModel<BingoModel> entityModel = bingoModelAssembler.toModel(bingoModel)
                            .add(linkTo(methodOn(BingoController.class).getBingoById(id)).withRel("all games"));
                    return ResponseEntity.ok(entityModel);
                })
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found"));
    }

    /*@GetMapping("/{id}/rounds")
    public ResponseEntity<List<RoundModel>> getRounds(@PathVariable Long id) {

        var bingo = bingoFacade.bingoFindById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found"));

        return ResponseEntity.ok(bingo.getRounds());
    }*/



    @GetMapping("/{id}/rounds")
    public ResponseEntity<List<RoundModel>> getRoundsByBingo(@PathVariable Long id) {
        Optional<BingoModel> bingoOptional = bingoFacade.bingoFindById(id);
        if (!bingoOptional.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found");
        }
        // Atenção: rounds pode ser LAZY. Se houver LazyInitializationException,
        // implemente um metodo no facade/repository que faça fetch join.
        List<RoundModel> rounds = bingoOptional.get().getRounds();
        return ResponseEntity.ok(rounds);
    }

    @GetMapping("/search")
    public ResponseEntity<List<BingoModel>> search(@RequestParam("title") String title) {
        return ResponseEntity.ok(bingoService.searchByTitle(title));
    }




    /*@GetMapping("/{id}")
    public ResponseEntity<EntityModel<BingoModel>> getBingoById(@PathVariable(value = "id") Long id) {
        Optional<BingoModel> bingoModelOptional = bingoFacade.bingoFindById(id);
        if(!bingoModelOptional.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found");
        }

        bingoModelOptional.get().add( linkTo(methodOn(BingoController. class).getBingoById(id)).withSelfRel());

        return ResponseEntity.status(HttpStatus.OK).body(bingoModelOptional.get());
    }*/

    /*@GetMapping("/search/{bingo}")
    public ResponseEntity<PagedModel<BingoModel>> findBingosByTitleAndFilters(@PathVariable String title,
                                                                             @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        var bingoDto = new BingoDto();
        bingoDto.setTitle(title);

        var page = bingoFacade.findBingosByTitleAndFilters(bingoDto, pageable);
        PagedModel<BingoModel> collModel = pagedResourcesAssembler.toModel(page, gameModelAssembler);

        return new ResponseEntity<>(collModel, HttpStatus.OK);
    }*/

}
