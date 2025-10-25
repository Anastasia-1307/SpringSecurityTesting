package org.example.controller;

import jakarta.persistence.criteria.Order;
import lombok.RequiredArgsConstructor;
import org.example.dto.OrderItemDto;
import org.example.exception.CumparatorNotFound;
import org.example.exception.OrderItemNotFound;
import org.example.model.OrderItemModel;
import org.example.service.OrderItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/orderitem")
@RequiredArgsConstructor
public class OrderItemController {
    private final OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<OrderItemDto> adaugaOrderItem(@RequestBody OrderItemDto orderItemDto) {
        OrderItemDto salvat = orderItemService.adaugaItem(orderItemDto);
        return new ResponseEntity<>(salvat, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<OrderItemDto> gasesteOrderItem(@PathVariable int id) {
        Optional<OrderItemDto> orderItemId = orderItemService.gasesteOrderItem(id);
        return orderItemId
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new OrderItemNotFound("Itemul nu a fost găsit!"));
    }

    @GetMapping()
    public ResponseEntity<List<OrderItemDto>> gasesteToateOrderItem() {
        List<OrderItemDto> items = orderItemService.gasesteToateOrderItem();
        return ResponseEntity.ok(items);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItemDto> updateCompleteOrderItem(@PathVariable int id, @RequestBody OrderItemDto orderItemDto) {
        Optional<OrderItemDto> orderItemActualizat = orderItemService.updateCompleteOrderItem(id, orderItemDto);
        return orderItemActualizat.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<OrderItemDto> updatePretUnitate(@PathVariable int id, @RequestParam BigDecimal pretUnitate){
        Optional<OrderItemDto> pretUnitateActualizat = orderItemService.updatePretUnitate(id, pretUnitate);
        return pretUnitateActualizat.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrderItem(@PathVariable int id) {
        orderItemService.deleteOrderItem(id);
        return ResponseEntity.noContent().build();
    }



}
