package br.ufms.cpcx.api.bingo.dtos;

import br.ufms.cpcx.api.bingo.models.enuns.UserTypeEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Getter
@Setter
public class SellerDto {
    private Long id;

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    private UserTypeEnum userTypeEnum;

    private List<Long> cardPackIds;
}
