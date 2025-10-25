package org.example.mapper;
import org.example.dto.CarteDto;
import org.example.model.CarteModel;

public class CarteMapper {
    public static CarteModel toEntity(CarteDto carteDto) {
        CarteModel carteModel = new CarteModel();
        carteModel.setDenumire(carteDto.getDenumire());
        carteModel.setAutor(carteDto.getAutor());
        carteModel.setIsbn(carteDto.getIsbn());
        carteModel.setEditura(carteDto.getEditura());
        carteModel.setPret(carteDto.getPret());
        return carteModel;
    }

    public static CarteDto toDto(CarteModel carteModel) {
        return new CarteDto(
                carteModel.getCarteId(),
                carteModel.getDenumire(),
                carteModel.getAutor(),
                carteModel.getIsbn(),
                carteModel.getEditura(),
                carteModel.getPret()
        );
    }
}
