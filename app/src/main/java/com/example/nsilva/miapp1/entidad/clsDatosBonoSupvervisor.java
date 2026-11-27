package com.example.nsilva.miapp1.entidad;

import com.example.nsilva.miapp1.clsCreditosVencidosNuevos;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class clsDatosBonoSupvervisor  implements Serializable {

    @SerializedName("nSaldoHoy")
    public Double nSaldoHoy;

    @SerializedName("nSaldoVencidoHoy")
    public Double nSaldoVencidoHoy;

    @SerializedName("nMoraHoy")
    public Double nMoraHoy;

    @SerializedName("nSaldoFinMes")
    public Double nSaldoFinMes;

    @SerializedName("nSaldoVencidoFinMes")
    public Double nSaldoVencidoFinMes;

    @SerializedName("nMoraFinMes")
    public Double nMoraFinMes;

    @SerializedName("nBono")
    public Double nBono;

    @SerializedName("nDiferencia")
    public Double nDiferencia;

    @SerializedName("nMetaCarMarzo")
    public Double nMetaCarMarzo;

    @SerializedName("nBonoCarMarzo")
    public Double nBonoCarMarzo;

    @SerializedName("nRecupMarzo")
    public Double nRecupMarzo;


    @SerializedName("oCreditosVencidosNuevos")
    public ArrayList<clsCreditosVencidosNuevos> oCreditosVencidosNuevos;

}
