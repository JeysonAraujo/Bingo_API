package br.ufms.cpcx.api.bingo.services;

import br.ufms.cpcx.api.bingo.dtos.DrawnNumberDto;
import br.ufms.cpcx.api.bingo.models.DrawnNumberModel;
import br.ufms.cpcx.api.bingo.models.RoundModel;
import br.ufms.cpcx.api.bingo.repositories.DrawnNumberRepository;
import br.ufms.cpcx.api.bingo.repositories.RoundRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class DrawnNumberService {

    private final DrawnNumberRepository drawnNumberRepository;
    private final RoundRepository roundRepository;

    public DrawnNumberService(DrawnNumberRepository drawnNumberRepository, RoundRepository roundRepository) {
        this.drawnNumberRepository = drawnNumberRepository;
        this.roundRepository = roundRepository;
    }

    public DrawnNumberModel save(RoundModel round, Integer number) {
        DrawnNumberModel model = DrawnNumberModel.builder()
                .round(round)
                .number(number)
                .build();

        return drawnNumberRepository.save(model);
    }

    public List<DrawnNumberDto> listDrawnNumbers(Long roundId) {
        RoundModel round = roundRepository.findById(roundId)
                .orElseThrow(() -> new RuntimeException("Not found!"));

        return drawnNumberRepository.findByRoundId(roundId)
                .stream()
                .map(dn -> new DrawnNumberDto(dn.getId(), dn.getNumber()))
                .toList();
    }

}