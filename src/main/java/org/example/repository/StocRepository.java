package org.example.repository;

import org.example.model.CarteModel;
import org.example.model.StocModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface StocRepository extends JpaRepository<StocModel, Integer> {

    StocModel findByCarteAndCantitate(CarteModel carte, int cantitate);

}
