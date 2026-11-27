package com.example.nsilva.miapp1.entidad;

import java.util.Date;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

@Entity(tableName = "tabla_verificacioncliente")
public class eVerificacionCliente {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cCliente")
    public String cCliente;

    @ColumnInfo(name = "cRazonSocial")
    public String cRazonSocial;

    @ColumnInfo(name = "cDirecNeg")
    public String cDirecNeg;

    @ColumnInfo(name = "cReferenciaNeg")
    public String cReferenciaNeg;

    @ColumnInfo(name = "nLatNeg")
    public Double nLatNeg;

    @ColumnInfo(name = "nLongNeg")
    public Double nLongNeg;

    @ColumnInfo(name = "cCodActEcon")
    public String cCodActEcon;

    @ColumnInfo(name = "cUserSolic")
    public String cUserSolic;

    @ColumnInfo(name = "nPrestampo")
    public Double nPrestampo;

    @ColumnInfo(name = "nNumCuotas")
    public int nNumCuotas;

    @ColumnInfo(name = "nMontoCuota")
    public Double nMontoCuota;

    @ColumnInfo(name = "nResultado")
    public int nResultado;

    @ColumnInfo(name = "nEstado")
    public int nEstado;

    @ColumnInfo(name = "dFechaAsignacion")
    @TypeConverters(DateConverter.class)
    public Date dFechaAsignacion;

    @ColumnInfo(name = "nHoraReintento")
    public long nHoraReintento=0;

    @ColumnInfo(name = "cComentarioSustento")
    public String cComentarioSustento;

    @ColumnInfo(name = "nVerifDom")
    public int nVerifDom;

    @ColumnInfo(name = "nVerifNeg")
    public int nVerifNeg;

    @ColumnInfo(name = "nVeriGPSNeg")
    public int nVeriGPSNeg=0;

    @ColumnInfo(name = "nVeriGPSDom")
    public int nVeriGPSDom=0;

    @ColumnInfo(name = "nCodEval")
    public int nCodEval;

    @ColumnInfo(name = "cDirecDom")
    public String cDirecDom;

    @ColumnInfo(name = "cReferenciaDom")
    public String cReferenciaDom;

    @ColumnInfo(name = "nLatDom")
    public Double nLatDom;

    @ColumnInfo(name = "nLongDom")
    public Double nLongDom;

    @ColumnInfo(name = "cMovil")
    public String cMovil="";
    // mdipas 2024 informacion cualitativa
    @ColumnInfo(name = "nCumpleConAntNeg")
    public int nCumpleConAntNeg=0;
    @ColumnInfo(name = "nPropietario")
    public int nPropietario=0;
    @ColumnInfo(name = "nPoseeEmpleados")
    public int nPoseeEmpleados=0;
    @ColumnInfo(name = "nNroEmpleados")
    public int nNroEmpleados=0;
    @ColumnInfo(name = "nRotuloVisible")
    public int nRotuloVisible=0;
    @ColumnInfo(name = "nCuentaNegoInfra")
    public int nCuentaNegoInfra=0;
    @ColumnInfo(name = "nCuentaPermiOpe")
    public int nCuentaPermiOpe=0;
    @ColumnInfo(name = "nObservaAfluCli")
    public int nObservaAfluCli=0;
    @ColumnInfo(name = "nUbicaFacilAcceso")
    public int nUbicaFacilAcceso=0;
    @ColumnInfo(name = "nBuenaRefeZona")
    public int nBuenaRefeZona=0;
    @ColumnInfo(name = "nTieneBuenaActit")
    public int nTieneBuenaActit=0;
    @ColumnInfo(name = "nTieneHoraAtencion")
    public int nTieneHoraAtencion=0;
    @ColumnInfo(name = "cHoraInicio")
    public String cHoraInicio="";
    @ColumnInfo(name = "cHoraFinal")
    public String cHoraFinal="";
    @ColumnInfo(name = "nAquilaCasa")
    public int nAquilaCasa=0;
    @ColumnInfo(name = "nTiempoAquila")
    public int nTiempoAquila=0;
    @ColumnInfo(name = "nDependientes")
    public int nDependientes=0;
    @ColumnInfo(name = "nNroDependientes")
    public int nNroDependientes=0;
    @ColumnInfo(name = "nVerifCualitativa")
    public int nVerifCualitativa=0;
    @ColumnInfo(name = "nVerifReferencia")
    public int nVerifReferencia=0;
    @ColumnInfo(name = "nNivelDelincuencia")
    public int nNivelDelincuencia=0;
    @ColumnInfo(name ="cComentarioCPD")
    public String cComentarioCPD="";
    @ColumnInfo(name ="cNombreGrupo")
    public String cNombreGrupo="";
}
