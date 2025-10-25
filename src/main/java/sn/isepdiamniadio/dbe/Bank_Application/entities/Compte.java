package sn.isepdiamniadio.dbe.Bank_Application.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "compte") // facultatif: ajuste le nom de la table si nécessaire
@Data
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private double solde;

    @ManyToOne
    @JoinColumn(name = "client_id") // adapte le nom de la colonne si nécessaire
    private Client client;
}