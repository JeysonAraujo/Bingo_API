package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.PlayerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository <PlayerModel, Long> {
    boolean existsByNameAndEmail(String name, String email);
}
