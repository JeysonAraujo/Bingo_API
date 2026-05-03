package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.RoundModel;
import br.ufms.cpcx.api.bingo.repositories.RoundRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoundService {

    final RoundRepository roundRepository;

    public RoundService(RoundRepository roundRepository) {
        this.roundRepository = roundRepository;
    }


    @Transactional
    public RoundModel save(RoundModel roundModel){
        return roundRepository.save(roundModel);
    }


    @Transactional
    public void delete(RoundModel roundModel){
        roundRepository.delete(roundModel);
    }

    @Transactional
    public RoundModel update(RoundModel roundModel){
        roundRepository.save(roundModel);
        return roundModel;
    }

    public Page<RoundModel> findAll(Pageable pageable) {
        return roundRepository.findAll(pageable);
    }

    public Optional<RoundModel> findById(Long id) {
        return roundRepository.findById(id);
    }
}
