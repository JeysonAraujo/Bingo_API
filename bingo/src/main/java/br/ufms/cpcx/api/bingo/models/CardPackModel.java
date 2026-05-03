package br.ufms.cpcx.api.bingo.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
//@Table(name = "TB_CARD_PACK", uniqueConstraints = {@UniqueConstraint(name = "UQ_CARDPACK_CODE", columnNames = "code")})
@Table(name = "TB_CARD_PACK")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@JsonPropertyOrder({"id", "code", "saleDate", "seller", "player", "bingo"})
public class CardPackModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@Column(unique = true, nullable = false)
    private String packCode;

    private LocalDate saleDate;

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    @JsonBackReference
    private PlayerModel player;

    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = false)
    private SellerModel seller;

    @ManyToOne
    @JoinColumn(name = "bingo_id", nullable = false)
    @JsonBackReference(value = "bingo-cardpack")
    private BingoModel bingo;

    @OneToMany(mappedBy = "cardPack", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "pack-card")
    private List<CardModel> cards;
}
