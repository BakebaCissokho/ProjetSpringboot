package sn.isepdiamniadio.dbe.Bank_Application.controller;

import sn.isepdiamniadio.dbe.Bank_Application.entities.Compte;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Client;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.CompteRepository;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.ClientRepository;
import sn.isepdiamniadio.dbe.Bank_Application.services.BankService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BankController {

    private final ClientRepository clientRepository;
    private final BankService bankService;

    public BankController(ClientRepository clientRepository, BankService bankService) {
        this.clientRepository = clientRepository;
        this.bankService = bankService;
    }

    // Accessible par USER et ADMIN
    @GetMapping("/clients")
    public ResponseEntity<List<Client>> getClients() {
        return ResponseEntity.ok(clientRepository.findAll());
    }

    // Accessible par USER et ADMIN
    @GetMapping("/solde/{id}")
    public ResponseEntity<?> getSolde(@PathVariable Long id) {
        try {
            Compte compte = bankService.findCompteById(id);
            return ResponseEntity.ok(Map.of("solde", compte.getSolde()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of("erreur", e.getMessage()));
        }
    }

    // Accessible par ADMIN
    @PostMapping("/create")
    public ResponseEntity<?> createCompte(@RequestBody Compte compte) {
        try {
            return ResponseEntity.status(201).body(bankService.createCompte(compte));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
        }
    }

    // Accessible seulement par USER
    @PostMapping("/transfere")
    public ResponseEntity<?> transfert(@RequestParam Long sourceId, @RequestParam Long destId, @RequestParam double montant) {
        try {
            bankService.transfere(sourceId, destId, montant);
            return ResponseEntity.ok(Map.of("message", "Transfert effectué avec succès"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
        }
    }
}