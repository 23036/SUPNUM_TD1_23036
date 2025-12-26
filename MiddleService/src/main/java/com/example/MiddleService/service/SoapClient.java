package com.example.MiddleService.service;


import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.example.soapclasses.*;

@Component
public class SoapClient extends WebServiceGatewaySupport {

    private final String URL = "http://localhost:8081/ws";

    public SoapClient(WebServiceTemplate webServiceTemplate) {
        setWebServiceTemplate(webServiceTemplate);
    }

    public Serveur getServeur(Long id){
        GetAllServeursRequest req = new GetAllServeursRequest();

        GetAllServeursResponse res = (GetAllServeursResponse)
                getWebServiceTemplate().marshalSendAndReceive(URL, req);

        for (Serveur s : res.getServeur()) {
            if (s.getId() != null && s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public java.util.List<Serveur> getAllServeurs(){
        GetAllServeursRequest req = new GetAllServeursRequest();

        GetAllServeursResponse res = (GetAllServeursResponse)
                getWebServiceTemplate().marshalSendAndReceive(URL, req);

        return res.getServeur();
    }

    public GetServeurStatusResponse getServeurStatus(Long id){
        GetServeurStatusRequest req = new GetServeurStatusRequest();
        req.setId(id);

        GetServeurStatusResponse res = (GetServeurStatusResponse)
                getWebServiceTemplate().marshalSendAndReceive(URL, req);

        return res;
    }

    public DemarrerServeurResponse demarrerServeur(Long id){
        DemarrerServeurRequest req = new DemarrerServeurRequest();
        req.setId(id);

        DemarrerServeurResponse res = (DemarrerServeurResponse)
                getWebServiceTemplate().marshalSendAndReceive(URL, req);

        return res;
    }

    public ArreterServeurResponse arreterServeur(Long id){
        ArreterServeurRequest req = new ArreterServeurRequest();
        req.setId(id);

        ArreterServeurResponse res = (ArreterServeurResponse)
                getWebServiceTemplate().marshalSendAndReceive(URL, req);

        return res;
    }
}

