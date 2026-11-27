package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class ResponseHistorial implements Serializable {
    private String CodigoWS;
    private Respuesta respuesta;
    private String respuestaPersonalizada;

    public String getCodigoWS() {
        return CodigoWS;
    }

    public void setCodigoWS(String codigoWS) {
        CodigoWS = codigoWS;
    }

    public Respuesta getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(Respuesta respuesta) {
        this.respuesta = respuesta;
    }

    public String getRespuestaPersonalizada() {
        return respuestaPersonalizada;
    }

    public void setRespuestaPersonalizada(String respuestaPersonalizada) {
        this.respuestaPersonalizada = respuestaPersonalizada;
    }
}