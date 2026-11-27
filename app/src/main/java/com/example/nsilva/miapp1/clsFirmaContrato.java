package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsFirmaContrato  implements Serializable {

    @SerializedName("sCodPers")
    public String sCodPers;

    @SerializedName("nImg")
    public String nImg;

    @SerializedName("psCodUsu")
    public String psCodUsu;


}
