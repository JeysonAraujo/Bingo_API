package br.ufms.cpcx.api.bingo.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class BingoDto {
    private Long id;

    @NotBlank
    private String title;

    private LocalDate date;

    private String description;

    private String bingoStatus;

    private List<Long> roundId;

    private Long adminId;
}
