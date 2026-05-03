package br.ufms.cpcx.api.bingo.models;

import br.ufms.cpcx.api.bingo.models.enuns.UserTypeEnum;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(
        name = "TB_ADMIN", uniqueConstraints = {@UniqueConstraint(name = "UQ_TB_ADMIN_NAME_EMAIL_TYPE", columnNames = {"name", "email", "userType"})}
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonPropertyOrder({"id", "userType", "name", "email", "bingo"})
public class AdminModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @Enumerated(EnumType.STRING)
    private UserTypeEnum userTypeEnum = UserTypeEnum.ADMINISTRATOR;

    @OneToMany(mappedBy = "admin", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "admin-bingo")
    private List<BingoModel> bingo;
}
