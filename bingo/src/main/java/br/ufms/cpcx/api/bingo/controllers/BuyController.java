package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.models.CardPackModel;
import br.ufms.cpcx.api.bingo.services.BuyFacade;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/bingo")
public class BuyController {

    private final BuyFacade buyFacade;

    public BuyController(BuyFacade buyFacade) {
        this.buyFacade = buyFacade;
    }

    @PostMapping("/{bingoId}/buy/{playerId}/seller/{sellerId}")
    public ResponseEntity<CardPackModel> buy(@PathVariable Long bingoId,
                                             @PathVariable Long playerId,
                                             @PathVariable Long sellerId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buyFacade.buyCardPack(bingoId, playerId, sellerId));
    }
}
