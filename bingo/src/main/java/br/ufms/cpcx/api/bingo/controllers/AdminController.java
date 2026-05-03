package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.dtos.AdminDto;
import br.ufms.cpcx.api.bingo.models.AdminModel;
import br.ufms.cpcx.api.bingo.services.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;


@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping
    public ResponseEntity<Object> saveAdmin(@RequestBody @Valid AdminDto adminDto) {
        var adminModel = new AdminModel();
        BeanUtils.copyProperties(adminDto, adminModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.save(adminModel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateAdmin(
            @PathVariable(value = "id") Long id,
            @RequestBody @Valid AdminDto adminDto) {
        Optional<AdminModel> adminModelOptional = adminService.findById(id);
        if (!adminModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }
        var adminModel = new AdminModel();
        BeanUtils.copyProperties(adminDto, adminModel);
        adminModel.setId(id);
        return ResponseEntity.status(HttpStatus.OK).body(adminService.update(adminModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteAdmin(@PathVariable Long id) {
        Optional<AdminModel> adminModelOptional = adminService.findById(id);
        if (!adminModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }
        adminService.delete(adminModelOptional.get());
        return ResponseEntity.status(HttpStatus.OK).body("Admin deleted successfully");
    }

    @GetMapping
    public ResponseEntity<Page<AdminModel>> getAllAdmins(
            @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(adminService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getAdminsById(@PathVariable Long id) {
        Optional<AdminModel> adminModelOptional = adminService.findById(id);
        if (!adminModelOptional.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Admin not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(adminModelOptional.get());
    }
}