package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.DrawnNumberModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrawnNumberRepository extends JpaRepository<DrawnNumberModel, Long> {
    List<DrawnNumberModel> findByRoundId(Long roundId);
}
