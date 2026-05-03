package br.ufms.cpcx.api.bingo.dtos;


import br.ufms.cpcx.api.bingo.models.BingoModel;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CardDto {
    private Long id;

    @NotBlank
    private String cardCode;

    private List<Integer> numbers;

    /*private List<Integer> markedNumber;

    @NotNull
    private MarkingModeEnum markingModeEnum;*/

    /*@ManyToOne
    @JoinColumn(name = "bingo_id", nullable = false)
    private BingoModel bingo;*/

    @OneToOne(mappedBy = "cardPack_id", cascade = CascadeType.ALL)
    private Long cardPackId;
}
