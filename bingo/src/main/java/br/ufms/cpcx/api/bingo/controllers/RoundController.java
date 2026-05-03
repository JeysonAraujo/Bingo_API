package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.dtos.RoundDto;
import br.ufms.cpcx.api.bingo.models.RoundModel;
import br.ufms.cpcx.api.bingo.models.assembler.RoundRepresentationModelAssembler;
import br.ufms.cpcx.api.bingo.services.RoundFacade;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/rounds")
public class RoundController {
    private final RoundFacade roundFacade;
    private final RoundRepresentationModelAssembler assembler;
    private final PagedResourcesAssembler<RoundModel> pagedResourcesAssembler;


    public RoundController(RoundFacade roundFacade,
                           RoundRepresentationModelAssembler assembler,
                           PagedResourcesAssembler<RoundModel> pagedResourcesAssembler) {
        this.roundFacade = roundFacade;
        this.assembler = assembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }


    @PostMapping("/bingo/{bingoId}")
    public ResponseEntity<EntityModel<RoundModel>> saveRound(@PathVariable Long bingoId, @Valid @RequestBody RoundDto roundDto){
        var saved = roundFacade.saveRound(bingoId, roundDto);
        EntityModel<RoundModel> model = assembler.toModel(saved)
                .add(linkTo(methodOn(RoundController.class).getAllRounds(null)).withRel("all rounds"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }


    @PatchMapping("/{roundId}/start")
    public ResponseEntity<EntityModel<RoundModel>> startRound(@PathVariable Long roundId){
        var started = roundFacade.startRound(roundId);
        EntityModel<RoundModel> model = assembler.toModel(started);
        return ResponseEntity.ok(model);
    }


    @PatchMapping("/{roundId}/finish")
    public ResponseEntity<EntityModel<RoundModel>> finishRound(@PathVariable Long roundId) {
        var finished = roundFacade.finishRound(roundId);
        EntityModel<RoundModel> model = assembler.toModel(finished);
        return ResponseEntity.ok(model);
    }


    @PutMapping("/{roundId}")
    public ResponseEntity<EntityModel<RoundModel>> updateRound(@PathVariable Long roundId, @RequestBody RoundDto roundDto){
        var updated = roundFacade.updateRound(roundId, roundDto);
        EntityModel<RoundModel> model = assembler.toModel(updated);
        return ResponseEntity.ok(model);
    }


    @GetMapping
    public ResponseEntity<PagedModel<EntityModel<RoundModel>>> getAllRounds(@PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable){
        var page = roundFacade.roundFindAll(pageable);
        PagedModel<EntityModel<RoundModel>> collModel = pagedResourcesAssembler.toModel(page, assembler);
        return ResponseEntity.ok(collModel);
    }


    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<RoundModel>> roundFindById(@PathVariable Long id){
        Optional<RoundModel> roundModelOptional = roundFacade.roundFindById(id);
        if(!roundModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        EntityModel<RoundModel> model = assembler.toModel(roundModelOptional.get())
                .add(linkTo(methodOn(RoundController.class).getAllRounds(null)).withRel("all rounds"));
        return ResponseEntity.ok(model);
    }
}
