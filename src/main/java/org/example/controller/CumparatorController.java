package org.example.controller;

import java.util.*;
import lombok.RequiredArgsConstructor;
import org.example.dto.CumparatorDto;

import org.example.exception.CumparatorNotFound;
import org.example.service.CumparatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cumparator")
@RequiredArgsConstructor
public class CumparatorController {
    private final CumparatorService cumparatorService;

    @PostMapping
    public ResponseEntity<CumparatorDto> adaugaCumparator(@RequestBody CumparatorDto cumparatorDto) {
        CumparatorDto salvat = cumparatorService.adaugaCumparator(cumparatorDto);
        return new ResponseEntity<>(salvat, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CumparatorDto> gasesteCumparator(@PathVariable int id) {
        Optional<CumparatorDto> cumparatorId = cumparatorService.gasesteCumparator(id);
        return cumparatorId
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new CumparatorNotFound("Cumpărătorul nu a fost găsit!"));
    }

    @GetMapping()
    public ResponseEntity<List<CumparatorDto>> gasesteTotiCumparatorii(){
        List<CumparatorDto> cumparatori = cumparatorService.gasesteTotiCumparatorii();
        return ResponseEntity.ok(cumparatori);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CumparatorDto> updateCompleteCumparatori(@PathVariable int id, @RequestBody CumparatorDto cumparatorDto) {
        Optional<CumparatorDto> cumparatorActualizat = cumparatorService.updateCompleteCumparator(id, cumparatorDto);
        return cumparatorActualizat.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CumparatorDto> updateAdresa(@PathVariable int id, @RequestParam String adresaNoua) {
        Optional<CumparatorDto> adresaActualizata = cumparatorService.updateAdresa(id, adresaNoua);
        return adresaActualizata.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCumparator(@PathVariable int id) {
        cumparatorService.deleteCumparator(id);
        return ResponseEntity.noContent().build();
    }

}
