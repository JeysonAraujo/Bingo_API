package br.ufms.cpcx.api.bingo.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_DRAWN_NUMBER")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DrawnNumberModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@Column(nullable = false)
    private Integer number;

    /*@Column(name = "drawn_at", nullable = false)
    private LocalDateTime dateTime;
    */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "round_id", foreignKey = @ForeignKey(name = "FK_DRAWN_ROUND"))
    @JsonBackReference(value = "round-drawn")
    private RoundModel round;
}
