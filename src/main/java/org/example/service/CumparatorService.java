package org.example.service;
import java.util.*;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.dto.CumparatorDto;

import org.example.mapper.CumparatorMapper;

import org.example.model.CumparatorModel;
import org.example.repository.CumparatorRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CumparatorService {
    private final CumparatorRepository cumparatorRepository;


    public CumparatorDto adaugaCumparator(CumparatorDto cumparatorDto) {
        CumparatorModel cumparatorModel = CumparatorMapper.toEntity(cumparatorDto);
        CumparatorModel cumparatorSalvat = cumparatorRepository.save(cumparatorModel);
        return CumparatorMapper.toDto(cumparatorSalvat);
    }

    public Optional<CumparatorDto> gasesteCumparator(int id) {
        return cumparatorRepository.findById(id).map(CumparatorMapper::toDto);
    }

    public List<CumparatorDto> gasesteTotiCumparatorii() {
        return cumparatorRepository.findAll().stream().map(CumparatorMapper::toDto).toList();
    }


    public Optional<CumparatorDto> updateCompleteCumparator(int id, CumparatorDto cumparatorDto) {
        return cumparatorRepository.findById(id).map(existingCumparator -> {
            existingCumparator.setNume(cumparatorDto.getNume());
            existingCumparator.setPrenume(cumparatorDto.getPrenume());
            existingCumparator.setEmail(cumparatorDto.getEmail());
            existingCumparator.setAdresa(cumparatorDto.getAdresa());
            CumparatorModel cumparatorModel = cumparatorRepository.save(existingCumparator);
            return CumparatorMapper.toDto(cumparatorModel);
        });

    }

    public Optional<CumparatorDto> updateAdresa(int id, String adresa) {
        return cumparatorRepository.findById(id).map(existingCumparator -> {
            existingCumparator.setAdresa(adresa);
            CumparatorModel updated = cumparatorRepository.save(existingCumparator);
            return CumparatorMapper.toDto(updated);
        });
    }

    public void deleteCumparator(int id) {
        cumparatorRepository.deleteById(id);
    }
}
