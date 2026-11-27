package com.example.nsilva.miapp1;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface iNegocio {

    @POST("Negocio")
    //public void PostNegocio(@Body inNegocio S, Callback<outNegocio> callback);

        Call<outNegocio> PostNegocio(@Body inNegocio S);

    @POST("Negocio")
        Call<outNegocio> PostNegocio2(@Body inNegocio2 S);

}
