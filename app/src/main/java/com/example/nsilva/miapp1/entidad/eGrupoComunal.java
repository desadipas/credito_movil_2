package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.nsilva.miapp1.clsGrupoComunal;

import java.util.ArrayList;
import java.util.Date;

/** Cabecera de grupos comunales descargados en la sincronización (solicitud 6). */
@Entity(tableName = "tabla_grupocomunal")
public class eGrupoComunal {

    @PrimaryKey
    @ColumnInfo(name = "nIdGrupo")
    public int nIdGrupo;

    @ColumnInfo(name = "cNombre")
    public String cNombre;

    @ColumnInfo(name = "sNomAge")
    public String sNomAge;

    @ColumnInfo(name = "sCodUsuCob")
    public String sCodUsuCob;

    @ColumnInfo(name = "cLugarProxReunion")
    public String cLugarProxReunion;

    @ColumnInfo(name = "dFechaReunion")
    @TypeConverters(DateConverter.class)
    public Date dFechaReunion;

    @ColumnInfo(name = "nNumSocios")
    public int nNumSocios;

    @ColumnInfo(name = "cNomEstado")
    public String cNomEstado;

    @ColumnInfo(name = "nCodEstado")
    public int nCodEstado;

    @ColumnInfo(name = "nNumCiclo")
    public int nNumCiclo;

    @ColumnInfo(name = "cDNISocio")
    public String cDNISocio;

    @ColumnInfo(name = "nDiasAtraso")
    public int nDiasAtraso;

    @ColumnInfo(name = "dFecVenc")
    @TypeConverters(DateConverter.class)
    public Date dFecVenc;

    @ColumnInfo(name = "nNumCuotas")
    public int nNumCuotas;

    @ColumnInfo(name = "nFormaPago")
    public int nFormaPago;

    @ColumnInfo(name = "cUser")
    public String cUser;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg;

    public static eGrupoComunal fromCls(clsGrupoComunal c, String user, Date fechaReg) {
        eGrupoComunal e = new eGrupoComunal();
        e.nIdGrupo = c.nIdGrupo;
        e.cNombre = c.cNombre;
        e.sNomAge = c.sNomAge;
        e.sCodUsuCob = c.sCodUsuCob;
        e.cLugarProxReunion = c.cLugarProxReunion;
        e.dFechaReunion = c.dFechaReunion;
        e.nNumSocios = c.nNumSocios;
        e.cNomEstado = c.cNomEstado;
        e.nCodEstado = c.nCodEstado;
        e.nNumCiclo = c.nNumCiclo;
        e.cDNISocio = c.cDNISocio;
        e.nDiasAtraso = c.nDiasAtraso;
        e.dFecVenc = c.dFecVenc;
        e.nNumCuotas = c.nNumCuotas;
        e.nFormaPago = c.nFormaPago;
        e.cUser = user;
        e.dFechareg = fechaReg;
        return e;
    }

    /** Convierte a clsGrupoComunal; las listas de socios y cargos se cargan aparte. */
    public clsGrupoComunal toCls() {
        clsGrupoComunal c = new clsGrupoComunal();
        c.nIdGrupo = nIdGrupo;
        c.cNombre = cNombre;
        c.sNomAge = sNomAge;
        c.sCodUsuCob = sCodUsuCob;
        c.cLugarProxReunion = cLugarProxReunion;
        c.dFechaReunion = dFechaReunion;
        c.nNumSocios = nNumSocios;
        c.cNomEstado = cNomEstado;
        c.nCodEstado = nCodEstado;
        c.nNumCiclo = nNumCiclo;
        c.cDNISocio = cDNISocio;
        c.nDiasAtraso = nDiasAtraso;
        c.dFecVenc = dFecVenc;
        c.nNumCuotas = nNumCuotas;
        c.nFormaPago = nFormaPago;
        c.ListaSocios = new ArrayList<>();
        c.ListaCargosSocios = new ArrayList<>();
        return c;
    }
}
