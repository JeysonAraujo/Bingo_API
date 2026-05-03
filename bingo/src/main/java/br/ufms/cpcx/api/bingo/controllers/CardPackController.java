package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.models.CardPackModel;
import br.ufms.cpcx.api.bingo.services.CardPackService;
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
@RequestMapping("/api/card-pack")
public class CardPackController {
    private final CardPackService cardPackService;


    public CardPackController(CardPackService cardPackService) {
        this.cardPackService = cardPackService;
    }

    @GetMapping
    public ResponseEntity<Page<CardPackModel>> findAll(@PageableDefault(page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC) Pageable pageable){
        return ResponseEntity.status(HttpStatus.OK).body(cardPackService.findAll(pageable));
    }

    @GetMapping("/{packCode}")
    public ResponseEntity<Object> getCardPackByCode(@PathVariable String packCode){
        Optional<CardPackModel> cardPackModelOptional = cardPackService.findByPackCode(packCode);
        if(!cardPackModelOptional.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Card-Pack not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(cardPackModelOptional.get());
    }
}
