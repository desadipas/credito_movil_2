package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

import androidx.room.ColumnInfo;

public class clsTasaPreferencial implements Serializable {
    @ColumnInfo(name = "nNumSolicitud")
    public int nNumSolicitud;
    @ColumnInfo(name = "cDni")
    public String cDni;
    @ColumnInfo(name = "cMonto")
    public String cMonto;
    @ColumnInfo(name = "cTasa")
    public String cTasa;
    @ColumnInfo(name = "cCuotas")
    public String cCuotas;
    @ColumnInfo(name = "cMontoCuota")
    public String cMontoCuota;
    @ColumnInfo(name = "cProducto")
    public String cProducto;
    @ColumnInfo(name = "cNuevaTasa")
    public String cNuevaTasa;
    @ColumnInfo(name = "cFechaSol")
    public String cFechaSol;
    @ColumnInfo(name = "nEstado")
    public int nEstado;
    @ColumnInfo(name = "nCodCred")
    public int nCodCred;
    @ColumnInfo(name = "cCliente")
    public String cCliente;
}
