package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.dtos.SellerDto;
import br.ufms.cpcx.api.bingo.models.SellerModel;
import br.ufms.cpcx.api.bingo.services.SellerService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/sellers")
public class SellerController {
    private final SellerService sellerService;

    public SellerController(SellerService sellerService){
        this.sellerService = sellerService;
    }

    @PostMapping
    public ResponseEntity<Object> saveSeller(@RequestBody @Valid SellerDto sellerDto){
        var sellerModel = new SellerModel();
        BeanUtils.copyProperties(sellerDto, sellerModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(sellerService.save(sellerModel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateSeller(
            @PathVariable(value = "id") Long id,
            @RequestBody @Valid SellerDto sellerDto){
        Optional<SellerModel> sellerModelOptional = sellerService.findById(id);
        if(!sellerModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Player not found");
        }
        var sellerModel = new SellerModel();
        BeanUtils.copyProperties(sellerDto, sellerModel);
        sellerModel.setId(id);
        return ResponseEntity.status(HttpStatus.OK).body(sellerService.update(sellerModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteSeller(@PathVariable(value = "id") Long id){
        Optional<SellerModel> sellerModelOptional = sellerService.findById(id);
        if(!sellerModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Seller not found");
        }
        var sellerModel = new SellerModel();
        sellerModel.setId(id);
        sellerService.delete(sellerModel);
        return ResponseEntity.status(HttpStatus.OK).body("Seller deleted successfully");
    }

    @GetMapping
    public ResponseEntity<Page<SellerModel>> findAll(@PageableDefault(page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC) Pageable pageable){
        return ResponseEntity.status(HttpStatus.OK).body(sellerService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getSellerById(@PathVariable(value = "id") Long id){
        Optional<SellerModel> sellerModelOptional = sellerService.findById(id);
        if(!sellerModelOptional.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(sellerModelOptional.get());
    }
}