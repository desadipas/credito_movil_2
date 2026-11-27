package com.example.nsilva.miapp1.model.response;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ResponseExperian<Data> implements Serializable {
    @SerializedName("success")
    private boolean bEsCorrecto;
    @SerializedName("errors")
    private Errors cMensajeError;/*
    @SerializedName("oData")
    private Data oData;*/

    public boolean isbEsCorrecto() {
        return bEsCorrecto;
    }

    public void setbEsCorrecto(boolean bEsCorrecto) {
        this.bEsCorrecto = bEsCorrecto;
    }

    public Errors getcMensajeError() {
        return cMensajeError;
    }

    public void setcMensajeError(Errors cMensajeError) {
        this.cMensajeError = cMensajeError;
    }/*

    public Data getoData() {
        return oData;
    }

    public void setoData(Data oData) {
        this.oData = oData;
    }*/
}
