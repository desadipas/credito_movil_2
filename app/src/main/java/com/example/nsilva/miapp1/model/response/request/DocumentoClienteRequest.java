package com.example.nsilva.miapp1.model.response.request;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class DocumentoClienteRequest implements Serializable {
    @SerializedName("TipDoc")
    private String cTipoDoc;
    @SerializedName("NroDoc")
    private String cNroDocumento;


    public String getcNroDocumento() {
        return cNroDocumento;
    }

    public void setcNroDocumento(String cNroDocumento) {
        this.cNroDocumento = cNroDocumento;
    }

    public String getcTipoDoc() {
        return cTipoDoc;
    }

    public void setcTipoDoc(String cTipoDoc) {
        this.cTipoDoc = cTipoDoc;
    }
}
