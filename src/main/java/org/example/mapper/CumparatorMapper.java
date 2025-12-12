package org.example.mapper;
import org.example.dto.CumparatorDto;
import org.example.model.CumparatorModel;
import org.springframework.stereotype.Component;


@Component
public class CumparatorMapper {
    public static CumparatorModel toEntity(CumparatorDto cumparatorDto) {
        CumparatorModel cumparatorModel = new CumparatorModel();
        cumparatorModel.setId(cumparatorDto.getCumparatorId());
        cumparatorModel.setNume(cumparatorDto.getNume());
        cumparatorModel.setPrenume(cumparatorDto.getPrenume());
        cumparatorModel.setAdresa(cumparatorDto.getAdresa());
        cumparatorModel.setEmail(cumparatorDto.getEmail());
        return cumparatorModel;
    }

    public static CumparatorDto toDto(CumparatorModel cumparatorModel) {
        Long userId = cumparatorModel.getUser() != null ? cumparatorModel.getUser().getId() : null;
        return new CumparatorDto(
                cumparatorModel.getId(),
                cumparatorModel.getNume(),
                cumparatorModel.getPrenume(),
                cumparatorModel.getEmail(),
                cumparatorModel.getAdresa(),
                userId
        );
    }
}
