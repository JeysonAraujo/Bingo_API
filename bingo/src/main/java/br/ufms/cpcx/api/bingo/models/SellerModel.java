package br.ufms.cpcx.api.bingo.models;

import br.ufms.cpcx.api.bingo.models.enuns.UserTypeEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
//@Table(name = "TB_SELLER", uniqueConstraints = {@UniqueConstraint(name = "UQ_TB_SELLER_NAME_EMAIL_TYPE", columnNames = {"name", "email", "userType"})})
@Table(name = "TB_SELLER")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@JsonPropertyOrder({"id", "userType", "name", "email", "cardPacks"})
public class SellerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    private UserTypeEnum userTypeEnum = UserTypeEnum.SELLER;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<CardPackModel> cardPacks;
}
