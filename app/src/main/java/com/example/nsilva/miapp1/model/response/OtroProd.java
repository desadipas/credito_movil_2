package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class OtroProd implements Serializable {
    private String CodPrd;
    private String NomPrd;
    private String Valor;
    private String Desc1;
    private String Desc2;

    public String getCodPrd() {
        return CodPrd;
    }

    public void setCodPrd(String codPrd) {
        CodPrd = codPrd;
    }

    public String getDesc1() {
        return Desc1;
    }

    public void setDesc1(String desc1) {
        Desc1 = desc1;
    }

    public String getDesc2() {
        return Desc2;
    }

    public void setDesc2(String desc2) {
        Desc2 = desc2;
    }

    public String getNomPrd() {
        return NomPrd;
    }

    public void setNomPrd(String nomPrd) {
        NomPrd = nomPrd;
    }

    public String getValor() {
        return Valor;
    }

    public void setValor(String valor) {
        Valor = valor;
    }
}