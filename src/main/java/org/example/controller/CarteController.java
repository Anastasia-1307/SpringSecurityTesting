package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.CarteDto;
import org.example.exception.CarteNotFound;
import org.example.model.CarteModel;
import org.example.service.CarteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/carte")
@RequiredArgsConstructor
public class CarteController {

    private final CarteService carteService;

    // CREATE - Adaugă carte
    @PostMapping
    public ResponseEntity<CarteDto> adaugaCarte(@RequestBody CarteDto carteDto) {
        CarteDto salvata = carteService.adaugaCarte(carteDto);
        return new ResponseEntity<>(salvata, HttpStatus.CREATED);
    }

    // READ - Găsește carte după ID
    @GetMapping("/{id}")
    public ResponseEntity<CarteModel> gasesteCarte(@PathVariable int id) {
        Optional<CarteModel> carteId = carteService.gasesteCarte(id);
        return carteId.map(ResponseEntity::ok)
                .orElseThrow(() -> new CarteNotFound("Cartea nu a fost găsită!"));
    }

    // READ - Toate cărțile
    @GetMapping
    public ResponseEntity<List<CarteDto>> gasesteToateCartile() {
        List<CarteDto> carti = carteService.gasesteToateCartile();
        return ResponseEntity.ok(carti);
    }

    // UPDATE complet (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<CarteDto> updateCompletCarte(@PathVariable int id, @RequestBody CarteDto carteDto) {
        Optional<CarteDto> updated = carteService.updateCompletCarte(id, carteDto);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE preț (PATCH)
    @PatchMapping("/{id}/pret")
    public ResponseEntity<CarteDto> updatePret(@PathVariable int id, @RequestParam BigDecimal pretNou) {
        Optional<CarteDto> updated = carteService.updatePretul(id, pretNou);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE carte
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarte(@PathVariable int id) {
        carteService.deleteCarte(id);
        return ResponseEntity.noContent().build();
    }
}
