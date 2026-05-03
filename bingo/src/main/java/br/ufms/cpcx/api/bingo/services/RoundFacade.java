package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.dtos.RoundDto;
import br.ufms.cpcx.api.bingo.models.DrawnNumberModel;
import br.ufms.cpcx.api.bingo.models.RoundModel;
import br.ufms.cpcx.api.bingo.models.enuns.BingoStatus;
import br.ufms.cpcx.api.bingo.models.enuns.StatusEnum;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;


@Service
public class RoundFacade {
    private final RoundService roundService;
    private final BingoService bingoService;
    private final DrawnNumberService drawnNumberService;

    public RoundFacade(RoundService roundService, BingoService bingoService, DrawnNumberService drawnNumberService) {
        this.roundService = roundService;
        this.bingoService = bingoService;
        this.drawnNumberService = drawnNumberService;
    }

    @Transactional
    public RoundModel saveRound(Long bingoId, RoundDto roundDto){
        var bingo = bingoService.findById(bingoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bingo not found!"));

        if(bingo.getBingoStatus() == BingoStatus.COMPLETED){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "It is not possible to create rounds for a completed bingo");
        }

        var round = RoundModel.builder()
                .markingModeEnum(roundDto.getMarkingModeEnum())
                .roundStatus(StatusEnum.WAITING)
                //.roundStatus(roundDto.getRoundStatus())
                .award(roundDto.getAward())
                .bingo(bingo)
                .build();

        return roundService.save(round);
    }

    @Transactional
    public RoundModel startRound(Long roundId){
        var round = roundService.findById(roundId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Round not found!"));

        if (round.getRoundStatus() != StatusEnum.WAITING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only WAITING rounds can be started");
        }

        round.setRoundStatus(StatusEnum.IN_PROGRESS);
        return roundService.update(round);
    }

    @Transactional
    public RoundModel finishRound(Long roundId){
        var round = roundService.findById(roundId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Round not found!"));

        if (round.getRoundStatus() != StatusEnum.IN_PROGRESS) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only IN_PROGRESS rounds can be completed");
        }

        round.setRoundStatus(StatusEnum.COMPLETED);
        return roundService.update(round);
    }

    @Transactional
    public RoundModel updateRound(Long id, RoundDto roundDto){
        var existing = roundService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Round does not exist"));

        existing.setAward(roundDto.getAward());
        existing.setMarkingModeEnum(roundDto.getMarkingModeEnum());
        existing.setRoundStatus(roundDto.getRoundStatus());

        return roundService.update(existing);
    }


    /*@Transactional
    public RoundModel updateRound(Long id, RoundDto roundDto){
        var existing = roundService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "round does not exist"));

        return roundService.update(existing);
    }*/

    public Page<RoundModel> roundFindAll(Pageable pageable){
        return roundService.findAll(pageable);
    }

    public Optional<RoundModel> roundFindById(Long id){
        return roundService.findById(id);
    }


    @Transactional
    public DrawnNumberModel drawnNumber(Long roundId, Integer number){
        RoundModel round = roundService.findById(roundId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Round not found!"));

        // 1) Verificar status
        if(round.getRoundStatus() != StatusEnum.IN_PROGRESS){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only IN_PROGRESS rounds can be drawn");
        }

        // 2) Validar número
        if(number < 1 || number > 75){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Number must be between 1 and 75");
        }

        // 3) Checar se já foi sorteado
        boolean exists = round.getDrawnNumbers()
                .stream()
                .anyMatch(d -> d.getNumber().equals(number));

        if(exists){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Drawn number already exists");
        }

        DrawnNumberModel drawn = drawnNumberService.save(round, number);

        round.getDrawnNumbers().add(drawn);
        roundService.save(round);

        return drawn;
    }


}
