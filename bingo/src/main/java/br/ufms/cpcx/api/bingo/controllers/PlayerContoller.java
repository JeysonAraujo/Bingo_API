package br.ufms.cpcx.api.bingo.controllers;

import br.ufms.cpcx.api.bingo.dtos.PlayerDto;
import br.ufms.cpcx.api.bingo.models.PlayerModel;
import br.ufms.cpcx.api.bingo.services.PlayerService;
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
@RequestMapping("/api/players")
public class PlayerContoller {
    private final PlayerService playerService;

    public PlayerContoller(PlayerService playerService){
        this.playerService = playerService;
    }

    @PostMapping
    public ResponseEntity<Object> savePlayer(@RequestBody @Valid PlayerDto playerDto){
        var playerModel = new PlayerModel();
        BeanUtils.copyProperties(playerDto, playerModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(playerService.save(playerModel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updatePlayer(
            @PathVariable(value = "id") Long id,
            @RequestBody @Valid PlayerDto playerDto){
        Optional<PlayerModel> playerModelOptional = playerService.findById(id);
        if(!playerModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Player not found");
        }
        var playerModel = new PlayerModel();
        BeanUtils.copyProperties(playerDto, playerModel);
        playerModel.setId(id);
        return ResponseEntity.status(HttpStatus.OK).body(playerService.update(playerModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePlayer(@PathVariable(value = "id") Long id){
        Optional<PlayerModel> playerModelOptional = playerService.findById(id);
        if(!playerModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Player not found");
        }
        var playerModel = new PlayerModel();
        playerModel.setId(id);
        playerService.delete(playerModel);
        return ResponseEntity.status(HttpStatus.OK).body("Player deleted successfully");
    }

    @GetMapping
    public ResponseEntity<Page<PlayerModel>> findAll( @PageableDefault(page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC) Pageable pageable){
        return ResponseEntity.status(HttpStatus.OK).body(playerService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getPlayersById(@PathVariable(value = "id") Long id){
        Optional<PlayerModel> playerModelOptional = playerService.findById(id);
        if(!playerModelOptional.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(playerModelOptional.get());
    }
}
