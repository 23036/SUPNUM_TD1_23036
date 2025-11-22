package com.example.SOA_TD1.service;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.example.SOA_TD1.dao.ServeurRepository;
import com.example.SOA_TD1.model.Serveur;
import java.util.List;

@Service
public class ServeurService{
    private final ServeurRepository repo;
    public ServeurService(ServeurRepository repo) {
        this.repo = repo;
    }


    public Serveur createServeur(Serveur serveur) {
        return repo.save(serveur);
}

public List<Serveur> getAll(){
    return repo.findAll();
}

public Serveur rename(Long id, String newName){
    Serveur serveur=repo.findById(id).orElseThrow();
    serveur.setName(newName);
    return repo.save(serveur);
}

public Boolean getStatus(Long id){
    Serveur serveur=repo.findById(id).orElseThrow();
    return serveur.getStatus();
}

public Serveur demarrerServeur(Long id){
    Serveur serveur=repo.findById(id).orElseThrow();
    serveur.setStatus(true);
    return repo.save(serveur);
}

public Serveur arreterServeur(Long id){
    Serveur serveur=repo.findById(id).orElseThrow();
    serveur.setStatus(false);
    return repo.save(serveur);
}
// delete

public void deleteServeur(Long id){
    Serveur serveur=repo.findById(id).orElseThrow();
    if (serveur.getStatus()) {
        throw new IllegalStateException("Cannot delete a running server");
        
    }
    repo.deleteById(id);
}
}
