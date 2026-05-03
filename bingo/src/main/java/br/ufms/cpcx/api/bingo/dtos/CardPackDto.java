package br.ufms.cpcx.api.bingo.dtos;

import br.ufms.cpcx.api.bingo.models.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class CardPackDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String packCode;

    private LocalDate saleDate;

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    private PlayerModel player;

    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = false)
    private SellerModel seller;

    /*@ManyToOne
    @JoinColumn(name = "bingo_id", nullable = false)
    private BingoModel bingo;*/

    @OneToMany(mappedBy = "cardPack", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "pack-card")
    private List<CardModel> cards;
}
