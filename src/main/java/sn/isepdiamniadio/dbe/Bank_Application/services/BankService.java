package sn.isepdiamniadio.dbe.Bank_Application.services;

import org.springframework.stereotype.Service;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Compte;
import sn.isepdiamniadio.dbe.Bank_Application.repositories.CompteRepository;

import java.util.List;

@Service
public class BankService {
    private final CompteRepository compteRepository;

    public BankService(CompteRepository compteRepository){
        this.compteRepository = compteRepository;
    }

    public List<Compte> getAllComptes(){
        return compteRepository.findAll();
    }

    public Compte createCompte(Compte compte){
        return compteRepository.save(compte);
    }

    public Compte findCompteById(Long id){
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte non trouve"));
    }

    public void transfere(Long sourceId, Long destId, double montant){
        if (montant <= 0) throw new IllegalArgumentException("Montant invalide");

        Compte source = findCompteById(sourceId);
        Compte dest = findCompteById(destId);

        if (source.getSolde() < montant)
            throw new RuntimeException("Solde insuffisant");

        source.setSolde(source.getSolde() - montant);
        dest.setSolde(dest.getSolde() + montant);

        compteRepository.save(source);
        compteRepository.save(dest);
    }
}