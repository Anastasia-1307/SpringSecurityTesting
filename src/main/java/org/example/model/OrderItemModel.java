package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "order_item")
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;



    @Column(name="cantitate", nullable=false)
    private int cantitate;

    @Column(name="pret_unitate",  nullable=false)
    private BigDecimal pretUnitate;

    @Column(name="pret_total", nullable=false)
    private BigDecimal pretTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="comanda_id", nullable=false)
    private ComandaModel comanda;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="carte_id", nullable=false)
    private CarteModel carte;

}
