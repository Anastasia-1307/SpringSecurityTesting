package org.example.repository;


import org.example.model.CarteModel;
import org.example.model.ComandaModel;
import org.example.model.OrderItemModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.math.BigDecimal;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemModel, Integer> {
    OrderItemModel findByComandaAndCarteAndCantitateAndPretUnitateAndPretTotal(
            ComandaModel comanda,
            CarteModel carte,
            int cantitate,
            BigDecimal pretUnitate,
            BigDecimal pretTotal
    );

}
