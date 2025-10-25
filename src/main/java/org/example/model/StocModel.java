package org.example.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name="stoc")
@AllArgsConstructor
@NoArgsConstructor
public class StocModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @OneToOne
    @JoinColumn(name= "carte_id", nullable = false)
    private CarteModel carte;

    @Column(name="cantitate", nullable = false)
    private int cantitate;

}
