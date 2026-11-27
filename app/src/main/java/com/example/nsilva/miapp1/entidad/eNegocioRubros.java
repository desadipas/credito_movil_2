package com.example.nsilva.miapp1.entidad;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_negociorubro")
public class eNegocioRubros {
    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cEntidad")
    public String nombre;

    @ColumnInfo(name = "nVentaDiariaDN")
    public Double ventaDiariaDN=0.0;

    @ColumnInfo(name = "nVentaDiariaDB")
    public Double ventaDiariaDB=0.0;

    @ColumnInfo(name = "nVentaSemanalDN")
    public Double ventaSemanalDN=0.0;

    @ColumnInfo(name = "nVentaSemanalDB")
    public Double ventaSemanalDB=0.0;

    @ColumnInfo(name = "nVentaMensualDN")
    public Double ventaMensualDN=0.0;

    @ColumnInfo(name = "nVentaMensualDB")
    public Double ventaMensualDB=0.0;

    @ColumnInfo(name = "nCostoPorcDN")
    public Double CostoPorcDN=0.0;

    @ColumnInfo(name = "nCostoPorcDB")
    public Double CostoPorcDB=0.0;

    @ColumnInfo(name = "nCostoDN")
    public Double CostoDN=0.0;

    @ColumnInfo(name = "nCostoDB")
    public Double CostoDB=0.0;

    @ColumnInfo(name = "nUtilidadPorcDN")
    public Double UtilidadPorcDN=0.0;

    @ColumnInfo(name = "nUtilidadPorcDB")
    public Double UtilidadPorcDB=0.0;

    @ColumnInfo(name = "nUtilidadDN")
    public Double UtilidadDN=0.0;

    @ColumnInfo(name = "nUtilidadDB")
    public Double UtilidadDB=0.0;

    @ColumnInfo(name = "nTotalVentaMensual")
    public Double totalVentaMensual=0.0;

    @ColumnInfo(name = "nTotalUtilidadMensual")
    public Double totalUtilidadMensual=0.0;

    @ColumnInfo(name = "nCodEval")
    public int nCodEval=0;

}
