package br.ufms.cpcx.api.bingo.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "TB_CARD")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@JsonPropertyOrder({"id", "markingMode", "numbers", "markedNumbers"})
public class CardModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String cardCode;

    @ElementCollection
    @CollectionTable(name = "TB_CARD_NUMBERS", joinColumns = @JoinColumn(name = "card_id"))
    @Column(name = "number")
    private List<Integer> numbers;

    @ManyToOne
    @JoinColumn(name = "card_pack_id")
    @JsonBackReference(value = "pack-card")
    private CardPackModel cardPack;

    @ManyToOne
    @JoinColumn(name = "bingo_id")
    private BingoModel bingo;
}
