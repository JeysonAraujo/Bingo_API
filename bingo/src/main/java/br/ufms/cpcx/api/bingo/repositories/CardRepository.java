package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.CardModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<CardModel, Long> {
    Optional<CardModel> findByCardCode(String cardCode);
}
