package com.example.nsilva.miapp1.ui;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.Window;
import android.view.WindowManager;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.utils.Utilidades;
import com.imagezoom.ImageViewTouch;
import com.imagezoom.ImageViewTouchBase;

public class verfoto extends AppCompatActivity {

    ImageViewTouch imgview;
    String cRuta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_verfoto);
        imgview = findViewById( R.id.imgview );

        Intent intent = getIntent();
        cRuta = (String) getIntent().getExtras().getSerializable("cRuta");

        imgview.setDisplayType( ImageViewTouchBase.DisplayType.FIT_IF_BIGGER );
        imgview.setImageBitmap( Utilidades.StringToBitMap( cRuta ) );
        //Utilidades.cargarImagenBitmap( this, imgview, cRuta, "Error al cargar imagen.");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        outState.clear();
    }
}
