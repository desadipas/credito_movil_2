package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_ampliaciones")
public class eAmpliaciones {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;
    @ColumnInfo(name = "cDNI")
    public String cDNI;
    @ColumnInfo(name = "cCliente")
    public String cCliente;
    @ColumnInfo(name = "nLatNeg")
    public Double nLatNeg;
    @ColumnInfo(name = "nLongNeg")
    public Double nLongNeg;
    @ColumnInfo(name = "nDistancia")
    public Double nDistancia=0.0;

    @ColumnInfo(name = "cDirecNeg")
    public String cDirecNeg;

    @ColumnInfo(name = "cRazonSocial")
    public String cRazonSocial;

    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;

    @ColumnInfo(name = "nSaldoK")
    public Double nSaldoK;

    @ColumnInfo(name = "nCuotas")
    public int nCuotas;

    @ColumnInfo(name = "nCuotaPendiente")
    public int nCuotaPendiente;

    @ColumnInfo(name = "nTasacomp")
    public  Double nTasacomp ;


    @ColumnInfo(name = "nExcedente")
    public Double nExcedente;

    public long getnID() {
        return nID;
    }

    public void setnID(long nID) {
        this.nID = nID;
    }

    public String getcDNI() {
        return cDNI;
    }

    public void setcDNI(String cDNI) {
        this.cDNI = cDNI;
    }

    public String getcCliente() {
        return cCliente;
    }

    public void setcCliente(String cCliente) {
        this.cCliente = cCliente;
    }

    public Double getnLatNeg() {
        return nLatNeg;
    }

    public void setnLatNeg(Double nLatNeg) {
        this.nLatNeg = nLatNeg;
    }

    public Double getnLongNeg() {
        return nLongNeg;
    }

    public void setnLongNeg(Double nLongNeg) {
        this.nLongNeg = nLongNeg;
    }

    public Double getnDistancia() {
        return nDistancia;
    }

    public void setnDistancia(Double nDistancia) {
        this.nDistancia = nDistancia;
    }

    public String getcDirecNeg() {
        return cDirecNeg;
    }

    public void setcDirecNeg(String cDirecNeg) {
        this.cDirecNeg = cDirecNeg;
    }

    public String getcRazonSocial() {
        return cRazonSocial;
    }

    public void setcRazonSocial(String cRazonSocial) {
        this.cRazonSocial = cRazonSocial;
    }

    public Double getnPrestamo() {
        return nPrestamo;
    }

    public void setnPrestamo(Double nPrestamo) {
        this.nPrestamo = nPrestamo;
    }

    public Double getnSaldoK() {
        return nSaldoK;
    }

    public void setnSaldoK(Double nSaldoK) {
        this.nSaldoK = nSaldoK;
    }

    public Double getnExcedente() {
        return nExcedente;
    }

    public void setnExcedente(Double nExcedente) {
        this.nExcedente = nExcedente;
    }
}
