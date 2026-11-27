package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class Respuesta implements Serializable {
    private InfBas InfBas; // registrado.
    private InfGen InfGen; // .
    private ConRap ConRap; // registrado a medias
    private AvalCod AvalCod;//
    private ComExt ComExt; //
    private List<DeuOpe> DeuOpe;//
    private List<HueCon> HueCons;//
    private List<DetHueCon> DetHueCons; //
    private Sabio Sabio;// registrado.
    private List<OtroProd> OtroProd;//  .

    public AvalCod getAvalCod() {
        return AvalCod;
    }

    public void setAvalCod(AvalCod avalCod) {
        AvalCod = avalCod;
    }

    public ComExt getComExt() {
        return ComExt;
    }

    public void setComExt(ComExt comExt) {
        ComExt = comExt;
    }

    public ConRap getConRap() {
        return ConRap;
    }

    public void setConRap(ConRap conRap) {
        ConRap = conRap;
    }

    public List<DetHueCon> getDetHueCons() {
        return DetHueCons;
    }

    public void setDetHueCons(List<DetHueCon> detHueCons) {
        DetHueCons = detHueCons;
    }

    public List<DeuOpe> getDeuOpe() {
        return DeuOpe;
    }

    public void setDeuOpe(List<DeuOpe> deuOpe) {
        DeuOpe = deuOpe;
    }

    public List<HueCon> getHueCons() {
        return HueCons;
    }

    public void setHueCons(List<HueCon> hueCons) {
        HueCons = hueCons;
    }

    public InfBas getInfBas() {
        return InfBas;
    }

    public void setInfBas(InfBas infBas) {
        InfBas = infBas;
    }

    public InfGen getInfGen() {
        return InfGen;
    }

    public void setInfGen(InfGen infGen) {
        InfGen = infGen;
    }

    public List<OtroProd> getOtroProd() {
        return OtroProd;
    }

    public void setOtroProd(List<OtroProd> otroProd) {
        OtroProd = otroProd;
    }

    public Sabio getSabio() {
        return Sabio;
    }

    public void setSabio(Sabio sabio) {
        Sabio = sabio;
    }
}