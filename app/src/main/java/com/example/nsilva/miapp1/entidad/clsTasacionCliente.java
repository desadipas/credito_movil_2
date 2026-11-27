package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;
import java.util.ArrayList;

import androidx.room.ColumnInfo;

public class clsTasacionCliente implements Serializable {
    @ColumnInfo(name = "nID")
    public long nID;
    @ColumnInfo(name = "nCodTasacion")
    public int nCodTasacion;
    @ColumnInfo(name = "cDoc")
    public String cDoc;
    @ColumnInfo(name = "cNombresApellidos")
    public String cNombresApellidos;
    @ColumnInfo(name = "cMovil")
    public String cMovil;
    @ColumnInfo(name = "cDireccion")
    public String cDireccion;
    @ColumnInfo(name = "cCorreo")
    public String cCorreo;
    @ColumnInfo(name = "cMotivoEmpeno")
    public String cMotivoEmpeno;
    @ColumnInfo(name = "nMontoFinal")
    public double nMontoFinal;
    @ColumnInfo(name = "oArticulos")
    public ArrayList<clsArticuloTasacion> oArticulos;
    @ColumnInfo(name = "cComentarioTasacion")
    public String cComentarioTasacion;
}
