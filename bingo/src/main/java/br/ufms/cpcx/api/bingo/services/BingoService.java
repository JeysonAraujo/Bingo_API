package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.BingoModel;
import br.ufms.cpcx.api.bingo.repositories.BingoRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BingoService {
    final BingoRepository bingoRepository;

    public BingoService(BingoRepository bingoRepository) {
        this.bingoRepository = bingoRepository;
    }

    @Transactional
    public BingoModel save(BingoModel bingoModel){
        if(bingoRepository.existsByTitleAndDate(bingoModel.getTitle(), bingoModel.getDate())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This bingo already exists!");
        }
        return bingoRepository.save(bingoModel);
    }

    @Transactional
    public void delete(BingoModel bingoModel){
        bingoRepository.delete(bingoModel);
    }

    @Transactional
    public BingoModel update(BingoModel bingoModel){
        bingoRepository.save(bingoModel);
        return bingoModel;
    }

    public Page<BingoModel> findAll(Pageable pageable) {
        return bingoRepository.findAll(pageable);
    }

    public Optional<BingoModel> findById(Long id) {
        return bingoRepository.findById(id);
    }

    public boolean existsByTitleAndDate(String title, LocalDate date){
        return bingoRepository.existsByTitleAndDate(title, date);
    }

    public List<BingoModel> searchByTitle(String title) {
        return bingoRepository.findByTitleContainingIgnoreCase(title);
    }
}
