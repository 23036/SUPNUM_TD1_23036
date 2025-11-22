package com.example.SOA_TD1.controller;
import org.springframework.web.bind.annotation.RestController;
import com.example.SOA_TD1.dao.ServeurRepository;
import com.example.SOA_TD1.service.ServeurService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.SOA_TD1.model.Serveur;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("api/serveurs")

public class ServeurController  {
    private final ServeurService serveurService;;

 public ServeurController(ServeurService serveurService) {
        this.serveurService = serveurService;
    }
    
    @PostMapping
    public Serveur  createServeur(@RequestBody  Serveur serveur){
        return serveurService.createServeur(serveur);
    }
    @GetMapping
    public List<Serveur> getAll(){
        return serveurService.getAll();
    }
    @PutMapping("/{id}/rename")
    public void rename( @PathVariable  Long id, @RequestParam String newName){
        Serveur serveur=serveurService.rename(id,newName);
    }
@GetMapping("/{id}/status")
public Boolean getStatus(@PathVariable Long id){
    return serveurService.getStatus(id);
}
@PutMapping("/{id}/demarrer")
public Serveur demarrerServeur(@PathVariable Long id){
    return serveurService.demarrerServeur(id);
    
}
@PutMapping("/{id}/arreter")
public Serveur arreterServeur(@PathVariable Long id){
    return serveurService.arreterServeur(id);  
}
// delete mapping
@DeleteMapping("/{id}")
public void deleteServeur(@PathVariable Long id){
    serveurService.deleteServeur(id);
}
}