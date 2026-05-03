package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.SellerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SellerRepository extends JpaRepository<SellerModel, Long> {
    boolean existsByNameAndEmail(String name, String email);
}
