package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.models.CardModel;
import br.ufms.cpcx.api.bingo.services.CardService;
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
@RequestMapping("/api/card")
public class CardController {
    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping
    public ResponseEntity<Page<CardModel>> findAll(@PageableDefault(page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC) Pageable pageable){
        return ResponseEntity.status(HttpStatus.OK).body(cardService.findAll(pageable));
    }

    @GetMapping("/{cardCode}")
    public ResponseEntity<Object> getCardByCode(@PathVariable String cardCode) {
        Optional<CardModel> cardModelOptional = cardService.findByCardCode(cardCode);
        if(!cardModelOptional.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Card not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(cardModelOptional.get());
    }
}
