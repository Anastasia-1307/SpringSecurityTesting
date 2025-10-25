package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarteDto {
    private int carteId;
    private String denumire;
    private String autor;
    private String isbn;
    private String editura;
    private BigDecimal pret;





}