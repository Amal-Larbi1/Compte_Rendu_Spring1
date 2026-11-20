package com.example.tp_foyer1.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter

@NoArgsConstructor @AllArgsConstructor
public class Universite{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idUniversite;
    private String nomUniversite;
    private String adresse;

    @OneToOne
    @JoinColumn(name="foyer_id")
    private Foyer foyer;

}