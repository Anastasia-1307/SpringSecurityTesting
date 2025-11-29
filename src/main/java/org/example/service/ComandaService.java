package org.example.service;

import java.time.LocalDate;
import java.util.*;

import jakarta.annotation.PostConstruct;
import lombok.*;
import org.example.dto.ComandaDto;
import org.example.mapper.ComandaMapper;
import org.example.mapper.CumparatorMapper;
import org.example.model.*;
import org.example.repository.ComandaRepository;
import org.example.repository.CumparatorRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ComandaService {
    private final ComandaRepository comandaRepository;
    private final CumparatorRepository cumparatorRepository;

    @PreAuthorize("hasRole('ADMIN') or hasRole('CUMPARATOR')")
    public ComandaDto adaugaComanda(ComandaDto comandaDto) {
        ComandaModel comandaModel = ComandaMapper.toEntity(comandaDto);
        ComandaModel comandaSalvata = comandaRepository.save(comandaModel);
        return ComandaMapper.toDto(comandaSalvata);
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('CUMPARATOR')")
    public Optional<ComandaModel> gasesteComanda(int id) {
        return comandaRepository.findById(id);
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('CUMPARATOR')")
    public List<ComandaDto> gasesteToateComenzile(){
        return comandaRepository.findAll()
                .stream()
                .map(ComandaMapper::toDto)
                .toList();
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('CUMPARATOR')")
    public Optional<ComandaDto> updateCompletComanda(int id, ComandaDto comandaDto) {
        return comandaRepository.findById(id).map(existingComanda -> {
            existingComanda.setDataProcurarii(comandaDto.getDataProcurarii());
            existingComanda.setStatutul(comandaDto.getStatutul());
            existingComanda.setCumparator(CumparatorMapper.toEntity(comandaDto.getCumparator()));
            ComandaModel comandaModel = comandaRepository.save(existingComanda);
            return ComandaMapper.toDto(comandaModel);
        });
    }
    @PreAuthorize("hasRole('ADMIN') or hasRole('VANZATOR')")
    public Optional<ComandaDto> updateStatutul(int id, String statutul) {
        return comandaRepository.findById(id).map(existingComanda -> {
            existingComanda.setStatutul(statutul);
            ComandaModel updated = comandaRepository.save(existingComanda);
            return ComandaMapper.toDto(updated);
        });

    }
    @PreAuthorize("hasRole('ADMIN')")
        public void deleteComanda(int id){
          comandaRepository.deleteById(id);
        }

}
