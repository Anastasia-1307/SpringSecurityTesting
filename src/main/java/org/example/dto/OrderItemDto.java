package org.example.dto;
import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDto {
    private int carteId;
    private int comandaId;
    private int cantitate;
    private BigDecimal pretUnitate;
    private BigDecimal pretTotal;
}