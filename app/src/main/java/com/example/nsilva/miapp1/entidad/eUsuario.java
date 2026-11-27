package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_usuarios")
public class eUsuario {
    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cCodUsu")
    public String cCodUsu;
    @ColumnInfo(name = "nCodAge")
    public int nCodAge;
    @ColumnInfo(name = "sContrasenia")
    public String sContrasenia;
    @ColumnInfo(name = "cIMEI")
    public String cIMEI;
    @ColumnInfo(name = "cNombres")
    public String cNombres;
    @ColumnInfo(name = "nMontoLimiteCob")
    public Double nMontoLimiteCob;
    @ColumnInfo(name = "nHoraIni")
    public int nHoraIni;
    @ColumnInfo(name = "nHoraFin")
    public int nHoraFin;
    @ColumnInfo(name = "nCierre")
    public int nCierre;
    @ColumnInfo(name = "nVersion")
    public Double nVersion;

    @ColumnInfo(name = "dFechaCarga")
    @TypeConverters(DateConverter.class)
    public Date dFechaCarga;

    @NonNull
    public String getcCodUsu() {
        return cCodUsu;
    }

    public void setcCodUsu(@NonNull String cCodUsu) {
        this.cCodUsu = cCodUsu;
    }

    public int getnCodAge() {
        return nCodAge;
    }

    public void setnCodAge(int nCodAge) {
        this.nCodAge = nCodAge;
    }

    public String getsContrasenia() {
        return sContrasenia;
    }

    public void setsContrasenia(String sContrasenia) {
        this.sContrasenia = sContrasenia;
    }

    public String getcIMEI() {
        return cIMEI;
    }

    public void setcIMEI(String cIMEI) {
        this.cIMEI = cIMEI;
    }

    public String getcNombres() {
        return cNombres;
    }

    public void setcNombres(String cNombres) {
        this.cNombres = cNombres;
    }

    public Double getnMontoLimiteCob() {
        return nMontoLimiteCob;
    }

    public void setnMontoLimiteCob(Double nMontoLimiteCob) {
        this.nMontoLimiteCob = nMontoLimiteCob;
    }

    public int getnHoraIni() {
        return nHoraIni;
    }

    public void setnHoraIni(int nHoraIni) {
        this.nHoraIni = nHoraIni;
    }

    public int getnHoraFin() {
        return nHoraFin;
    }

    public void setnHoraFin(int nHoraFin) {
        this.nHoraFin = nHoraFin;
    }

    public int getnCierre() {
        return nCierre;
    }

    public void setnCierre(int nCierre) {
        this.nCierre = nCierre;
    }

    public Double getnVersion() {
        return nVersion;
    }

    public void setnVersion(Double nVersion) {
        this.nVersion = nVersion;
    }

    public Date getdFechaCarga() {
        return dFechaCarga;
    }

    public void setdFechaCarga(Date dFechaCarga) {
        this.dFechaCarga = dFechaCarga;
    }
}
