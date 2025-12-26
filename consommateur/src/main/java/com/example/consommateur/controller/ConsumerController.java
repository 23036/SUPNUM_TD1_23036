package com.example.consommateur.controller;
import com.example.consommateur.model.Serveur;
import com.example.consommateur.service.MiddleConsumerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client/serveurs")
public class ConsumerController {

    private final MiddleConsumerService service;

    public ConsumerController(MiddleConsumerService service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public Serveur afficherServeur(@PathVariable Long id){
        return service.getServeur(id);
    }

    @GetMapping
    public List<Serveur> getAllServers() {
        return service.getAllServers();
    }

    @GetMapping("/{id}/status")
    public Serveur getServerStatus(@PathVariable Long id) {
        return service.getServerStatus(id);
    }

    @PostMapping("/{id}/start")
    public Serveur startServer(@PathVariable Long id) {
        return service.startServer(id);
    }

    @PostMapping("/{id}/stop")
    public Serveur stopServer(@PathVariable Long id) {
        return service.stopServer(id);
    }
}

