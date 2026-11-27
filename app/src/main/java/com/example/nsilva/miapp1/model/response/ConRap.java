package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class ConRap implements Serializable {
    private List<DeuSBSMicro> DeuSBSMicro; // registrado.
    private List<IndCre> IndCre; // registrado.
    private ResumenConRap Resumen_ConRap; // registrado.
    private List<UtiLinCre> UtiLinCre;// registrado.
    private List<DetVen> DetVen;
    private List<ResDocPro> ResDocPro;
    private List<OtrDeuInf> OtrDeuInf;

    public List<DeuSBSMicro> getDeuSBSMicro() {
        return DeuSBSMicro;
    }

    public void setDeuSBSMicro(List<DeuSBSMicro> deuSBSMicro) {
        DeuSBSMicro = deuSBSMicro;
    }

    public List<IndCre> getIndCre() {
        return IndCre;
    }

    public void setIndCre(List<IndCre> indCre) {
        IndCre = indCre;
    }

    public ResumenConRap getResumen_ConRap() {
        return Resumen_ConRap;
    }

    public void setResumen_ConRap(ResumenConRap resumen_ConRap) {
        Resumen_ConRap = resumen_ConRap;
    }

    public List<UtiLinCre> getUtiLinCre() {
        return UtiLinCre;
    }

    public void setUtiLinCre(List<UtiLinCre> utiLinCre) {
        UtiLinCre = utiLinCre;
    }

    public List<ResDocPro> getResDocPro() {
        return ResDocPro;
    }

    public void setResDocPro(List<ResDocPro> resDocPro) {
        ResDocPro = resDocPro;
    }

    public List<OtrDeuInf> getOtrDeuInf() {
        return OtrDeuInf;
    }

    public void setOtrDeuInf(List<OtrDeuInf> otrDeuInf) {
        OtrDeuInf = otrDeuInf;
    }

    public List<com.example.nsilva.miapp1.model.response.DetVen> getDetVen() {
        return DetVen;
    }

    public void setDetVen(List<com.example.nsilva.miapp1.model.response.DetVen> detVen) {
        DetVen = detVen;
    }
}