package org.example.repository;

import org.example.model.ComandaModel;
import org.example.model.CumparatorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.time.LocalDate;

@Repository
public interface ComandaRepository extends JpaRepository<ComandaModel, Integer> {
    ComandaModel findByDataProcurariiAndCumparatorAndStatutul(LocalDate data, CumparatorModel cumparator, String statutul);

}
