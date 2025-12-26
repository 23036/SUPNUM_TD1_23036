package com.example.consommateur.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.consommateur.model.Serveur;


import java.util.Arrays;
import java.util.List;

@Service
public class MiddleConsumerService {

    private final RestTemplate restTemplate;
    private final String BASE_URL = "http://localhost:8082/api/middle/serveurs";

    public MiddleConsumerService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public Serveur getServeur(Long id){
        return restTemplate.getForObject(BASE_URL + "/" + id, Serveur.class);
    }

    public List<Serveur> getAllServers() {
        Serveur[] arr = restTemplate.getForObject(BASE_URL, Serveur[].class);
        return Arrays.asList(arr == null ? new Serveur[0] : arr);
    }

    public Serveur getServerStatus(Long id) {
        return restTemplate.getForObject(BASE_URL + "/" + id + "/status", Serveur.class);
    }

    public Serveur startServer(Long id) {
        return restTemplate.postForObject(BASE_URL + "/" + id + "/start", null, Serveur.class);
    }

    public Serveur stopServer(Long id) {
        return restTemplate.postForObject(BASE_URL + "/" + id + "/stop", null, Serveur.class);
    }
} 
