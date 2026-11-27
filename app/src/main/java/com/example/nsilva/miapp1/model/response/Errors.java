package com.example.nsilva.miapp1.model.response;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Errors implements Serializable {
    @SerializedName("errorType")
    private String code;
    @SerializedName("message")
    private String message;
}
