package br.ufms.cpcx.api.bingo.models;

import br.ufms.cpcx.api.bingo.models.enuns.MarkingModeEnum;
import br.ufms.cpcx.api.bingo.models.enuns.StatusEnum;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "TB_ROUND")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoundModel  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MarkingModeEnum markingModeEnum;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEnum roundStatus = StatusEnum.WAITING;

    @Column(nullable = false)
    private String award;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "bingo_id", nullable = false)
    @JsonBackReference(value = "bingo-round")
    private BingoModel bingo;

    @OneToMany(mappedBy = "round", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference(value = "round-drawn")
    private List<DrawnNumberModel> drawnNumbers;
}
