package org.example.dto;

import lombok.*;
import org.example.model.CumparatorModel;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComandaDto {
    private int comandaId;
    private LocalDate dataProcurarii;
    private String statutul;
    private CumparatorDto cumparator;


}