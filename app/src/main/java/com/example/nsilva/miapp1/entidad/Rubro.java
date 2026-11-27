package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

public class Rubro implements Serializable{
    public int nCodEval;
    public String nombre;
    public double ventaDiariaDN;
    public double ventaDiariaDB;
    public double ventaSemanalDN;
    public double ventaSemanalDB;
    public double ventaMensualDN;
    public double ventaMensualDB;
    public double CostoPorcDN;
    public double CostoPorcDB;
    public double CostoDN;
    public double CostoDB;
    public double UtilidadPorcDN;
    public double UtilidadPorcDB;
    public double UtilidadDN;
    public double UtilidadDB;
    public double totalVentaMensual;
    public double totalUtilidadMensual;

    public Rubro(){}

    public Rubro(String nombre, double ventaDiariaDN,
            double ventaDiariaDB,
            double ventaSemanalDN,
            double ventaSemanalDB,
            double ventaMensualDN,
            double ventaMensualDB,
            double CostoPorcDN,
            double CostoPorcDB,
            double CostoDN,
            double CostoDB,
            double UtilidadPorcDN,
            double UtilidadPorcDB,
            double UtilidadDN,
            double UtilidadDB,
                 double totalVentaMensual, double totalUtilidadMensual ) {
        this.nombre = nombre;
        this.ventaDiariaDN = ventaDiariaDN;
        this.ventaDiariaDB = ventaDiariaDB;
        this.ventaSemanalDN = ventaSemanalDN;
        this.ventaSemanalDB = ventaSemanalDB;
        this.ventaMensualDN = ventaMensualDN;
        this.ventaMensualDB = ventaMensualDB;
        this.CostoPorcDN = CostoPorcDN;
        this.CostoPorcDB = CostoPorcDB;
        this.CostoDN = CostoDN;
        this.CostoDB = CostoDB;
        this.UtilidadPorcDN = UtilidadPorcDN;
        this.UtilidadPorcDB = UtilidadPorcDB;
        this.UtilidadDN = UtilidadDN;
        this.UtilidadDB = UtilidadDB;
        this.totalVentaMensual = totalVentaMensual;
        this.totalUtilidadMensual = totalUtilidadMensual;
    }
}
