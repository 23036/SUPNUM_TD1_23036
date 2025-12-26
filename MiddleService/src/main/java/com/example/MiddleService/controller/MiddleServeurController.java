package com.example.MiddleService.controller;
import com.example.MiddleService.service.SoapClient;
import com.example.soapclasses.*;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/middle/serveurs")
public class MiddleServeurController {

    private final SoapClient soapClient;

    public MiddleServeurController(SoapClient soapClient){
        this.soapClient = soapClient;
    }

    @GetMapping("/{id}")
    public Serveur getServeur(@PathVariable Long id){
        return soapClient.getServeur(id);
    }

    @GetMapping
    public ResponseEntity<List<Serveur>> getAllServers() {
        List<Serveur> servers = soapClient.getAllServeurs();
        return ResponseEntity.ok(servers);
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<GetServeurStatusResponse> getServerStatus(@PathVariable Long id) {
        GetServeurStatusResponse response = soapClient.getServeurStatus(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<DemarrerServeurResponse> startServer(@PathVariable Long id) {
        DemarrerServeurResponse response = soapClient.demarrerServeur(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/stop")
    public ResponseEntity<ArreterServeurResponse> stopServer(@PathVariable Long id) {
        ArreterServeurResponse response = soapClient.arreterServeur(id);
        return ResponseEntity.ok(response);
    }
} 

