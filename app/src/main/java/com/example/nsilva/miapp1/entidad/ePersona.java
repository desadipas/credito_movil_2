package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_persona")
public class ePersona {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg;


    @ColumnInfo(name = "dFechaNac")
    @TypeConverters(DateConverter.class)
    public Date dFechaNac;

    @ColumnInfo(name = "cApellidos")
    public String cApellidos;

    @ColumnInfo(name = "cApeMaterno")
    public String cApeMaterno="";

    @ColumnInfo(name = "cApeCasado")
    public String cApeCasado="";

    @ColumnInfo(name = "cNombres")
    public String cNombres;

    @ColumnInfo(name = "nCodEstadoCiv")
    public int nCodEstadoCiv;

    @ColumnInfo(name = "cDocConyuge")
    public String cDocConyuge;

    @ColumnInfo(name = "cCodGenero")
    public String cCodGenero;

    @ColumnInfo(name = "cNivelEducac")
    public String cNivelEducac;

    @ColumnInfo(name = "cTipoVivienda")
    public String cTipoVivienda;

    @ColumnInfo(name = "cTiempoResidencia")
    public String cTiempoResidencia;

    @ColumnInfo(name = "cExperienActiv")
    public String cExperienActiv;

    @ColumnInfo(name = "cMovil1")
    public String cMovil1;

    @ColumnInfo(name = "cMovil2")
    public String cMovil2;


    @ColumnInfo(name = "cTelefFijo")
    public String cTelefFijo;

    @ColumnInfo(name = "cDirecDom")
    public String cDirecDom;

    @ColumnInfo(name = "cDistritoDom")
    public String cDistritoDom;

    @ColumnInfo(name = "cZonaDom")
    public String cZonaDom;

    @ColumnInfo(name = "cRefDirDom")
    public String cRefDirDom;

    @ColumnInfo(name = "nNumDep")
    public int nNumDep;

    @ColumnInfo(name = "cNomBanco")
    public String cNomBanco;

    @ColumnInfo(name = "nCodBanco")
    public int nCodBanco;
    @ColumnInfo(name = "cNroCtaAho")
    public String cNroCtaAho;
    @ColumnInfo(name = "cNroCtaCCI")
    public String cNroCtaCCI;

    @ColumnInfo(name = "nSaldoCap")
    public Double nSaldoCap;

    @ColumnInfo(name = "nCodCred")
    public long nCodCred;

    @ColumnInfo(name = "nPorEnviar")
    public int nPorEnviar=0;

    @ColumnInfo(name = "cUser")
    public String cUser="";

    @ColumnInfo(name = "sTipoTarifario")
    public String sTipoTarifario="";

    @ColumnInfo(name = "sProd")
    public String sProd="";

    @ColumnInfo(name = "nActualizado")
    public int nActualizado=0;

    @ColumnInfo(name = "nMontoMaximo")
    public Double nMontoMaximo=0.0;

    @ColumnInfo(name = "nPlazoMaximo")
    public int nPlazoMaximo=0;

    @ColumnInfo(name = "cCategoria")
    public String cCategoria="N0";

    @ColumnInfo(name = "nTipoDoc")
    public int nTipoDoc=3;

    @ColumnInfo(name = "nTipoDocConyuge")
    public int nTipoDocConyuge=3;

    @ColumnInfo(name = "cApePaterno")
    public String cApePaterno="";
}
