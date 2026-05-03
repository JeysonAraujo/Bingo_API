package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.CardModel;
import br.ufms.cpcx.api.bingo.models.CardPackModel;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BuyFacade {

    private final BingoService bingoService;
    private final PlayerService playerService;
    private final SellerService sellerService;
    private final CardPackService cardPackService;
    private final CardService cardService;
    private final CardGeneratorService cardGeneratorService;
    private final CodeGeneratorService codeGeneratorService;

    public BuyFacade(BingoService bingoService, PlayerService playerService, SellerService sellerService, CardPackService cardPackService, CardService cardService, CardGeneratorService cardGeneratorService, CodeGeneratorService codeGeneratorService) {
        this.bingoService = bingoService;
        this.playerService = playerService;
        this.sellerService = sellerService;
        this.cardPackService = cardPackService;
        this.cardService = cardService;
        this.cardGeneratorService = cardGeneratorService;
        this.codeGeneratorService = codeGeneratorService;
    }

    public CardPackModel buyCardPack(Long bingoId, Long playerId, Long sellerId) {
        var bingo =  bingoService.findById(bingoId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found"));
        var player = playerService.findById(playerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found"));
        var seller = sellerService.findById(sellerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not found"));

        var cardPack = CardPackModel.builder()
                .packCode(codeGeneratorService.generatePackCode())
                .player(player)
                .seller(seller)
                .bingo(bingo)
                .saleDate(LocalDate.now())
                .build();
        cardPack = cardPackService.save(cardPack);

        List<CardModel> cards = new ArrayList<>();

        for (int i = 0; i < 4; i++){
            CardModel card = CardModel.builder()
                    .cardCode(codeGeneratorService.generateCardCode())
                    .numbers(cardGeneratorService.generateCardNumbers())
                    .cardPack(cardPack)
                    .build();
            cards.add(cardService.save(card));
        }



        cardPack.setCards(cards);
        return cardPack;
    }
}
