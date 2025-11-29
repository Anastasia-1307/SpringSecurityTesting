package org.example.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.dto.CarteDto;
import org.example.dto.ComandaDto;
import org.example.dto.OrderItemDto;
import org.example.mapper.CarteMapper;
import org.example.mapper.ComandaMapper;
import org.example.mapper.CumparatorMapper;
import org.example.mapper.OrderItemMapper;
import org.example.model.CarteModel;
import org.example.model.ComandaModel;
import org.example.model.OrderItemModel;
import org.example.repository.OrderItemRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
@Service
@RequiredArgsConstructor
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final CarteService carteService;
    private final ComandaService comandaService;

    @PreAuthorize("hasRole('ADMIN')")
    public OrderItemDto adaugaItem(OrderItemDto dto) {

        // Ia entitățile existente direct din DB
        CarteModel carte = carteService.gasesteCarte(dto.getCarteId())
                .orElseThrow(() -> new RuntimeException("Carte nu există!"));

        ComandaModel comanda = comandaService.gasesteComanda(dto.getComandaId())
                .orElseThrow(() -> new RuntimeException("Comanda nu există!"));

        // Creează entity
        OrderItemModel orderItem = new OrderItemModel();
        orderItem.setCantitate(dto.getCantitate());
        orderItem.setPretUnitate(dto.getPretUnitate());
        orderItem.setPretTotal(dto.getPretTotal());
        orderItem.setCarte(carte);
        orderItem.setComanda(comanda);

        // Salvează în DB
        OrderItemModel salvat = orderItemRepository.save(orderItem);

        return OrderItemMapper.toDto(salvat);
    }

    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public Optional<OrderItemDto> gasesteOrderItem(int id) {
        return orderItemRepository.findById(id).map(OrderItemMapper::toDto);
    }

    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public List<OrderItemDto> gasesteToateOrderItem() {
        return orderItemRepository.findAll().stream()
                .map(OrderItemMapper::toDto)
                .toList();
    }
    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public Optional<OrderItemDto> updateCompleteOrderItem(int id, OrderItemDto dto) {
        return orderItemRepository.findById(id).map(item -> {
            item.setCantitate(dto.getCantitate());
            item.setPretUnitate(dto.getPretUnitate());
            item.setPretTotal(dto.getPretTotal());
            OrderItemModel updated = orderItemRepository.save(item);
            return OrderItemMapper.toDto(updated);
        });
    }
    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public Optional<OrderItemDto> updatePretUnitate(int id, BigDecimal pret) {
        return orderItemRepository.findById(id).map(item -> {
            item.setPretUnitate(pret);
            OrderItemModel updated = orderItemRepository.save(item);
            return OrderItemMapper.toDto(updated);
        });
    }

    @PreAuthorize("hasRole('ADMIN') OR hasRole('VANZATOR')")
    public void deleteOrderItem(int id) {
        orderItemRepository.deleteById(id);
    }
}
