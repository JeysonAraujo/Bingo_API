package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.CardModel;
import br.ufms.cpcx.api.bingo.repositories.CardRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CardService {
    final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @Transactional
    public CardModel save(CardModel cardModel){
        return cardRepository.save(cardModel);
    }

    @Transactional
    public void delete(CardModel cardModel){
        cardRepository.delete(cardModel);
    }
    @Transactional
    public CardModel update(CardModel cardModel){
        return cardRepository.save(cardModel);
    }
    @Transactional
    public CardModel findById(CardModel cardModel){
        return cardRepository.findById(cardModel.getId()).get();
    }

    public Optional <CardModel> findByCardCode(String cardCode){
        return cardRepository.findByCardCode(cardCode);
    }

    public Page<CardModel> findAll(Pageable pageable){
        return cardRepository.findAll(pageable);
    }
}
