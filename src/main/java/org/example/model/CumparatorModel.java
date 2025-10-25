package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.*;

@Data
@Entity
@Table(name="cumparator")
@AllArgsConstructor
@NoArgsConstructor

public class CumparatorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="nume", length=50, nullable=false)
    private String nume;

    @Column(name="prenume", length=50, nullable=false)
    private String prenume;

    @Column(name="email", length=50, nullable=false, unique = true)
    private String email;

    @Column(name="adresa_livrare", length=50, nullable=false)
    private String adresa;

    @OneToMany(fetch = FetchType.LAZY, cascade= CascadeType.ALL, orphanRemoval = true, mappedBy = "cumparator")
    private List<ComandaModel> comenzi = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private UserModel user;


    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "cumparator_roles",
            joinColumns = @JoinColumn(name = "cumparator_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<RoleModel> roles = new HashSet<>();
}
