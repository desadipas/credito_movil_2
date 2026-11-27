package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_kardexpagos")
public class eKardexpago {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "dFecha")
    @TypeConverters(DateConverter.class)
    public Date dFecha;

    @ColumnInfo(name = "nCodAge")
    public int nCodAge;

    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "cCliente")
    public String cCliente;

    @ColumnInfo(name = "nMonto")
    public Double nMonto;

    @ColumnInfo(name = "nCapital")
    public Double nCapital;

    @ColumnInfo(name = "nInteres")
    public Double nInteres;

    @ColumnInfo(name = "nIgv")
    public Double nIgv;

    @ColumnInfo(name = "cUser")
    public String cUser;

    @ColumnInfo(name = "nLatitud")
    public Double nLatitud;

    @ColumnInfo(name = "nLongitud")
    public Double nLongitud;

    @ColumnInfo(name = "nCodMotivoNoPago")
    public int nCodMotivoNoPago;

    @ColumnInfo(name = "nTipoOper")
    public int nTipoOper;

    @ColumnInfo(name = "nEnviado")
    public int nEnviado;

    @ColumnInfo(name = "nEnviCorrecto")
    public int nEnviCorrecto=0;

    @ColumnInfo(name = "cResultado")
    public String cResultado;

    public long getnID() {
        return nID;
    }

    public void setnID(long nID) {
        this.nID = nID;
    }

    public Date getdFecha() {
        return dFecha;
    }

    public void setdFecha(Date dFecha) {
        this.dFecha = dFecha;
    }

    public int getnCodAge() {
        return nCodAge;
    }

    public void setnCodAge(int nCodAge) {
        this.nCodAge = nCodAge;
    }

    public int getnCodCred() {
        return nCodCred;
    }

    public void setnCodCred(int nCodCred) {
        this.nCodCred = nCodCred;
    }

    public String getcCliente() {
        return cCliente;
    }

    public void setcCliente(String cCliente) {
        this.cCliente = cCliente;
    }

    public Double getnMonto() {
        return nMonto;
    }

    public void setnMonto(Double nMonto) {
        this.nMonto = nMonto;
    }

    public Double getnCapital() {
        return nCapital;
    }

    public void setnCapital(Double nCapital) {
        this.nCapital = nCapital;
    }

    public Double getnInteres() {
        return nInteres;
    }

    public void setnInteres(Double nInteres) {
        this.nInteres = nInteres;
    }

    public Double getnIgv() {
        return nIgv;
    }

    public void setnIgv(Double nIgv) {
        this.nIgv = nIgv;
    }

    public String getcUser() {
        return cUser;
    }

    public void setcUser(String cUser) {
        this.cUser = cUser;
    }

    public Double getnLatitud() {
        return nLatitud;
    }

    public void setnLatitud(Double nLatitud) {
        this.nLatitud = nLatitud;
    }

    public Double getnLongitud() {
        return nLongitud;
    }

    public void setnLongitud(Double nLongitud) {
        this.nLongitud = nLongitud;
    }

    public int getnCodMotivoNoPago() {
        return nCodMotivoNoPago;
    }

    public void setnCodMotivoNoPago(int nCodMotivoNoPago) {
        this.nCodMotivoNoPago = nCodMotivoNoPago;
    }

    public int getnTipoOper() {
        return nTipoOper;
    }

    public void setnTipoOper(int nTipoOper) {
        this.nTipoOper = nTipoOper;
    }

    public int getnEnviado() {
        return nEnviado;
    }

    public void setnEnviado(int nEnviado) {
        this.nEnviado = nEnviado;
    }
}
