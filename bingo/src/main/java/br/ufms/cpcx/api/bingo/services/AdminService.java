package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.AdminModel;
import br.ufms.cpcx.api.bingo.repositories.AdminRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class AdminService {
    final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Transactional
    public AdminModel save(AdminModel adminModel){
        if(adminRepository.existsByNameAndEmail(adminModel.getName(), adminModel.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This admin already exists!");
        }
        return adminRepository.save(adminModel);
    }

    @Transactional
    public void delete(AdminModel adminModel){
        adminRepository.delete(adminModel);
    }

    @Transactional
    public AdminModel update(AdminModel adminModel){
       return adminRepository.save(adminModel);
    }

    public Page<AdminModel> findAll(Pageable pageable) {
        return adminRepository.findAll(pageable);
    }

    public Optional<AdminModel> findById(Long id){
        return adminRepository.findById(id);
    }

    public boolean existsByNameAndEmail(String name, String email){
        return adminRepository.existsByNameAndEmail(name, email);
    }
}
