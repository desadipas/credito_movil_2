package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.nsilva.miapp1.CatalogoCodigos;

/** Cargos de socios de un grupo comunal (ListaCargosSocios), enlazados por nIdGrupo. */
@Entity(tableName = "tabla_grupocomunalcargo",
        indices = {@Index(value = {"nIdGrupo"})})
public class eGrupoComunalCargo {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "nIdGrupo")
    public int nIdGrupo;

    @ColumnInfo(name = "nOrden")
    public int nOrden;

    @ColumnInfo(name = "nCodigo")
    public int nCodigo;

    @ColumnInfo(name = "cDescripcion")
    public String cDescripcion;

    @ColumnInfo(name = "cValor")
    public String cValor;

    public static eGrupoComunalCargo fromCls(CatalogoCodigos c, int nIdGrupo, int nOrden) {
        eGrupoComunalCargo e = new eGrupoComunalCargo();
        e.nIdGrupo = nIdGrupo;
        e.nOrden = nOrden;
        e.nCodigo = c.nCodigo;
        e.cDescripcion = c.cDescripcion;
        e.cValor = c.cValor;
        return e;
    }

    public CatalogoCodigos toCls() {
        CatalogoCodigos c = new CatalogoCodigos();
        c.nCodigo = nCodigo;
        c.cDescripcion = cDescripcion;
        c.cValor = cValor;
        return c;
    }
}
