package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class CuadreCajaUsuario  implements Serializable {

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("cCodUsu")
    public String cCodUsu;

    @SerializedName("nSaldoInicial")
    public double nSaldoInicial;

    @SerializedName("nIngresos")
    public double nIngresos;

    @SerializedName("nEgresos")
    public double nEgresos;

    @SerializedName("nSaldoFinal")
    public double nSaldoFinal;

    @SerializedName("nDineroEnCaja")
    public double nDineroEnCaja;

    @SerializedName("nDiferencia")
    public double nDiferencia;

    @SerializedName("sMensaje")
    public String sMensaje;

    @SerializedName("ListaIngresosEgresos")
    public ArrayList<clsIngresoEgreso> ListaIngresosEgresos;

    @SerializedName("ListaDepositos")
    public ArrayList<Transac> ListaDepositos;


}
