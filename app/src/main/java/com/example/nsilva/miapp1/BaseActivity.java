package com.example.nsilva.miapp1;

import android.content.DialogInterface;

import com.example.nsilva.miapp1.ui.component.BaseDialog;
import com.example.nsilva.miapp1.ui.component.LoadingDialog;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    LoadingDialog loadingDialog;

    public void showPopupValidate( String message ) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(message)
                .setTitle("Atención!!")
                .setCancelable(false)
                .setNeutralButton("Aceptar",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void showPopupValidate( String title, String message, String action ) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(message)
                .setTitle(title)
                .setCancelable(false)
                .setNeutralButton(action,
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void showLoading() {
        if (loadingDialog == null) {
            loadingDialog = new LoadingDialog(this);
        }
        loadingDialog.starLoadingDialog();
    }

    public void hideLoading() {
        if (loadingDialog != null) {
            loadingDialog.dismissDialog();
        }
    }

    public void showPopup(String title, String message, String action, @Nullable ActionCallback callback) {
        BaseDialog baseDialog = new BaseDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setAction(action)
                .setCallback(callback)
                .setCancelable(true)
                .build();
        baseDialog.show();
    }

    public void showPopup(String title, String message) {
        showPopup(title, message, getString(R.string.common_action_ok), null);
    }


}
