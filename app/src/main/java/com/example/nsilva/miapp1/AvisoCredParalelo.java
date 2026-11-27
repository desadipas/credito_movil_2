package com.example.nsilva.miapp1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.ePago;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

public class AvisoCredParalelo extends AppCompatActivity {
    AppDatabas appDatabase;
    List<ePago> oCreditos;
    String sDoc;

    TextView txtcred1;
    TextView txtFecVenc1;
    TextView txtPrestamo1;
    TextView txtmontocuota1;
    TextView txtpoducto1;

    TextView txtcred2;
    TextView txtFecVenc2;
    TextView txtPrestamo2;
    TextView txtmontocuota2;
    TextView txtpoducto2;

    Button cmdcerrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aviso_cred_paralelo);

        sDoc = (String)getIntent().getExtras().getSerializable("sDoc");

        txtcred1= (TextView)findViewById(R.id.txtcred1);
        txtFecVenc1= (TextView)findViewById(R.id.txtFecVenc1);
        txtPrestamo1= (TextView)findViewById(R.id.txtPrestamo1);
        txtmontocuota1= (TextView)findViewById(R.id.txtmontocuota1);
        txtpoducto1= (TextView)findViewById(R.id.txtpoducto1);
        txtcred2= (TextView)findViewById(R.id.txtcred2);
        txtFecVenc2= (TextView)findViewById(R.id.txtFecVenc2);
        txtPrestamo2= (TextView)findViewById(R.id.txtPrestamo2);
        txtmontocuota2= (TextView)findViewById(R.id.txtmontocuota2);
        txtpoducto2= (TextView)findViewById(R.id.txtpoducto2);
        cmdcerrar= (Button)findViewById(R.id.cmdcerrar);

        appDatabase = AppDatabas.getIntance(this);
        oCreditos=appDatabase.GetPagoDAO().ListaPagosDeCliente(sDoc);

        txtcred1.setText(String.valueOf(oCreditos.get(0).nCodCred));
        SimpleDateFormat F;
        F=new SimpleDateFormat("dd/MM/yyyy");
        txtFecVenc1.setText(F.format(oCreditos.get(0).dFechaVenc));
        DecimalFormat D;
        D=new DecimalFormat("###,###.##");
        txtPrestamo1.setText(D.format(oCreditos.get(0).nPrestamo));
        txtmontocuota1.setText(D.format(oCreditos.get(0).nMontoCancelaCuota));
        if(oCreditos.get(0).nProd==3){
            txtpoducto1.setText("DIARIO");
        }else{
            txtpoducto1.setText("SEMANAL");
        }


        txtcred2.setText(String.valueOf(oCreditos.get(1).nCodCred));
        F=new SimpleDateFormat("dd/MM/yyyy");
        txtFecVenc2.setText(F.format(oCreditos.get(1).dFechaVenc));
        D=new DecimalFormat("###,###.##");
        txtPrestamo2.setText(D.format(oCreditos.get(1).nPrestamo));
        txtmontocuota2.setText(D.format(oCreditos.get(1).nMontoCancelaCuota));
        if(oCreditos.get(1).nProd==3){
            txtpoducto2.setText("DIARIO");
        }else{
            txtpoducto2.setText("SEMANAL");
        }


        cmdcerrar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v) {
                Cerrar();
                return;
            }
        });


    }

    public void Cerrar(){
        this.finish();
    }

}
