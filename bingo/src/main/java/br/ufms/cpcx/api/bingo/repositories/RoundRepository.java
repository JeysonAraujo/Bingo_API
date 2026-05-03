package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.RoundModel;
import ch.qos.logback.core.status.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoundRepository extends JpaRepository<RoundModel, Long> {

}
