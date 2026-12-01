package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.nsilva.miapp1.clsGrupoComunalSocio;

import java.util.Date;

/** Socios de un grupo comunal (ListaSocios), enlazados a tabla_grupocomunal por nIdGrupo. */
@Entity(tableName = "tabla_grupocomunalsocio",
        indices = {@Index(value = {"nIdGrupo"})})
public class eGrupoComunalSocio {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "nIdGrupo")
    public int nIdGrupo;

    @ColumnInfo(name = "nOrden")
    public int nOrden;

    @ColumnInfo(name = "cDNI")
    public String cDNI;

    @ColumnInfo(name = "cApellidos")
    public String cApellidos;

    @ColumnInfo(name = "cNombres")
    public String cNombres;

    @ColumnInfo(name = "nMontoAhorroProgramado")
    public Double nMontoAhorroProgramado;

    @ColumnInfo(name = "cCodCargo")
    public String cCodCargo;

    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "nCodAge")
    public int nCodAge;

    @ColumnInfo(name = "nMontoPrestamo")
    public Double nMontoPrestamo;

    @ColumnInfo(name = "sCuotas")
    public String sCuotas;

    @ColumnInfo(name = "nNumCuotas")
    public int nNumCuotas;

    @ColumnInfo(name = "nNroCuotaMin")
    public int nNroCuotaMin;

    @ColumnInfo(name = "nMontoCuota")
    public Double nMontoCuota;

    @ColumnInfo(name = "dFecVenc")
    @TypeConverters(DateConverter.class)
    public Date dFecVenc;

    @ColumnInfo(name = "nDiasAtraso")
    public int nDiasAtraso;

    @ColumnInfo(name = "cEstado")
    public String cEstado;

    @ColumnInfo(name = "nSaldoK")
    public Double nSaldoK;

    @ColumnInfo(name = "cNomCargo")
    public String cNomCargo;

    @ColumnInfo(name = "nCodEstado")
    public int nCodEstado;

    public static eGrupoComunalSocio fromCls(clsGrupoComunalSocio s, int nIdGrupo, int nOrden) {
        eGrupoComunalSocio e = new eGrupoComunalSocio();
        e.nIdGrupo = nIdGrupo;
        e.nOrden = nOrden;
        e.cDNI = s.cDNI;
        e.cApellidos = s.cApellidos;
        e.cNombres = s.cNombres;
        e.nMontoAhorroProgramado = s.nMontoAhorroProgramado;
        e.cCodCargo = s.cCodCargo;
        e.nCodCred = s.nCodCred;
        e.nCodAge = s.nCodAge;
        e.nMontoPrestamo = s.nMontoPrestamo;
        e.sCuotas = s.sCuotas;
        e.nNumCuotas = s.nNumCuotas;
        e.nNroCuotaMin = s.nNroCuotaMin;
        e.nMontoCuota = s.nMontoCuota;
        e.dFecVenc = s.dFecVenc;
        e.nDiasAtraso = s.nDiasAtraso;
        e.cEstado = s.cEstado;
        e.nSaldoK = s.nSaldoK;
        e.cNomCargo = s.cNomCargo;
        e.nCodEstado = s.nCodEstado;
        return e;
    }

    public clsGrupoComunalSocio toCls() {
        clsGrupoComunalSocio s = new clsGrupoComunalSocio();
        s.nIdGrupo = nIdGrupo;
        s.cDNI = cDNI;
        s.cApellidos = cApellidos;
        s.cNombres = cNombres;
        s.nMontoAhorroProgramado = nMontoAhorroProgramado;
        s.cCodCargo = cCodCargo;
        s.nCodCred = nCodCred;
        s.nCodAge = nCodAge;
        s.nMontoPrestamo = nMontoPrestamo;
        s.sCuotas = sCuotas;
        s.nNumCuotas = nNumCuotas;
        s.nNroCuotaMin = nNroCuotaMin;
        s.nMontoCuota = nMontoCuota;
        s.dFecVenc = dFecVenc;
        s.nDiasAtraso = nDiasAtraso;
        s.cEstado = cEstado;
        s.nSaldoK = nSaldoK;
        s.cNomCargo = cNomCargo;
        s.nCodEstado = nCodEstado;
        return s;
    }
}
