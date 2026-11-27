package com.example.nsilva.miapp1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;

import com.example.nsilva.miapp1.utils.Utilidades;
import com.imagezoom.ImageViewTouch;
import com.imagezoom.ImageViewTouchBase;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class verFotoRotate extends AppCompatActivity {

    ImageViewTouch imgview;
    String cRuta;

    private ImageView imgZoom;
    private Button btnRotateLeft, btnRotateRight;
    private float currentRotation = 0f;
    private String imagePath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_verfoto_rotate);

        imgZoom       = findViewById(R.id.imgZoom);
        btnRotateLeft = findViewById(R.id.btnRotateLeft);
        btnRotateRight= findViewById(R.id.btnRotateRight);

        // Obtener la ruta enviada por Intent (adáptalo a tu caso)
        imagePath = getIntent().getStringExtra("cRuta");

        // 1. Cargar bitmap
        Bitmap bmp = Utilidades.StringToBitMap( imagePath );//BitmapFactory.decodeFile(imagePath);

        // 2. Corregir orientación EXIF (por si la cámara la guarda de lado)
        bmp = rotateIfNeeded(imagePath, bmp);

        imgZoom.setImageBitmap(bmp); // zoom lo maneja la librería

        // 3. Botones para rotar manualmente
        btnRotateLeft.setOnClickListener(v -> {
            currentRotation -= 90f;
            imgZoom.setRotation(currentRotation);
        });

        btnRotateRight.setOnClickListener(v -> {
            currentRotation += 90f;
            imgZoom.setRotation(currentRotation);
        });

    }

    private Bitmap rotateIfNeeded(String path, Bitmap bitmap) {
        try {
            ExifInterface exif = new ExifInterface(path);
            int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL);

            Matrix matrix = new Matrix();

            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    matrix.postRotate(90);
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    matrix.postRotate(180);
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    matrix.postRotate(270);
                    break;
                default:
                    return bitmap; // ya está bien
            }

            return Bitmap.createBitmap(bitmap, 0, 0,
                    bitmap.getWidth(), bitmap.getHeight(),
                    matrix, true);

        } catch (Exception e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        outState.clear();
    }
}
