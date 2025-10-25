package org.example.mapper;

import org.example.dto.StocDto;
import org.example.model.CarteModel;
import org.example.model.StocModel;

public class StocMapper {

    public static StocModel toEntity(StocDto stocDto) {
        StocModel stocModel = new StocModel();
        stocModel.setCantitate(stocDto.getCantitate());

        // dacă DTO conține carteId, îl mapăm manual în entitate
        if (stocDto.getCarteId() != 0) {
            CarteModel carte = new CarteModel();
            carte.setCarteId(stocDto.getCarteId());
            stocModel.setCarte(carte);
        }

        return stocModel;
    }

    public static StocDto toDto(StocModel stocModel) {
        StocDto dto = new StocDto();
        dto.setId(stocModel.getId());
        dto.setCantitate(stocModel.getCantitate());

        if (stocModel.getCarte() != null) {
            dto.setCarteId(stocModel.getCarte().getCarteId());
        }

        return dto;
    }
}
