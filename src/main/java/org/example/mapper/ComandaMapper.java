package org.example.mapper;
import org.example.dto.ComandaDto;
import org.example.model.ComandaModel;

public class ComandaMapper {
    public static ComandaModel toEntity(ComandaDto comandaDto) {
        ComandaModel comandaModel = new ComandaModel();
        comandaModel.setDataProcurarii(comandaDto.getDataProcurarii());
        comandaModel.setStatutul(comandaDto.getStatutul());
        comandaModel.setCumparator(CumparatorMapper.toEntity(comandaDto.getCumparator()));
        return comandaModel;
    }
    public static ComandaDto toDto(ComandaModel comandaModel) {
        return new ComandaDto(
                comandaModel.getComandaId(),
                comandaModel.getDataProcurarii(),
                comandaModel.getStatutul(),
                CumparatorMapper.toDto(comandaModel.getCumparator())
        );
    }
}
