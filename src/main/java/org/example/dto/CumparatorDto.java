package org.example.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CumparatorDto {
    private int cumparatorId;
    private String nume;
    private String prenume;
    private String email;
    private String adresa;
    private Long userId;

}