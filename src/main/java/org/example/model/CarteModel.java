package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@Table(name="carte")
@AllArgsConstructor
@NoArgsConstructor

public class CarteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int carteId;

    @Column(name="denumire", length=100, nullable=false)
    private String denumire;

    @Column(name="autor", length=100, nullable=false)
    private String autor;

    @Column(name="isbn", length=13, nullable=false, unique=true)
    private String isbn;

    @Column(name="editura", length=40, nullable=false)
    private String editura;

    @Column(name="pret", nullable = false, precision = 10, scale = 2)
    private BigDecimal pret;



}
