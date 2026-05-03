package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.BingoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BingoRepository extends JpaRepository<BingoModel, Long> {
    boolean existsByTitleAndDate(String tilte, LocalDate date);
    List<BingoModel> findByTitleContainingIgnoreCase(String title);

}
