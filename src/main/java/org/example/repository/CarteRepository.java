package org.example.repository;

import org.example.model.CarteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.math.BigDecimal;

@Repository
public interface CarteRepository extends JpaRepository<CarteModel, Integer> {

    CarteModel findByAutorAndDenumireAndIsbnAndEdituraAndPret(String autor, String denumire, String isbn, String editura, BigDecimal pretul);

}
