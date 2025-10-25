package org.example.mapper;
import org.example.dto.CarteDto;
import org.example.dto.ComandaDto;
import org.example.dto.OrderItemDto;
import org.example.model.OrderItemModel;

public class OrderItemMapper {

    public static OrderItemDto toDto(OrderItemModel model) {
        return new OrderItemDto(
                model.getCarte().getCarteId(),
                model.getComanda().getComandaId(),
                model.getCantitate(),
                model.getPretUnitate(),
                model.getPretTotal()
        );
    }

}

