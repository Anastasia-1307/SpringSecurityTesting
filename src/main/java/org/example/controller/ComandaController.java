package org.example.controller;

import java.util.*;

import lombok.RequiredArgsConstructor;
import org.example.dto.ComandaDto;
import org.example.exception.ComandaNotFound;
import org.example.model.ComandaModel;
import org.example.service.ComandaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comanda")
@RequiredArgsConstructor
public class ComandaController {
private final ComandaService comandaService;

    @PostMapping
    public ResponseEntity<ComandaDto> adaugaComanda(@RequestBody ComandaDto comandaDto){
        ComandaDto salvata = comandaService.adaugaComanda(comandaDto);
        return new ResponseEntity<>(salvata, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComandaModel> gasesteComanda(@PathVariable int id){
        Optional<ComandaModel> comandaId = comandaService.gasesteComanda(id);
        return comandaId
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ComandaNotFound("Comanda nu a fost găsită!"));
    }

    @GetMapping()
    public ResponseEntity<List<ComandaDto>> gasesteToateComenzile() {
        List<ComandaDto> comenzi = comandaService.gasesteToateComenzile();
        return ResponseEntity.ok(comenzi);
    }

    @PutMapping("/{id}") //actualizarea unui obiect intreg
    public ResponseEntity<ComandaDto> updateCompleteComanda(@PathVariable int id, @RequestBody ComandaDto comandaDto) {
        Optional<ComandaDto> comandaActualizata = comandaService.updateCompletComanda(id, comandaDto);
        return comandaActualizata.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}") //actualizarea statutului
    public ResponseEntity<ComandaDto> updateStatutul(@PathVariable int id, @RequestParam String statutNou) {
        Optional<ComandaDto> stocActualizat = comandaService.updateStatutul(id, statutNou);
        return stocActualizat.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComanda(@PathVariable int id) {
        comandaService.deleteComanda(id);
        return ResponseEntity.noContent().build();
    }


}
