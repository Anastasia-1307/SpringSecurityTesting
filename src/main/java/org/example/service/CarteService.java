package org.example.service;
import jakarta.annotation.PostConstruct;
import lombok.*;
import org.example.dto.CarteDto;
import org.example.mapper.CarteMapper;
import org.example.model.*;
import org.example.repository.CarteRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.*;

import java.math.BigDecimal;
import java.util.*;


@Service
@RequiredArgsConstructor
public class CarteService {

    private final CarteRepository carteRepository;


    @PreAuthorize("hasRole('ADMIN')")
    public CarteDto adaugaCarte(CarteDto carteDto) {
        CarteModel carte = CarteMapper.toEntity(carteDto);      // DTO -> Model
        CarteModel salvata = carteRepository.save(carte);       // Salvează în DB
        return CarteMapper.toDto(salvata);                      // Model -> DTO
    }


    @PreAuthorize("hasRole('ADMIN') or hasRole('VANZATOR')")
    public Optional<CarteModel> gasesteCarte(int id) {
        return carteRepository.findById(id);
                                    // Model -> DTO
    }

    // Toate cărțile
    @PreAuthorize("hasRole('ADMIN') or hasRole('VANZATOR')")
    public List<CarteDto> gasesteToateCartile() {
        return carteRepository.findAll()
                .stream()
                .map(CarteMapper::toDto)                      // Model -> DTO
                .toList();
    }

    // Update complet (PUT)
    @PreAuthorize("hasRole('ADMIN')")
    public Optional<CarteDto> updateCompletCarte(int id, CarteDto carteDto) {
        return carteRepository.findById(id)
                .map(existing -> {
                    existing.setDenumire(carteDto.getDenumire());
                    existing.setAutor(carteDto.getAutor());
                    existing.setIsbn(carteDto.getIsbn());
                    existing.setEditura(carteDto.getEditura());
                    existing.setPret(carteDto.getPret());
                    CarteModel updated = carteRepository.save(existing);
                    return CarteMapper.toDto(updated);        // Model -> DTO
                });
    }

    // Update preț (PATCH)
    @PreAuthorize("hasRole('ADMIN')")
    public Optional<CarteDto> updatePretul(int id, BigDecimal pretNou) {
        return carteRepository.findById(id)
                .map(existing -> {
                    existing.setPret(pretNou);
                    CarteModel updated = carteRepository.save(existing);
                    return CarteMapper.toDto(updated);        // Model -> DTO
                });
    }

    // Ștergere carte
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCarte(int id){
        carteRepository.deleteById(id);
    }
}
