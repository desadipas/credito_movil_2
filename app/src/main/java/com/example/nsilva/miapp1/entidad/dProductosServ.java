package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

public class dProductosServ implements Serializable {

    public long nID;

    public String cDoc;

    public String cDescripcion;

    public Double  nMontoDiaBueno=0.0;

    public int  nNumDiasBuenos=0;

    public Double  nMontoDiaNormal=0.0;

    public int  nNumDiasNormal=0;

    public Double  nComprasSemanal=0.0;

}
