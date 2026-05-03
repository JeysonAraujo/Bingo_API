package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.dtos.UserResponseDTO;
import br.ufms.cpcx.api.bingo.repositories.AdminRepository;
import br.ufms.cpcx.api.bingo.repositories.PlayerRepository;
import br.ufms.cpcx.api.bingo.repositories.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    @Autowired
    AdminRepository adminRepository;

    @Autowired
    SellerRepository sellerRepository;

    @Autowired
    PlayerRepository playerRepository;

    public List<UserResponseDTO> getAllUsers() {

        List<UserResponseDTO> users = new ArrayList<>();

        adminRepository.findAll().forEach(admin -> {
            users.add(new UserResponseDTO(
                    admin.getId(),
                    admin.getName(),
                    admin.getEmail(),
                    "ADMINISTRATOR"
            ));
        });

        sellerRepository.findAll().forEach(seller -> {
            users.add(new UserResponseDTO(
                    seller.getId(),
                    seller.getName(),
                    seller.getEmail(),
                    "SELLER"
            ));
        });

        playerRepository.findAll().forEach(player -> {
            users.add(new UserResponseDTO(
                    player.getId(),
                    player.getName(),
                    player.getEmail(),
                    "PLAYER"
            ));
        });

        return users;
    }
}
