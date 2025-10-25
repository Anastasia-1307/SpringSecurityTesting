package org.example.repository;

import org.example.model.CumparatorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public interface CumparatorRepository extends JpaRepository<CumparatorModel, Integer> {

    CumparatorModel findByNumeAndPrenumeAndEmailAndAdresa(String nume, String prenume, String email, String adresa);

    Optional<CumparatorModel> findByEmail(String email);
}
