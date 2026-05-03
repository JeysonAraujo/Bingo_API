package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.CardPackModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardPackRepository extends JpaRepository<CardPackModel, Long> {
    Optional<CardPackModel> findByPackCode(String packCode);
}
