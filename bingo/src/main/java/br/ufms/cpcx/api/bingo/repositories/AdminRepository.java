package br.ufms.cpcx.api.bingo.repositories;

import br.ufms.cpcx.api.bingo.models.AdminModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<AdminModel, Long> {
    boolean existsByNameAndEmail(String name, String email);
}
