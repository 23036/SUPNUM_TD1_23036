package com.example.SOA_TD1;
import com.example.SOA_TD1.model.Serveur;
import com.example.SOA_TD1.service.ServeurService;
import com.example.SOA_TD1.soap.serveurs.*; 
import org.springframework.beans.BeanUtils;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class ServeurEndpoint {
    private static final String NAMESPACE_URI = "http://example.com/SOA_TD1/serveurs";

    private final ServeurService serveurService;

    public ServeurEndpoint(ServeurService serveurService ) {
        this.serveurService = serveurService;
    }

    
    private com.example.SOA_TD1.soap.serveurs.Serveur convertToSoapServeur(com.example.SOA_TD1.model.Serveur modelServeur) {
        com.example.SOA_TD1.soap.serveurs.Serveur soapServeur = new com.example.SOA_TD1.soap.serveurs.Serveur();
        BeanUtils.copyProperties(modelServeur, soapServeur);
        return soapServeur;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServeurRequest")
    @ResponsePayload
    public CreateServeurResponse createServeur(@RequestPayload CreateServeurRequest request) {
        com.example.SOA_TD1.model.Serveur newServeur = new com.example.SOA_TD1.model.Serveur();
        newServeur.setName(request.getName());
        newServeur.setIpAddress(request.getIpAddress());
        newServeur.setStatus(true); 

        com.example.SOA_TD1.model.Serveur savedServeur = serveurService.createServeur(newServeur);

        CreateServeurResponse response = new CreateServeurResponse();
        response.setServeur(convertToSoapServeur(savedServeur));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllServeursRequest")
    @ResponsePayload
    public GetAllServeursResponse getAllServeurs(@RequestPayload GetAllServeursRequest request) {
        List<com.example.SOA_TD1.model.Serveur> serveurs = serveurService.getAll();
        GetAllServeursResponse response = new GetAllServeursResponse();
        serveurs.forEach(s -> response.getServeur().add(convertToSoapServeur(s)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServeurRequest")
    @ResponsePayload
    public RenameServeurResponse renameServeur(@RequestPayload RenameServeurRequest request) {
        com.example.SOA_TD1.model.Serveur updatedServeur = serveurService.rename(request.getId(), request.getNewName());
        RenameServeurResponse response = new RenameServeurResponse();
        response.setServeur(convertToSoapServeur(updatedServeur));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServeurStatusRequest")
    @ResponsePayload
    public GetServeurStatusResponse getServeurStatus(@RequestPayload GetServeurStatusRequest request) {
        Boolean status = serveurService.getStatus(request.getId());
        GetServeurStatusResponse response = new GetServeurStatusResponse();
        response.setStatus(status);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "demarrerServeurRequest")
    @ResponsePayload
    public DemarrerServeurResponse demarrerServeur(@RequestPayload DemarrerServeurRequest request) {
        com.example.SOA_TD1.model.Serveur updatedServeur = serveurService.demarrerServeur(request.getId());
        DemarrerServeurResponse response = new DemarrerServeurResponse();
        response.setServeur(convertToSoapServeur(updatedServeur));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "arreterServeurRequest")
    @ResponsePayload
    public ArreterServeurResponse arreterServeur(@RequestPayload ArreterServeurRequest request) {
        com.example.SOA_TD1.model.Serveur updatedServeur = serveurService.arreterServeur(request.getId());
        ArreterServeurResponse response = new ArreterServeurResponse();
        response.setServeur(convertToSoapServeur(updatedServeur));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServeurRequest")
    @ResponsePayload
    public DeleteServeurResponse deleteServeur(@RequestPayload DeleteServeurRequest request) {
        DeleteServeurResponse response = new DeleteServeurResponse();
        try {
            serveurService.deleteServeur(request.getId());
            response.setSuccess(true);
        } catch (Exception e) {
            response.setSuccess(false);
        }
        return response;
    }
}
