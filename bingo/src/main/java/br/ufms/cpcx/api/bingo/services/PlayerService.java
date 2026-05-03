package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.PlayerModel;
import br.ufms.cpcx.api.bingo.repositories.PlayerRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class PlayerService {
    final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }

    @Transactional
    public PlayerModel save(PlayerModel playerModel){
        if(playerRepository.existsByNameAndEmail(playerModel.getName(), playerModel.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This player already exists!");
        }
        return playerRepository.save(playerModel);
    }

    @Transactional
    public void delete(PlayerModel playerModel) {
        playerRepository.delete(playerModel);
    }

    @Transactional
    public PlayerModel update(PlayerModel playerModel){
        return playerRepository.save(playerModel);
    }

    public Page<PlayerModel> findAll(Pageable pageable) {
        return playerRepository.findAll(pageable);
    }

    public Optional<PlayerModel> findById(Long id){
        return playerRepository.findById(id);
    }

    public boolean existsByNameAndEmailAndPhone(String name, String email){
        return playerRepository.existsByNameAndEmail(name, email);
    }
}
