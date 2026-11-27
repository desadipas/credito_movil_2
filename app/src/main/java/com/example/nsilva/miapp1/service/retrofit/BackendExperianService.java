package com.example.nsilva.miapp1.service.retrofit;

import com.example.nsilva.miapp1.model.response.ResponseExperian;
import com.example.nsilva.miapp1.model.response.ResponseHistorial;
import com.example.nsilva.miapp1.model.response.ResponseToken;
import com.example.nsilva.miapp1.model.response.request.DocumentoClienteRequest;
import com.example.nsilva.miapp1.model.response.request.TokenRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface BackendExperianService {
    @POST("iam/oauth2/v1/basic/token")
    Call<ResponseToken> getToken(@Header("Content-Type") String ContentType,
                                    @Header("Client_id") String Clientid,
                                    @Header("Client_secret") String Clientsecret,
                                    @Body TokenRequest request);

    @POST("modular/credit-history/v1/hdc/gethistory")
    Call<ResponseHistorial> getHistory(@Header("Authorization") String authorization,
                                                         @Header("Content-Type") String ContentType,
                                                         @Header("Gx_email") String Gxemail,
                                                         @Header("Gx_Key") String GxKey,
                                                         @Header("Gx_usuario") String Gxusuario,
                                                         @Header("Client_id") String Clientid,
                                                         @Header("Client_secret") String Clientsecret,
                                                         @Body DocumentoClienteRequest request);
}
