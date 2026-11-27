package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsSBSHist implements Serializable {

    @SerializedName("Fec_rep")
    public Date Fec_rep;

    @SerializedName("Calif_0")
    public Double Calif_0;

    @SerializedName("Calif_1")
    public Double Calif_1;

    @SerializedName("Calif_2")
    public Double Calif_2;

    @SerializedName("Calif_3")
    public Double Calif_3;

    @SerializedName("Calif_4")
    public Double Calif_4;

    @SerializedName("Can_Ents")
    public int Can_Ents;


}
