package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "tabla_Calendario",primaryKeys = {"nCodCred", "nNroCuota"})
public class eCalendarioPago {

    @ColumnInfo(name = "nCodAge")
    public int nCodAge;

    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "nNroCuota")
    public int nNroCuota;

    @ColumnInfo(name = "dFechaVenc")
    @TypeConverters(DateConverter.class)
    public Date dFechaVenc;

    @ColumnInfo(name = "dFechaPago")
    @TypeConverters(DateConverter.class)
    public Date dFechaPago;

    @ColumnInfo(name = "nEstado")
    public int nEstado;

    @ColumnInfo(name = "nCapital")
    public Double nCapital;
    @ColumnInfo(name = "nCapPag")
    public Double nCapPag;
    @ColumnInfo(name = "nInteres")
    public Double nInteres;
    @ColumnInfo(name = "nIntPag")
    public Double nIntPag;
    @ColumnInfo(name = "nIgv")
    public Double nIgv;
    @ColumnInfo(name = "nIgvPag")
    public Double nIgvPag;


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

    public int getnNroCuota() {
        return nNroCuota;
    }

    public void setnNroCuota(int nNroCuota) {
        this.nNroCuota = nNroCuota;
    }

    public Date getdFechaVenc() {
        return dFechaVenc;
    }

    public void setdFechaVenc(Date dFechaVenc) {
        this.dFechaVenc = dFechaVenc;
    }

    public Date getdFechaPago() {
        return dFechaPago;
    }

    public void setdFechaPago(Date dFechaPago) {
        this.dFechaPago = dFechaPago;
    }

    public int getnEstado() {
        return nEstado;
    }

    public void setnEstado(int nEstado) {
        this.nEstado = nEstado;
    }

    public Double getnCapital() {
        return nCapital;
    }

    public void setnCapital(Double nCapital) {
        this.nCapital = nCapital;
    }

    public Double getnCapPag() {
        return nCapPag;
    }

    public void setnCapPag(Double nCapPag) {
        this.nCapPag = nCapPag;
    }

    public Double getnInteres() {
        return nInteres;
    }

    public void setnInteres(Double nInteres) {
        this.nInteres = nInteres;
    }

    public Double getnIntPag() {
        return nIntPag;
    }

    public void setnIntPag(Double nIntPag) {
        this.nIntPag = nIntPag;
    }

    public Double getnIgv() {
        return nIgv;
    }

    public void setnIgv(Double nIgv) {
        this.nIgv = nIgv;
    }

    public Double getnIgvPag() {
        return nIgvPag;
    }

    public void setnIgvPag(Double nIgvPag) {
        this.nIgvPag = nIgvPag;
    }

}
