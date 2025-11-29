package org.example.service;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.dto.StocDto;
import org.example.mapper.StocMapper;
import org.example.model.CarteModel;
import org.example.model.StocModel;
import org.example.repository.StocRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
@RequiredArgsConstructor
public class StocService {
    private final StocRepository stocRepository;

    private StocModel stoc;


    @PreAuthorize("hasRole('ADMIN')")
    public StocDto adaugaStoc(StocDto stocDto) {
        StocModel stocModel = StocMapper.toEntity(stocDto);
        StocModel stocSalvat = stocRepository.save(stocModel);
        return StocMapper.toDto(stocSalvat);
    }
    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public Optional<StocDto> gasesteStoc(int id) {
    return stocRepository.findById(id).map(StocMapper::toDto);
    }

    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public List<StocDto> gasesteToateStocurile() {
       return stocRepository.findAll().stream().map(StocMapper::toDto).toList();
    }



    @PreAuthorize("hasRole('ADMIN')")
    public Optional<StocDto> updateCompleteStoc(int id, StocDto stocDto) {
        return stocRepository.findById(id).map(existingStoc -> {
            existingStoc.setCantitate(stocDto.getCantitate());
            StocModel stocModel = stocRepository.save(existingStoc);
            return StocMapper.toDto(stocModel);
        });
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Optional<StocDto> updateCantitate(int id, int cantitate) {
        return stocRepository.findById(id).map(existingStoc -> {
            existingStoc.setCantitate(cantitate);
            StocModel updated = stocRepository.save(existingStoc);
            return StocMapper.toDto(updated);
        });
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteStoc(int id){
        stocRepository.deleteById(id);
    }
}
