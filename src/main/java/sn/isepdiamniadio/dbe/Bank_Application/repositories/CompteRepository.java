package sn.isepdiamniadio.dbe.Bank_Application.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isepdiamniadio.dbe.Bank_Application.entities.Compte;

public interface CompteRepository extends JpaRepository<Compte,Long> {
}
