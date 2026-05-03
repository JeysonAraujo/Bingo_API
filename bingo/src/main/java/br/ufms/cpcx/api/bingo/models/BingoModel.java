package br.ufms.cpcx.api.bingo.models;

import br.ufms.cpcx.api.bingo.models.enuns.BingoStatus;
import br.ufms.cpcx.api.bingo.models.enuns.StatusEnum;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(
    name = "TB_BINGO", uniqueConstraints = {@UniqueConstraint(name = "TB_BINGO_UQ", columnNames = {"title", "date"})}
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonPropertyOrder({"id", "title", "date", "description", "bingoStatus","admin", "rounds"})
@Relation(collectionRelation = "bingos", itemRelation = "bingo")

public class BingoModel  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;;

    private String title;

    private LocalDate date;

    private String description;

    @Enumerated(EnumType.STRING)
    private BingoStatus bingoStatus = BingoStatus.WAITING;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "admin_id", nullable = false)
    @JsonBackReference(value = "admin-bingo")
    private AdminModel admin;

    @OneToMany(mappedBy = "bingo", fetch = FetchType.LAZY)
    @JsonManagedReference(value = "bingo-round")
    private List<RoundModel> rounds;

    @OneToMany(mappedBy = "bingo", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "bingo-cardpack")
    private List<CardPackModel> cardPacks;
}
