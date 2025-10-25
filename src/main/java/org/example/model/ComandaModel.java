package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@Table(name="comanda")
@AllArgsConstructor
@NoArgsConstructor
public class ComandaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int comandaId;

    @Column(name="data_procurarii", nullable=false)
    private LocalDate dataProcurarii;

    @Column(name="statutul", length=40, nullable=false)
    private String statutul;


    @ManyToOne
    @JoinColumn(name="cumparator_id", nullable=false)
    private CumparatorModel cumparator;
}
