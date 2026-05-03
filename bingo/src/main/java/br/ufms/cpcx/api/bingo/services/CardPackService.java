package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.CardPackModel;
import br.ufms.cpcx.api.bingo.repositories.CardPackRepository;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardPackService {

    final CardPackRepository cardPackRepository;


    public CardPackService(CardPackRepository cardPackRepository) {
        this.cardPackRepository = cardPackRepository;
    }

    @Transactional
    public CardPackModel save(CardPackModel cardPackModel){
        return cardPackRepository.save(cardPackModel);
    }

    @Transactional
    public CardPackModel update(CardPackModel cardPackModel){
        return cardPackRepository.save(cardPackModel);
    }

    @Transactional
    public void delete(CardPackModel cardPackModel){
        cardPackRepository.delete(cardPackModel);
    }

    public Page<CardPackModel> findAll(Pageable pageable){
        return cardPackRepository.findAll(pageable);
    }

    public CardPackModel findById(CardPackModel cardPackModel){
        return cardPackRepository.findById(cardPackModel.getId()).get();
    }

    public Optional<CardPackModel> findByPackCode(String packCode){
        return cardPackRepository.findByPackCode(packCode);
    }
}
