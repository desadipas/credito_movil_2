package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;
import java.util.Date;

public class clsPagogrupalcabecera implements Serializable {

    public int nID;
    public String cNombre;
    public Date dFechaVenc;
    public int nNumSocios;
    public Double nPrestamo;
    public Double nSaldok;
    public int nNumcuotas;
    public Date dFecVig;
    public int nCuotasPagadas;
    public Double nMontoCuota;
    public int nDiasAtraso;

}
