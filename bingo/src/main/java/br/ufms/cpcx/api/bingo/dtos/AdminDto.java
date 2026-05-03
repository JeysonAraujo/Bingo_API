package br.ufms.cpcx.api.bingo.dtos;


import br.ufms.cpcx.api.bingo.models.enuns.UserTypeEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AdminDto {
    private Long id;

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    private UserTypeEnum userTypeEnum;

    private List<Long> bingoId;
}
