package br.ufms.cpcx.api.bingo.dtos;



import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DrawnNumberDto {
    private Long id;

    @NotNull
    private Integer number;

    //private LocalDate dateTime;

    //@NotNull
    //private Long roundId;
}
