package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.models.SellerModel;
import br.ufms.cpcx.api.bingo.repositories.SellerRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class SellerService {
    final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository){
        this.sellerRepository = sellerRepository;
    }

    @Transactional
    public SellerModel save(SellerModel sellerModel){
        if(sellerRepository.existsByNameAndEmail(sellerModel.getName(), sellerModel.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This admin already exists!");
        }
        return sellerRepository.save(sellerModel);
    }

    @Transactional
    public void delete(SellerModel sellerModel){
        sellerRepository.delete(sellerModel);
    }

    @Transactional
    public SellerModel update(SellerModel sellerModel){
        sellerRepository.save(sellerModel);
        return sellerModel;
    }

    public Page<SellerModel> findAll(Pageable pageable) {
        return sellerRepository.findAll(pageable);
    }

    public Optional<SellerModel> findById(Long id){
        return sellerRepository.findById(id);
    }

    public boolean existsByNameAndEmail(String name, String email){
        return sellerRepository.existsByNameAndEmail(name, email);
    }
}
