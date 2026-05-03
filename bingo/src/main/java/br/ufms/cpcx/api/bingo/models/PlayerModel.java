package br.ufms.cpcx.api.bingo.models;

import br.ufms.cpcx.api.bingo.models.enuns.UserTypeEnum;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(
        name = "TB_PLAYER", uniqueConstraints = {@UniqueConstraint(name = "UQ_TB_PLAYER_NAME_EMAIL_TYPE", columnNames = {"name", "email", "userType"})}
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonPropertyOrder({"id", "userType", "name", "email", "cardPacks"})
public class PlayerModel{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String email;

    @Enumerated(EnumType.STRING)
    private UserTypeEnum userTypeEnum = UserTypeEnum.PLAYER;

    @OneToMany(mappedBy = "player")
    @JsonManagedReference(value = "player-cardpack")
    private List<CardPackModel> cardPacks;
}
