package com.example.nsilva.miapp1.service.retrofit;

import com.example.nsilva.miapp1.model.response.ResponseExperian;
import com.example.nsilva.miapp1.service.APICallbackE;
import com.google.gson.Gson;

import retrofit2.Call;
import retrofit2.Response;

public class RetrofitCallbackWrapperExperian<T> implements retrofit2.Callback<T> {
    private APICallbackE<T> callback;

    public RetrofitCallbackWrapperExperian(APICallbackE<T> callback) {
        this.callback = callback;
    }

    @Override
    public void onResponse(Call<T> call, Response<T> response) {
        if (response.code() >= 200 && response.code() < 400) {
            this.callback.onSuccess( response.body() );
        } else {
            try {
                ResponseExperian responseError = new Gson().fromJson( response.errorBody().string(), ResponseExperian.class );
                this.callback.onFailure( response.code(), response.message(), responseError );
            } catch (Exception e) {
                this.callback.onFailure(-1, response.message(), (ResponseExperian) null);
            }
        }
    }

    @Override
    public void onFailure(Call<T> call, Throwable t) {
        this.callback.onFailure(-1, t.getMessage(), (ResponseExperian)null);
    }
}
