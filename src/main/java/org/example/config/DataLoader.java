package org.example.config;

import jakarta.annotation.PostConstruct;
import org.example.dto.CarteDto;
import org.example.dto.ComandaDto;
import org.example.dto.CumparatorDto;
import org.example.dto.OrderItemDto;
import org.example.mapper.CumparatorMapper;
import org.example.model.CarteModel;
import org.example.model.ComandaModel;
import org.example.model.CumparatorModel;
import org.example.service.CarteService;
import org.example.service.ComandaService;
import org.example.service.CumparatorService;
import org.example.service.OrderItemService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader {

    private final CarteService carteService;
    private final ComandaService comandaService;
    private final OrderItemService orderItemService;
    private final CumparatorService cumparatorService;
    private final CumparatorMapper cumparatorMapper; // trebuie injectat

    public DataLoader(CarteService carteService,
                      ComandaService comandaService,
                      OrderItemService orderItemService,
                      CumparatorService cumparatorService,
                      CumparatorMapper cumparatorMapper) { // injectăm mapper
        this.carteService = carteService;
        this.comandaService = comandaService;
        this.orderItemService = orderItemService;
        this.cumparatorService = cumparatorService;
        this.cumparatorMapper = cumparatorMapper;
    }

    @PostConstruct
    public void loadInitialData() {
        // Creezi cumpărător DTO
        CumparatorDto cumparatorDto = new CumparatorDto();
        cumparatorDto.setNume("Popescu");
        cumparatorDto.setPrenume("Ion");
        cumparatorDto.setEmail("ion.popescu@email.com");
        cumparatorDto.setAdresa("Str. Ion Creangă 123");
        cumparatorDto = cumparatorService.adaugaCumparator(cumparatorDto);

        // Creezi carte DTO
        CarteDto carteDto = new CarteDto();
        carteDto.setDenumire("Marile Speranțe");
        carteDto.setAutor("Charles Dickens");
        carteDto.setPret(new BigDecimal("60.99"));
        carteDto.setIsbn("8907654563213");
        carteDto.setEditura("Corint");

        carteDto = carteService.adaugaCarte(carteDto);

        // Creezi comanda DTO
        ComandaDto comandaDto = new ComandaDto();
        comandaDto.setCumparator(cumparatorDto);
        comandaDto.setDataProcurarii(LocalDate.now());
        comandaDto.setStatutul("INIT");
        comandaDto = comandaService.adaugaComanda(comandaDto);


        // Creezi OrderItem DTO
        OrderItemDto itemDto = new OrderItemDto();
        itemDto.setCarteId(carteDto.getCarteId());
        itemDto.setComandaId(comandaDto.getComandaId());
        itemDto.setCantitate(2);
        itemDto.setPretUnitate(carteDto.getPret());
        itemDto.setPretTotal(carteDto.getPret().multiply(BigDecimal.valueOf(itemDto.getCantitate())));

        // **Cheamă serviciul cu DTO și ID-uri**
        // Trebuie să ai în serviciu o metodă de genul:
        // adaugaItem(OrderItemDto itemDto, Long carteId, Long comandaId)
        orderItemService.adaugaItem(itemDto);
    }
}
