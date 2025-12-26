package com.example.SOA_TD1.dao;
import com.example.SOA_TD1.model.Serveur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServeurRepository extends JpaRepository<Serveur ,Long>{

}


