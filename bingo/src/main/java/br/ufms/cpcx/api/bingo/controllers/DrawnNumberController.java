package br.ufms.cpcx.api.bingo.controllers;


import br.ufms.cpcx.api.bingo.dtos.DrawnNumberDto;
import br.ufms.cpcx.api.bingo.models.DrawnNumberModel;
import br.ufms.cpcx.api.bingo.services.DrawnNumberService;
import br.ufms.cpcx.api.bingo.services.RoundFacade;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/rounds")
public class DrawnNumberController {

    private RoundFacade roundFacade;
    private final DrawnNumberService drawnNumberService;

    public DrawnNumberController(RoundFacade roundFacade, DrawnNumberService drawnNumberService) {
        this.roundFacade = roundFacade;
        this.drawnNumberService = drawnNumberService;
    }

    @PostMapping("/{roundId}/draw")
    public ResponseEntity<DrawnNumberModel> drawnNumber(@PathVariable Long roundId, @RequestBody DrawnNumberDto drawnNumberDto) {
        var drawn = roundFacade.drawnNumber(roundId, drawnNumberDto.getNumber());
        return ResponseEntity.status(HttpStatus.CREATED).body(drawn);
    }

    @GetMapping("/{roundId}/drawn-numbers")
    public ResponseEntity<List<DrawnNumberDto>> listDrawnNumbers(@PathVariable Long roundId) {
        List<DrawnNumberDto> drawnNumbers = drawnNumberService.listDrawnNumbers(roundId);
        return ResponseEntity.ok(drawnNumbers);
    }
}
