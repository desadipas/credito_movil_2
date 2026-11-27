package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class ResumenConRap implements Serializable {
    private String Calificativo;
    private  String DeudaImpaga;
    private String DeudaLaboral;
    private String DeudaProtestos;
    private String DeudaSBSMicrof;
    private String DeudaTotal;
    private String DeudaTributaria;
    private String FechaProceso;
    private String NEntFinNR;
    private String Nota;
    private String NroEntFin;
    private String SemaActual;
    private String SemaPeorMejor;
    private String SemaPrevio;
    private String Semaforos;

    public String getCalificativo() {
        return Calificativo;
    }

    public void setCalificativo(String calificativo) {
        Calificativo = calificativo;
    }

    public String getDeudaImpaga() {
        return DeudaImpaga;
    }

    public void setDeudaImpaga(String deudaImpaga) {
        DeudaImpaga = deudaImpaga;
    }

    public String getDeudaLaboral() {
        return DeudaLaboral;
    }

    public void setDeudaLaboral(String deudaLaboral) {
        DeudaLaboral = deudaLaboral;
    }

    public String getDeudaProtestos() {
        return DeudaProtestos;
    }

    public void setDeudaProtestos(String deudaProtestos) {
        DeudaProtestos = deudaProtestos;
    }

    public String getDeudaSBSMicrof() {
        return DeudaSBSMicrof;
    }

    public void setDeudaSBSMicrof(String deudaSBSMicrof) {
        DeudaSBSMicrof = deudaSBSMicrof;
    }

    public String getDeudaTotal() {
        return DeudaTotal;
    }

    public void setDeudaTotal(String deudaTotal) {
        DeudaTotal = deudaTotal;
    }

    public String getDeudaTributaria() {
        return DeudaTributaria;
    }

    public void setDeudaTributaria(String deudaTributaria) {
        DeudaTributaria = deudaTributaria;
    }

    public String getFechaProceso() {
        return FechaProceso;
    }

    public void setFechaProceso(String fechaProceso) {
        FechaProceso = fechaProceso;
    }

    public String getNEntFinNR() {
        return NEntFinNR;
    }

    public void setNEntFinNR(String NEntFinNR) {
        this.NEntFinNR = NEntFinNR;
    }

    public String getNota() {
        return Nota;
    }

    public void setNota(String nota) {
        Nota = nota;
    }

    public String getNroEntFin() {
        return NroEntFin;
    }

    public void setNroEntFin(String nroEntFin) {
        NroEntFin = nroEntFin;
    }

    public String getSemaActual() {
        return SemaActual;
    }

    public void setSemaActual(String semaActual) {
        SemaActual = semaActual;
    }

    public String getSemaPeorMejor() {
        return SemaPeorMejor;
    }

    public void setSemaPeorMejor(String semaPeorMejor) {
        SemaPeorMejor = semaPeorMejor;
    }

    public String getSemaPrevio() {
        return SemaPrevio;
    }

    public void setSemaPrevio(String semaPrevio) {
        SemaPrevio = semaPrevio;
    }

    public String getSemaforos() {
        return Semaforos;
    }

    public void setSemaforos(String semaforos) {
        Semaforos = semaforos;
    }
}