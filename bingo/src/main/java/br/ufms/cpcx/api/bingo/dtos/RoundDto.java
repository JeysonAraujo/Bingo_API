package br.ufms.cpcx.api.bingo.dtos;

import br.ufms.cpcx.api.bingo.models.enuns.MarkingModeEnum;
import br.ufms.cpcx.api.bingo.models.enuns.StatusEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RoundDto {

    private Long id;

    @NotNull
    private MarkingModeEnum markingModeEnum;

    //@NotNull
    private StatusEnum roundStatus;

    @NotBlank
    private String award;


    //private List<Long> drawnNumberId;
}
