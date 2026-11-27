package com.example.nsilva.miapp1.service.retrofit;

import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.google.gson.Gson;

import retrofit2.Call;
import retrofit2.Response;

public class RetrofitCallbackWrapper<T> implements retrofit2.Callback<T> {
    private APICallback<T> callback;

    public RetrofitCallbackWrapper(APICallback<T> callback) {
        this.callback = callback;
    }

    @Override
    public void onFailure(Call call, Throwable t) {
        this.callback.onFailure(-1, t.getMessage(), (outNegocio) null);
    }

    @Override
    public void onResponse(Call<T> call, Response<T> response) {
        if (response.code() >= 200 && response.code() < 400) {
            this.callback.onSuccess( response.body() );
        } else {
            try {
                outNegocio responseError = new Gson().fromJson( response.errorBody().string(), outNegocio.class );

                this.callback.onFailure(response.code(), response.message(), responseError );
            } catch (Exception e) {
                this.callback.onFailure(-1, response.message(), (outNegocio) null);
            }
        }
    }
}
