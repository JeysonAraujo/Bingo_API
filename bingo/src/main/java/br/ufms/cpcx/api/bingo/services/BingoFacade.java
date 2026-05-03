package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.dtos.BingoDto;
import br.ufms.cpcx.api.bingo.models.BingoModel;
import br.ufms.cpcx.api.bingo.models.enuns.BingoStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class BingoFacade {
    private final BingoService bingoService;
    private final AdminService adminService;

    public BingoFacade(BingoService bingoService, AdminService adminService) {
        this.bingoService = bingoService;
        this.adminService = adminService;
    }

    @Transactional
    public BingoModel bingoSave(BingoDto dto){

        if(dto.getAdminId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "adminId is required");
        }

        if(bingoService.existsByTitleAndDate(dto.getTitle(), dto.getDate())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This bingo already exists!");
        }

        var admin = adminService.findById(dto.getAdminId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Administrator not found!"));

        var bingo = BingoModel.builder()
                .title(dto.getTitle())
                .date(dto.getDate())
                .description(dto.getDescription())
                .bingoStatus(BingoStatus.WAITING)
                .admin(admin)
                .rounds(new ArrayList<>())
                .build();

        return bingoService.save(bingo);
    }


    /*@Transactional
    public BingoModel bingoSave(BingoModel bingoDto){
        if(bingoService.existsByTitleAndDate(bingoDto.getTitle(), bingoDto.getDate())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This bingo already exists!");
        }

        var admin = adminService.findById(bingoDto.getAdmin().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Administrator not found!"));

        var bingo = BingoModel.builder()
                .title(bingoDto.getTitle())
                .date(bingoDto.getDate())
                .description(bingoDto.getDescription())
                .bingoStatus(BingoStatus.valueOf(String.valueOf(bingoDto.getBingoStatus())))
                .admin(admin)
                .rounds(new ArrayList<>())
                .build();

        return bingoService.save(bingo);
    }*/


    @Transactional
    public BingoModel bingoUpdate(Long id, BingoDto bingoDto) {

        var existing = bingoService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found!"));

        existing.setTitle(bingoDto.getTitle());
        existing.setDate(bingoDto.getDate());
        existing.setDescription(bingoDto.getDescription());

        if (bingoDto.getBingoStatus() != null) {
            existing.setBingoStatus(BingoStatus.valueOf(bingoDto.getBingoStatus()));
        }

        if (bingoDto.getAdminId() != null) {
            var admin = adminService.findById(bingoDto.getAdminId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Admin not found!"));
            existing.setAdmin(admin);
        }

        return bingoService.update(existing);
    }


    /*@Transactional
    public BingoModel bingoUpdate(Long id, BingoDto bingoDto){
        var existing = bingoService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found!"));

        existing.setTitle(bingoDto.getTitle());
        existing.setDate(bingoDto.getDate());
        existing.setDescription(bingoDto.getDescription());
        existing.setBingoStatus(BingoStatus.valueOf(bingoDto.getBingoStatus()));
        existing.setAdmin(adminService.findById(bingoDto.getAdminId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Admin not found!")));

        return bingoService.update(existing);
    }*/

    /// IMPLEMENTAÇÃO DO STATUS START E FINISH

    @Transactional
    public BingoModel startBingo(Long bingoId) {
        var bingo = bingoService.findById(bingoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found!"));

        if (bingo.getBingoStatus() != BingoStatus.WAITING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only WAITING bingos can be started");
        }

        bingo.setBingoStatus(BingoStatus.IN_PROGRESS);
        return bingoService.update(bingo);
    }

    @Transactional
    public BingoModel finishBingo(Long bingoId) {
        var bingo = bingoService.findById(bingoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found!"));

        if (bingo.getBingoStatus() != BingoStatus.IN_PROGRESS) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only IN_PROGRESS bingos can be completed");
        }

        bingo.setBingoStatus(BingoStatus.COMPLETED);
        return bingoService.update(bingo);
    }

    @Transactional
    public void deleteBingo(Long id) {
        var existing = bingoService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found!"));
        bingoService.delete(existing);
    }

    public Page<BingoModel> bingoFindAll(Pageable pageable) {
        return bingoService.findAll(pageable);
    }

    public Optional<BingoModel> bingoFindById(Long id) {
        return bingoService.findById(id);
    }
}
