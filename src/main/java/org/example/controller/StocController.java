package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.StocDto;
import org.example.exception.StocNotFound;
import org.example.model.StocModel;
import org.example.service.StocService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/stoc")
@RequiredArgsConstructor
public class StocController {
    private final StocService stocService;

    @PostMapping
    public ResponseEntity<StocDto> adaugaStoc(@RequestBody StocDto stocDto) {
        StocDto salvat = stocService.adaugaStoc(stocDto);
        return new ResponseEntity<>(salvat, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<StocDto> gasesteStoc(@PathVariable int id){
        Optional<StocDto> stocId = stocService.gasesteStoc(id);
        return stocId
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new StocNotFound("Stocul cu ID " + id + " nu există"));
    }
    @GetMapping()
    public ResponseEntity<List<StocDto>> gasesteToateStocurile() {
        List<StocDto> stocuri =  stocService.gasesteToateStocurile();
        return ResponseEntity.ok(stocuri);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StocDto> updateCompleteStoc(@PathVariable int id, @RequestBody StocDto stocDto) {
        Optional<StocDto> stocActualizat = stocService.updateCompleteStoc(id, stocDto);
        return stocActualizat.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StocDto> updateCantitate(@PathVariable int id, @RequestParam int cantitate){
        Optional<StocDto> cantitateActualizata = stocService.updateCantitate(id, cantitate);
        return cantitateActualizata.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStoc(@PathVariable int id){
        stocService.deleteStoc(id);
        return ResponseEntity.noContent().build();
}

}


