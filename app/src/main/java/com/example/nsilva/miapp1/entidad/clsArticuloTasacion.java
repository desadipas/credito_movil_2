package com.example.nsilva.miapp1.entidad;

import com.example.nsilva.miapp1.dFotosNegocio;

import java.io.Serializable;
import java.util.ArrayList;

import androidx.room.ColumnInfo;

public class clsArticuloTasacion implements Serializable {
    @ColumnInfo(name = "nID")
    public long nID;
    @ColumnInfo(name = "nCodFamilia")
    public int nCodFamilia;
    @ColumnInfo(name = "nCodMarca")
    public int nCodMarca;
    @ColumnInfo(name = "nCodModelo")
    public int nCodModelo;
    @ColumnInfo(name = "nMontoSolicitado")
    public double nMontoSolicitado;
    @ColumnInfo(name = "nAnioCompra")
    public int nAnioCompra;
    @ColumnInfo(name = "nEstadoArt")
    public int nEstadoArt;
    @ColumnInfo(name = "nUsa")
    public int nUsa = 0;
    @ColumnInfo(name = "nCuentaAccesorio")
    public int nCuentaAccesorio = 0;
    @ColumnInfo(name = "oListFotos")
    public ArrayList<dFotosNegocio> oListFotos;//ArrayList<dFotos> oListFotos;
    @ColumnInfo(name = "cArticuloNombre")
    public String cArticuloNombre;
    @ColumnInfo(name = "cMarca")
    public String cMarca = "";
    @ColumnInfo(name = "cModelo")
    public String cModelo = "";
}
