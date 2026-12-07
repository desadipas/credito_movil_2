package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsExperian;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eZona;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.example.nsilva.miapp1.service.EnvioPersonaNegocio;

import retrofit2.Call;
import retrofit2.Callback;

public class Persona extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private final static String[] names = { "Perro", "Gato", "Caballo",
            "Canario", "Vaca", "Cerdo" };

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    public ClaseGlobal G;
    public boolean bDesemACuenta=false;

    public List<String> ArrZonas;
    public List<String> ArrDistritos;
    public List<String> ArrProv;
    public List<String> ArrDpto;
    public List<String> ArrGenero;
    public List<String> ArrNivEduc;
    public List<String> ArrTipoVivie;
    public List<String> ArrTiempoResid;
    public List<String> ArrExperienActiv;
    public List<String> ArrEstadoCivil;
    public List<String> ArrBancos;
    public Boolean bNuevoCliente;
    public String sDoc;
    public String sProd;
    public List<String> ArrTipoDoc;

    EditText txtDocB;
    outNegocio oInfoEmpenio;
    clsTasacionCliente clsTasacionCliente;
    Spinner spTipoDoc;
    EditText TxtDoc;
    LinearLayout lyTipoDocConyuge;
    Spinner spEstadoCiv;
    Spinner spTipoDocConyuge;
    Spinner spbanco;
    EditText txtNroCta;
    EditText txtNroCtaCCI;

    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(Persona.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    Persona.this.finish();
                    Toast.makeText(Persona.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){


                    Toast.makeText(Persona.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(Persona.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_persona);

        spTipoDoc = findViewById( R.id.spTipoDoc );
        TxtDoc = findViewById( R.id.TxtDoc );
        lyTipoDocConyuge = findViewById( R.id.lyTipoDocConyuge );
        spEstadoCiv = findViewById( R.id.spEstadoCiv );
        spTipoDocConyuge = findViewById( R.id.spTipoDocConyuge );
        spbanco= findViewById( R.id.spbanco );
        txtNroCta= findViewById( R.id.txtNroCta );
        txtNroCtaCCI= findViewById( R.id.txtNroCtaCCI );

        try {

            oInfoEmpenio = new outNegocio();
            clsTasacionCliente = new clsTasacionCliente();
                    Intent intent = getIntent();
                    G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
                    sProd=intent.getStringExtra("sProd");
                    bDesemACuenta=intent.getBooleanExtra("bDesemACuenta",false);

            if (sProd.compareTo("5")==0){
                        oInfoEmpenio = (outNegocio)getIntent().getExtras().getSerializable("DatosSolicitud" ); // mdipas 2024
                clsTasacionCliente = oInfoEmpenio.oRespuesTasacionClientes.get(0);
                    }
                    ValidaUsuario();

                    sDoc=null;
                    sDoc=(String)getIntent().getStringExtra("sDoc");
                    EditText txtData = (EditText)findViewById(R.id.TxtDoc);


                    Spinner spDpto = (Spinner)findViewById(R.id.cbodep);
                    CargaDepartamentos();
                   ArrayAdapter adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                    spDpto.setAdapter(adapter);

                    Spinner spProv = (Spinner)findViewById(R.id.cboprov);
                    CargaProvincias(ArrDpto.get(0));
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrProv);
                    spProv.setAdapter(adapter);

                    Spinner spDist = (Spinner)findViewById(R.id.cboDist);

                    //******************************************************************
                    Spinner spGenero = (Spinner)findViewById(R.id.spGenero);
                    CargaGenero();
                    ArrayAdapter adapterGen = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrGenero);
                    spGenero.setAdapter(adapterGen);

                    //******************************************************************
                    CargaBancos();
                    ArrayAdapter adapterbancos = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrBancos);
                    spbanco.setAdapter(adapterbancos);


                    //******************************************************************
                    CargaEstadoCivil();
                    Spinner spEstadoCivil = (Spinner)findViewById(R.id.spEstadoCiv);
                    ArrayAdapter adapterEstCiv = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrEstadoCivil);
                    spEstadoCivil.setAdapter(adapterEstCiv);

                    //******************************************************************

                    CargaNivelEducacion();
                    Spinner spNivelEduc = (Spinner)findViewById(R.id.spNivelEduc);
                    ArrayAdapter adapterNivelEduc = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrNivEduc);
                    spNivelEduc.setAdapter(adapterNivelEduc);

                    //******************************************************************
                    CargaTipodeVivienda();
                    Spinner spTipoViviv = (Spinner)findViewById(R.id.spTipoViviv);
                    ArrayAdapter adapterTipoViviv = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrTipoVivie);
                    spTipoViviv.setAdapter(adapterTipoViviv);

                    //******************************************************************
                    CargaTiempoResidencia();
                    Spinner spTiempoResid = (Spinner)findViewById(R.id.spTiempoResid);
                    ArrayAdapter adapterTiempoResid = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrTiempoResid);
                    spTiempoResid.setAdapter(adapterTiempoResid);

                    //******************************************************************

                    CargaExperienciaActividad();
                    Spinner spExperActiv = (Spinner)findViewById(R.id.spExperActiv);
                    ArrayAdapter adapterExperActiv = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrExperienActiv);
                    spExperActiv.setAdapter(adapterExperActiv);

                    //******************************************************************

            cargaTipoDocumento();

            HabilitaPantalla(false);

                    spDpto.setOnItemSelectedListener(this);
                    spProv.setOnItemSelectedListener(this);
                    spDist.setOnItemSelectedListener(this);
            spTipoDoc.setOnItemSelectedListener(this);
            spEstadoCiv.setOnItemSelectedListener(this);

                    if (sDoc!=null){
                        txtData.setText(sDoc);
                        CargaDataPersona();

                        if (sProd.compareTo("5")==0){
                            Button Boton = findViewById(R.id.cmdNuevo);
                            Boton.setEnabled(false);
                            setDatosEmpenio();
                        }

                    }


        } catch (Exception e) {
            String M;
            Log.e("ERROR", e.getMessage());
            M=e.getMessage();
            M=M;
        }
    }

    public void setDatosEmpenio(){
        EditText TxtNom = findViewById(R.id.TxtNom);
        TxtNom.setText(clsTasacionCliente.cNombresApellidos);

        EditText TxtApe = findViewById(R.id.TxtApe);
        TxtApe.setText(clsTasacionCliente.cNombresApellidos);

        EditText a = findViewById(R.id.TxtMovil);
        a.setText(clsTasacionCliente.cMovil);

        EditText b = findViewById(R.id.TxtDirDom);
        b.setText( clsTasacionCliente.cDireccion );

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        Spinner spZonas;
        ArrayAdapter adapter;

        switch (parent.getId()){
            case R.id.cbodep:


                    spZonas = (Spinner) findViewById(R.id.cboprov);
                    CargaProvincias(ArrDpto.get(position).toString().substring(ArrDpto.get(position).toString().length() - 12).toString());
                    if (ArrProv!=null) {
                        adapter = new ArrayAdapter<String>(this,
                                android.R.layout.simple_spinner_dropdown_item, ArrProv);
                        spZonas.setAdapter(adapter);
                    }
                    break;

            case R.id.cboprov:

                spZonas = (Spinner) findViewById(R.id.cboDist);
                CargaDistritos(ArrProv.get(position).toString().substring(ArrProv.get(position).toString().length() - 12).toString());
                if (ArrDistritos!=null) {
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrDistritos);
                    spZonas.setAdapter(adapter);
                }
                break;
            case R.id.cboDist:

                spZonas = (Spinner) findViewById(R.id.cboZona);
                CargaZonas(ArrDistritos.get(position).toString().substring(ArrDistritos.get(position).toString().length() - 12).toString());
                if (ArrZonas!=null) {
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrZonas);
                    spZonas.setAdapter(adapter);
                }
                break;
            case R.id.spEstadoCiv:
                int nCodEstadoCiv = Integer.valueOf(spEstadoCiv.getSelectedItem().toString().substring(spEstadoCiv.getSelectedItem().toString().length()-15).trim());
                if ( nCodEstadoCiv == 2 )
                {
                    lyTipoDocConyuge.setVisibility( View.VISIBLE );
                }
                // Apellido de casado(a): solo aplica si es casado(a)
                EditText txtApeCasadoSel = findViewById(R.id.txtApeCasado);
                if (nCodEstadoCiv == 2) {
                    txtApeCasadoSel.setEnabled(findViewById(R.id.cmdAceptar).isEnabled());
                } else {
                    txtApeCasadoSel.setText("");
                    txtApeCasadoSel.setEnabled(false);
                }
                break;

        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public void CargaDepartamentos(){



        try {

            appDatabase = AppDatabas.getIntance(Persona.this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaDepartamentos();

            Integer i;
            ArrDpto= new ArrayList<>();
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrDpto.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaProvincias(String psCodDep){



        try {

            appDatabase = AppDatabas.getIntance(Persona.this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaProvincias(psCodDep);
            ArrProv=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrProv.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaDistritos(String psCodProv){



        try {

            appDatabase = AppDatabas.getIntance(Persona.this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaDistritos(psCodProv);
            ArrDistritos=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrDistritos.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

     public void CargaZonas(String psCodZonas){

     try {

         appDatabase = AppDatabas.getIntance(Persona.this);

         List<eZona> ListaDpto;
         ListaDpto=appDatabase.GetZonaDAO().ListaZonas(psCodZonas);
         ArrZonas=new ArrayList<>();
         Integer i;
         for (i=0;i<=ListaDpto.size()-1;i++){

             ArrZonas.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
         }


     } catch (Exception e) {
         Log.e("ERROR", e.getMessage());
     }



 }

    public void CargaGenero(){

        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1002,"1002");


        ArrGenero=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrGenero.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }



    }

    public void CargaBancos(){

        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(2064,"2064");

        ArrBancos=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrBancos.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }



    }

    public void CargaNivelEducacion(){

        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(2032,"2032");

        ArrNivEduc=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrNivEduc.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }

    }

    public void CargaTipodeVivienda(){

        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(2033,"2033");

        ArrTipoVivie=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrTipoVivie.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }

    }

    public void CargaTiempoResidencia(){

        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(2034,"2034");

        ArrTiempoResid=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrTiempoResid.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }

    }

    public void CargaExperienciaActividad(){

        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(2035,"2035");

        ArrExperienActiv=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrExperienActiv.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }

    }

    public void CargaEstadoCivil(){
        appDatabase = AppDatabas.getIntance(Persona.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1000,"1000");


        ArrEstadoCivil=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrEstadoCivil.add( String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }

    }

    public void Graba(View view){

        if (ValidarDatos()==false){
            return;
        }


        ePersona P;

        try {

            // Editar: se parte del registro existente para no perder los campos que no están
            // en el formulario (cCategoria, nMontoMaximo, nPlazoMaximo, nCodCred, nSaldoCap, etc.)
            appDatabase = AppDatabas.getIntance(Persona.this);
            String cDocAct = ((EditText)findViewById(R.id.TxtDoc)).getText().toString().trim();
            List<ePersona> lExiste = appDatabase.GetPersonaDAO().ListaPersona(cDocAct);
            if (lExiste != null && lExiste.size() > 0) {
                P = lExiste.get(0);
            } else {
                P = new ePersona();
                P.dFechareg = new Date();
            }


            EditText txtData = (EditText)findViewById(R.id.TxtDoc);
            P.cDoc= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtNom);
            P.cNombres= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtApe);
            P.cApellidos=  txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtApeMaterno);
            P.cApeMaterno= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtApeCasado);
            P.cApeCasado= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtFecNac);
            SimpleDateFormat F;
            F=new SimpleDateFormat("dd/MM/yyyy");
            P.dFechaNac= F.parse(txtData.getText().toString().trim());
            Spinner spData = (Spinner)findViewById(R.id.spGenero);
            P.cCodGenero= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-12).trim();
            txtData = (EditText)findViewById(R.id.TxtDirDom);
            P.cDirecDom= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtRef);
            P.cRefDirDom= txtData.getText().toString().trim();
            spData = (Spinner)findViewById(R.id.cboZona);
            P.cZonaDom= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();
            txtData = (EditText)findViewById(R.id.TxtMovil);
            P.cMovil1= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtDocCyg);
            P.cDocConyuge= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtTelFijo);
            P.cTelefFijo= txtData.getText().toString().trim();
            spData = (Spinner)findViewById(R.id.spEstadoCiv);
            P.nCodEstadoCiv= Integer.valueOf(spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim());
            if (P.nCodEstadoCiv != 2) P.cApeCasado = "";

            spData = (Spinner)findViewById(R.id.spNivelEduc);
            P.cNivelEducac= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();

            spData = (Spinner)findViewById(R.id.spTipoViviv);
            P.cTipoVivienda= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();

            spData = (Spinner)findViewById(R.id.spTiempoResid);
            P.cTiempoResidencia= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();

            spData = (Spinner)findViewById(R.id.spExperActiv);
            P.cExperienActiv= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();

            txtData = (EditText)findViewById(R.id.txtDep);
            P.nNumDep=Integer.valueOf(txtData.getText().toString().trim());
            P.cUser= G.GetUser();

            P.cNomBanco= "";
            P.nCodBanco= Integer.parseInt( spbanco.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-12).trim());
            P.cNroCtaAho= txtNroCta.getText().toString().trim();
            P.cNroCtaCCI= txtNroCtaCCI.getText().toString().trim();

            P.sTipoTarifario= G.GetTarifario();
            P.sProd= sProd;
            // mdipas
            P.nTipoDoc = Integer.valueOf(spTipoDoc.getSelectedItem().toString().substring(spTipoDoc.getSelectedItem().toString().length()-15).trim());
            P.nTipoDocConyuge = Integer.valueOf(spTipoDocConyuge.getSelectedItem().toString().substring(spTipoDocConyuge.getSelectedItem().toString().length()-15).trim());
            P.nActualizado=1;
            P.nPorEnviar=1; // pendiente hasta que el servidor confirme (145)

            // 1) Siempre se graba primero en el celular
            appDatabase.GetPersonaDAO().insert(P);

            // 2) Registro en línea (nSolicitud 145)
            EnviaPersonaOnline(P.cDoc);

        } catch (Exception e) {
            Log.e("ERROR", String.valueOf(e.getMessage()));
            Toast.makeText(Persona.this, "Error al grabar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }

    }

    private void EnviaPersonaOnline(String cDoc){
        final Button cmdGraba = findViewById(R.id.cmdAceptar);
        if (cmdGraba != null) cmdGraba.setEnabled(false);
        this.pd = ProgressDialog.show(this, "Procesando", "Registrando persona...", true, false);

        EnvioPersonaNegocio.enviarPersona(this, G, cDoc, new EnvioPersonaNegocio.Resultado() {
            @Override
            public void fin(int estado, String mensaje) {
                if (Persona.this.pd != null) Persona.this.pd.dismiss();
                if (cmdGraba != null) cmdGraba.setEnabled(true);
                if (isFinishing()) return;

                if (estado == EnvioPersonaNegocio.RECHAZADO) {
                    // El backend no aceptó el registro: se muestra su mensaje y se queda en pantalla
                    new AlertDialog.Builder(Persona.this)
                            .setTitle("Registro de Persona")
                            .setMessage(mensaje.isEmpty() ? "El servidor no aceptó el registro" : mensaje)
                            .setPositiveButton("Aceptar", null)
                            .show();
                    return;
                }

                if (estado == EnvioPersonaNegocio.ENVIADO) {
                    Toast.makeText(Persona.this, mensaje.isEmpty() ? "Persona registrada en línea" : mensaje, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Persona.this, mensaje, Toast.LENGTH_LONG).show();
                }
                Persona.this.finish();
            }
        });
    }

    /** Servicio 143 (mismo armado que Consultaexperian2.RecuperaDatos): trae nombres y apellidos. */
    private void ConsultaDatosServicio143(String cDoc){
        inNegocio oIn = new inNegocio();
        oIn.nSolicitud = 143;
        oIn.sToken = "";
        oIn.sCodUsu = G.sUser.trim();
        oIn.cDoc = cDoc;

        this.pd = ProgressDialog.show(this, "Procesando", "Consultando datos del cliente...", true, false);

        Call<outNegocio> oCall = new RestService().getServiceNegocio().PostNegocio(oIn);
        oCall.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                if (Persona.this.pd != null) Persona.this.pd.dismiss();
                if (isFinishing()) return;

                outNegocio oResp = response.body();
                if (oResp != null && oResp.nResultado == 1
                        && oResp.oBandejaExperian != null && oResp.oBandejaExperian.size() > 0) {
                    clsExperian E = oResp.oBandejaExperian.get(0);
                    LlenaYBloquea(R.id.TxtNom, E.cNombres);
                    LlenaYBloquea(R.id.TxtApe, E.cApePat);
                    LlenaYBloquea(R.id.txtApeMaterno, E.cApeMat);
                } else {
                    Toast.makeText(Persona.this, "No se encontraron datos, ingrese manualmente", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (Persona.this.pd != null) Persona.this.pd.dismiss();
                if (isFinishing()) return;
                if (t instanceof IOException) {
                    Toast.makeText(Persona.this, "No hay conexion a Internet, ingrese los datos manualmente", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Persona.this, String.valueOf(t.getMessage()), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    /** Llena el campo y lo bloquea solo si el servicio trajo dato; si no, queda libre para digitar. */
    private void LlenaYBloquea(int id, String valor){
        EditText txt = findViewById(id);
        if (valor != null && valor.trim().length() > 0) {
            txt.setText(valor.trim());
            txt.setEnabled(false);
        } else {
            txt.setEnabled(true);
        }
    }

    public void CargaDataPersona(){

        List<ePersona> oPersona;
        ePersona P;

        txtDocB = (EditText)findViewById(R.id.TxtDoc);

        appDatabase = AppDatabas.getIntance(Persona.this);
        oPersona=appDatabase.GetPersonaDAO().ListaPersona(txtDocB.getText().toString().trim());
        if (oPersona.size()>0) {
            P = oPersona.get(0);
        }
        else{
            String cDocBus = txtDocB.getText().toString().trim();
            if (cDocBus.length() > 0) {
                // No existe en el celular: se pasa a Nuevo Cliente y se consulta el servicio 143
                LimpiaPantalla();               // también limpia TxtDoc
                txtDocB.setText(cDocBus);       // se conserva el documento buscado
                bNuevoCliente = true;
                HabilitaPantalla(true);
                ConsultaDatosServicio143(cDocBus);
                return;
            }

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Persona No Existe")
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
            return;

        }

        bNuevoCliente=false;

        EditText TxtNom = (EditText)findViewById(R.id.TxtNom);
        TxtNom.setText(P.cNombres);

        EditText TxtApe = (EditText)findViewById(R.id.TxtApe);
        TxtApe.setText(P.cApellidos);

        EditText txtApeMaterno = (EditText)findViewById(R.id.txtApeMaterno);
        txtApeMaterno.setText(P.cApeMaterno == null ? "" : P.cApeMaterno);

        EditText txtApeCasado = (EditText)findViewById(R.id.txtApeCasado);
        txtApeCasado.setText(P.cApeCasado == null ? "" : P.cApeCasado);

        EditText TxtFecNac = (EditText)findViewById(R.id.TxtFecNac);
        SimpleDateFormat F;
        F= new SimpleDateFormat("dd/MM/yyyy");
        TxtFecNac.setText(F.format(P.dFechaNac));

        if ( P.cApePaterno.trim().length() > 0 ) {
            TxtApe.setText( P.cApePaterno == null ? "" : P.cApePaterno );
        }

        Spinner spGenero = (Spinner)findViewById(R.id.spGenero);
        Integer i;
        if (P.cCodGenero.trim().length()>0) {
            for (i = 0; i < spGenero.getCount(); i++) {

                if (spGenero.getItemAtPosition(i).toString().substring(spGenero.getItemAtPosition(i).toString().length() - 3).trim().compareTo(P.cCodGenero) == 0) {
                    spGenero.setSelection(i);
                    break;
                }
            }
        }
        EditText TxtDirDom = (EditText)findViewById(R.id.TxtDirDom);
        TxtDirDom.setText(P.cDirecDom);

        EditText txtRef = (EditText)findViewById(R.id.txtRef);
        txtRef.setText(P.cRefDirDom);

        //DPTO
        Spinner cboTempo = (Spinner)findViewById(R.id.cbodep);
        cboTempo.setOnItemSelectedListener(null);

        String cCodDist;
        cCodDist=P.cZonaDom;

        if (cCodDist.trim().length()>0) {
            cCodDist = cCodDist.substring(0, 2) + "0000000000";
            for (i = 0; i < cboTempo.getCount(); i++) {

                if (cboTempo.getItemAtPosition(i).toString().substring(cboTempo.getItemAtPosition(i).toString().length() - 15).trim().compareTo(cCodDist) == 0) {
                    cboTempo.setSelection(i);

                    Spinner spZonas = (Spinner) findViewById(R.id.cboprov);
                    CargaProvincias(cCodDist);
                    ArrayAdapter adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrProv);
                    spZonas.setAdapter(adapter);

                    break;
                }
            }
        }
        //Provincia
         cboTempo = (Spinner)findViewById(R.id.cboprov);
        cboTempo.setOnItemSelectedListener(null);

        cCodDist=P.cZonaDom;
        if (cCodDist.trim().length()>0) {
            cCodDist = cCodDist.substring(0, 4) + "00000000";

            for (i = 0; i < cboTempo.getCount(); i++) {

                if (cboTempo.getItemAtPosition(i).toString().substring(cboTempo.getItemAtPosition(i).toString().length() - 15).trim().compareTo(cCodDist) == 0) {
                    cboTempo.setSelection(i);

                    Spinner spZonas = (Spinner) findViewById(R.id.cboDist);
                    CargaDistritos(cCodDist);
                    ArrayAdapter adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrDistritos);
                    spZonas.setAdapter(adapter);
                    break;
                }
            }
        }
        //Distrito
        cboTempo = (Spinner)findViewById(R.id.cboDist);
        cboTempo.setOnItemSelectedListener(null);

        cCodDist=P.cZonaDom;
        if (cCodDist.trim().length()>0) {
            cCodDist = cCodDist.substring(0, 6) + "000000";
            for (i = 0; i < cboTempo.getCount(); i++) {

                if (cboTempo.getItemAtPosition(i).toString().substring(cboTempo.getItemAtPosition(i).toString().length() - 15).trim().compareTo(cCodDist) == 0) {
                    cboTempo.setSelection(i);

                    Spinner spZonas = (Spinner) findViewById(R.id.cboZona);
                    CargaZonas(cCodDist);
                    ArrayAdapter adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrZonas);
                    spZonas.setAdapter(adapter);

                    break;
                }
            }
        }

        //Zona
        cboTempo = (Spinner)findViewById(R.id.cboZona);
        cboTempo.setOnItemSelectedListener(null);

        cCodDist=P.cZonaDom;
        if (cCodDist.trim().length()>0) {
            for (i = 0; i < cboTempo.getCount(); i++) {

                if (cboTempo.getItemAtPosition(i).toString().substring(cboTempo.getItemAtPosition(i).toString().length() - 15).trim().compareTo(cCodDist) == 0) {
                    cboTempo.setSelection(i);
                    break;
                }
            }

        }

        EditText TxtMovil = (EditText)findViewById(R.id.TxtMovil);
        TxtMovil.setText(P.cMovil1);

        EditText TxtDocCyg = (EditText)findViewById(R.id.TxtDocCyg);
        TxtDocCyg.setText(P.cDocConyuge);

        EditText TxtTelFijo = (EditText)findViewById(R.id.TxtTelFijo);
        TxtTelFijo.setText(P.cTelefFijo);

        Spinner spEstadoCiv = (Spinner)findViewById(R.id.spEstadoCiv);
        String sEstCiv;
        sEstCiv=String.valueOf(P.nCodEstadoCiv).trim();
        if (sEstCiv.trim().length()>0) {
            for (i = 0; i < spEstadoCiv.getCount(); i++) {

                if (spEstadoCiv.getItemAtPosition(i).toString().substring(spEstadoCiv.getItemAtPosition(i).toString().length() - 2).trim().compareTo(sEstCiv) == 0) {
                    spEstadoCiv.setSelection(i);
                    break;
                }
            }
        }

        EditText txtDep = (EditText)findViewById(R.id.txtDep);
        txtDep.setText(String.valueOf(P.nNumDep));


        EditText txtNroCta= (EditText)findViewById(R.id.txtNroCta);
        txtNroCta.setText(P.cNroCtaAho);

        txtNroCtaCCI.setText(P.cNroCtaCCI);

        for (i = 0; i < spbanco.getCount(); i++) {

            if (spbanco.getItemAtPosition(i).toString().substring(spbanco.getItemAtPosition(i).toString().length() - 2).trim().compareTo(String.valueOf(P.nCodBanco).trim()) == 0) {
                spbanco.setSelection(i);
                break;
            }
        }


        // mdipas
        String sTipoDoc;
        sTipoDoc=String.valueOf(P.nTipoDoc).trim();
        if (sTipoDoc.trim().length()>0) {
            for (i = 0; i < spTipoDoc.getCount(); i++) {
                if (spTipoDoc.getItemAtPosition(i).toString().substring(spTipoDoc.getItemAtPosition(i).toString().length() - 3).trim().compareTo(sTipoDoc) == 0) {
                    spTipoDoc.setSelection(i);
                    break;
                }
            }
        }
        String sTipoDocConyuge;
        sTipoDocConyuge=String.valueOf(P.nTipoDocConyuge).trim();
        if (sTipoDocConyuge.trim().length()>0) {
            for (i = 0; i < spTipoDocConyuge.getCount(); i++) {
                if (spTipoDocConyuge.getItemAtPosition(i).toString().substring(spTipoDocConyuge.getItemAtPosition(i).toString().length() - 3).trim().compareTo(sTipoDocConyuge) == 0) {
                    spTipoDocConyuge.setSelection(i);
                    break;
                }
            }
        }

    }

    public void RecuperaCliente_2(View view){
        CargaDataPersona();
    }
    public void RecuperaCliente(View view){



        txtDocB = (EditText)findViewById(R.id.TxtDoc);
        if (txtDocB.getText().length()!= 8) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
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

            txtDocB.requestFocus();
            return;
        }


        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=26;
        CC.sToken="";
        CC.cDoc=txtDocB.getText().toString().trim();
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.oPersonas!=null){
                    ePersona oPersona;
                    oPersona=new ePersona();
                    int i;
                    i=0;
                    oPersona.cDoc = oNegResp.oPersonas.get(i).cDoc;
                    oPersona.dFechaNac = oNegResp.oPersonas.get(i).dFechaNac;
                    oPersona.cApellidos = oNegResp.oPersonas.get(i).cApellidos;
                    oPersona.cApeMaterno = oNegResp.oPersonas.get(i).cApeMaterno;
                    oPersona.cApeCasado = oNegResp.oPersonas.get(i).cApeCasado;
                    oPersona.cNombres = oNegResp.oPersonas.get(i).cNombres;
                    oPersona.nCodEstadoCiv = oNegResp.oPersonas.get(i).nCodEstadoCiv;
                    oPersona.cDocConyuge = oNegResp.oPersonas.get(i).cDocConyuge;
                    oPersona.cCodGenero = oNegResp.oPersonas.get(i).cCodGenero;
                    oPersona.cMovil1 = oNegResp.oPersonas.get(i).cMovil1;
                    oPersona.cMovil2 = oNegResp.oPersonas.get(i).cMovil2;
                    oPersona.cTelefFijo = oNegResp.oPersonas.get(i).cTelefFijo;
                    oPersona.cDirecDom = oNegResp.oPersonas.get(i).cDirecDom;
                    oPersona.cDistritoDom = oNegResp.oPersonas.get(i).cDistritoDom;
                    oPersona.cZonaDom = oNegResp.oPersonas.get(i).cZonaDom;
                    oPersona.cRefDirDom = oNegResp.oPersonas.get(i).cRefDirDom;
                    oPersona.cNomBanco = oNegResp.oPersonas.get(i).cNomBanco;
                    oPersona.cNroCtaAho = oNegResp.oPersonas.get(i).cNroCtaAho;
                    oPersona.nSaldoCap = oNegResp.oPersonas.get(i).nSaldoCap;
                    oPersona.nCodCred = oNegResp.oPersonas.get(i).nCodCred;
                    oPersona.nTipoDoc = oNegResp.oPersonas.get(i).nTipoDoc;

                    appDatabase = AppDatabas.getIntance(Persona.this);
                    appDatabase.GetPersonaDAO().insert(oPersona);

                    if (Persona.this.pd != null) {
                        Persona.this.pd.dismiss();
                    }

                    CargaDataPersona();

                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(Persona.this);
                    builder.setMessage("No se encontró al Cliente")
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

                    txtDocB.requestFocus();

                }

                if (Persona.this.pd != null) {
                    Persona.this.pd.dismiss();
                }



            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(Persona.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    CargaDataPersona();
                }
                else{
                    Toast.makeText(Persona.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
                if (Persona.this.pd != null) {
                    Persona.this.pd.dismiss();
                }
            }
        });

    }

    public static boolean validarFecha(String fecha) {
        try {
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
            formatoFecha.setLenient(false);
            formatoFecha.parse(fecha);
        } catch (ParseException e) {
            return false;
        }
        return true;
    }

    public static boolean isNumeric(String str)
    {
        try
        {
            double d = Double.parseDouble(str);
        }
        catch(NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }

    public boolean ValidarDatos(){
        int nTipoDoc = Integer.valueOf(spTipoDoc.getSelectedItem().toString().substring(spTipoDoc.getSelectedItem().toString().length()-15).trim());
        int nCodEstadoCiv = Integer.valueOf(spEstadoCiv.getSelectedItem().toString().substring(spEstadoCiv.getSelectedItem().toString().length()-15).trim());
        int nTipoDocCony = Integer.valueOf(spTipoDocConyuge.getSelectedItem().toString().substring(spTipoDocConyuge.getSelectedItem().toString().length()-15).trim());

        EditText txtDoc = (EditText)findViewById(R.id.TxtDoc);
        if (txtDoc.getText().length()!= 8
        && nTipoDoc == 3
        ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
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

            txtDoc.requestFocus();
            return  false;
        }

        EditText TxtApe = (EditText)findViewById(R.id.TxtApe);
        if (TxtApe.getText().length()== 0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar los Apellidos")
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

            TxtApe.requestFocus();
            return  false;
        }

        EditText txtApeMaterno = (EditText)findViewById(R.id.txtApeMaterno);
        if (txtApeMaterno.getText().toString().trim().length()== 0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar el Apellido Materno")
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

            txtApeMaterno.requestFocus();
            return  false;
        }

        EditText TxtNom = (EditText)findViewById(R.id.TxtNom);
        if (TxtNom.getText().length()== 0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar los Nombres")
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

            TxtNom.requestFocus();
            return  false;
        }


        EditText TxtFecNac = (EditText)findViewById(R.id.TxtFecNac);
        if ( validarFecha(TxtFecNac.getText().toString()) == false ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Fecha de Nacimiento Incorrecta")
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

            TxtFecNac.requestFocus();
            return  false;
        }

        //SI ES CASADO
        Spinner spEstCiv = (Spinner)findViewById(R.id.spEstadoCiv);
        if (spEstCiv.getSelectedItem().toString().substring(spEstCiv.getSelectedItem().toString().length()-2).trim().compareTo("2")==0) {
            EditText TxtDocCyg = (EditText)findViewById(R.id.TxtDocCyg);
            if ( TxtDocCyg.getText().length()!=8
                    && nTipoDocCony == 3
            ) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("DNI de Conyuge Incorrecto")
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

                TxtDocCyg.requestFocus();
                return  false;
            }
        }


    EditText TxtMovil = (EditText)findViewById(R.id.TxtMovil);
        if ( TxtMovil.getText().length()!=9 ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Celular Incorrecto")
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

            TxtMovil.requestFocus();
            return  false;
        }

        EditText TxtTelFijo = (EditText)findViewById(R.id.TxtTelFijo);
        if ( TxtTelFijo.getText().length()<6 ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Telefono Fijo Incorrecto")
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

            TxtTelFijo.requestFocus();
            return  false;
        }

        EditText TxtDirDom = (EditText)findViewById(R.id.TxtDirDom);
        if ( TxtDirDom.getText().length()==0 ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Falta Ingresar Direcccion de Domicilio")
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

            TxtDirDom.requestFocus();
            return  false;
        }

        EditText txtDep = (EditText)findViewById(R.id.txtDep);
        if ( isNumeric(txtDep.getText().toString())==false ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Dependientes Incorrecto")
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

            txtDep.requestFocus();
            return  false;
        }

        Spinner spCombo = (Spinner)findViewById(R.id.spbanco);
        //valida datos si es con abono en cuenta
        if(bDesemACuenta){
            //Valida si selecciono un banco

            if (spCombo.getSelectedItem().toString().substring(spCombo.getSelectedItem().toString().length()-2).trim().compareTo("1")==0) {

                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("Debe Seleccionar el banco donde se abonará el préstamo")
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

                    spCombo.requestFocus();
                    return  false;

            }
        }

        //Validar cuenta Interna
        /*
        if (spCombo.getSelectedItem().toString().substring(spCombo.getSelectedItem().toString().length()-2).trim().compareTo("2")==0) {

            if (!validarCuentaBCP(txtNroCta.getText().toString())) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuenta invalida")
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

                txtNroCta.requestFocus();
                return false;
            }


        }
        */

        //Validar CCI
        /*
        if (!validarCCI(txtNroCtaCCI.getText().toString())) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Cuenta CCI invalida")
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

            txtNroCtaCCI.requestFocus();
            return false;
        }
        */

        return true;
    }

        public static boolean validarCCI(String cci) {
            if (cci == null || !cci.matches("\\d{20}")) {
                return false;
            }

            /*
            // Los últimos 2 dígitos son el verificador
            String cuerpo = cci.substring(0, 18);
            int dv = Integer.parseInt(cci.substring(18, 20));

            // Convertir cada dígito a número y aplicar el algoritmo módulo 97
            StringBuilder sb = new StringBuilder();
            for (char c : cuerpo.toCharArray()) {
                sb.append(c);
            }

            // Agregar "00" al final como indica el BCRP
            sb.append("00");

            // Convertir a número grande
            java.math.BigInteger big = new java.math.BigInteger(sb.toString());

            // Calcular módulo 97
            int resultado = 98 - big.mod(java.math.BigInteger.valueOf(97)).intValue();

            return resultado == dv;

             */
            return true;
        }

    public static boolean validarCuentaBCP(String cuenta) {

        if(cuenta.trim().length()==0){
            return false;
    }
        /*
        if (cuenta == null || !cuenta.matches("\\d{10,14}")) {
            return false;
        }
*/
        // Prefijos válidos del BCP
        /*
        String prefijo = cuenta.substring(0, 3);

        switch (prefijo) {
            case "191": // Ahorros soles
            case "192": // Ahorros dólares
            case "193": // Ahorros otras monedas
            case "450": // Corriente soles
            case "451": // Corriente dólares
                return true;
            default:
                return false;
        }
        */

        return true;
    }


    public void EditaDatos(View view){
        Spinner cboDist = (Spinner)findViewById(R.id.cboDist);
        cboDist.setOnItemSelectedListener(this);

        HabilitaPantalla(true);
        bNuevoCliente=false;
    }

    public void HabilitaPantalla(Boolean b){

        EditText Texto = (EditText)findViewById(R.id.TxtApe);
        Texto.setEnabled(b);

        Texto = (EditText)findViewById(R.id.txtApeMaterno);
        Texto.setEnabled(b);

        boolean bCasado = false;
        if (spEstadoCiv.getSelectedItem() != null) {
            String sEC = spEstadoCiv.getSelectedItem().toString();
            bCasado = sEC.substring(sEC.length()-2).trim().compareTo("2")==0;
        }
        Texto = (EditText)findViewById(R.id.txtApeCasado);
        Texto.setEnabled(b && bCasado);

        Texto = (EditText)findViewById(R.id.TxtNom);
        Texto.setEnabled(b);

        Texto = (EditText)findViewById(R.id.TxtFecNac);
        Texto.setEnabled(b);

        Spinner spinner1 = (Spinner)findViewById(R.id.spEstadoCiv);
        spinner1.setEnabled(b);

        Texto = (EditText)findViewById(R.id.TxtDocCyg);
        Texto.setEnabled(b);

        spinner1 = (Spinner)findViewById(R.id.spGenero);
        spinner1.setEnabled(b);

        Texto = (EditText)findViewById(R.id.TxtMovil);
        Texto.setEnabled(b);

        Texto = (EditText)findViewById(R.id.TxtTelFijo);
        Texto.setEnabled(b);

        Texto = (EditText)findViewById(R.id.TxtDirDom);
        Texto.setEnabled(b);

        spinner1 = (Spinner)findViewById(R.id.cboDist);
        spinner1.setEnabled(b);

        spinner1 = (Spinner)findViewById(R.id.cboZona);
        spinner1.setEnabled(b);

        Texto = (EditText)findViewById(R.id.txtDep);
        Texto.setEnabled(b);

        Button Boton = (Button)findViewById(R.id.cmdAceptar);
        Boton.setEnabled(b);
        Boton = (Button)findViewById(R.id.cmdCancelar);
        Boton.setEnabled(b);

        Boton = (Button)findViewById(R.id.cmdEditar);
        Boton.setEnabled(!b);
        Boton = (Button)findViewById(R.id.cmdBuscar);
        Boton.setEnabled(!b);
        Boton = (Button)findViewById(R.id.cmdNuevo);
        Boton.setEnabled(!b);

        if (b){
            Spinner cboTempo;
            cboTempo = (Spinner)findViewById(R.id.cbodep);
            cboTempo.setOnItemSelectedListener(this);
            cboTempo = (Spinner)findViewById(R.id.cboprov);
            cboTempo.setOnItemSelectedListener(this);
            cboTempo = (Spinner)findViewById(R.id.cboDist);
            cboTempo.setOnItemSelectedListener(this);
            spTipoDoc.setOnItemSelectedListener(this);

        }

    }

    public void Cancelar(View view){
        LimpiaPantalla();
        bNuevoCliente=true;
        HabilitaPantalla(false);
    }
    public void NuevoCliente(View view){
        LimpiaPantalla();
        bNuevoCliente=true;
        HabilitaPantalla(true);
    }

    public void LimpiaPantalla(){

        EditText Texto = (EditText)findViewById(R.id.TxtApe);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.txtApeMaterno);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.txtApeCasado);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.txtRef);
        Texto.setText("");


        Texto = (EditText)findViewById(R.id.TxtDoc);
        Texto.setText("");


        Texto = (EditText)findViewById(R.id.TxtNom);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.TxtFecNac);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.TxtDocCyg);
        Texto.setText("");


        Texto = (EditText)findViewById(R.id.TxtMovil);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.TxtTelFijo);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.TxtDirDom);
        Texto.setText("");

        Texto = (EditText)findViewById(R.id.txtDep);
        Texto.setText("");

    }

    private void cargaTipoDocumento() {
        appDatabase = AppDatabas.getIntance( Persona.this );
        List<eCatalogocodigos> ListaDocumentos;
        ListaDocumentos = appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(2025,"2025");
        ArrTipoDoc = new ArrayList<>();
        Integer i;
        for (i=0; i<=ListaDocumentos.size()-1; i++){
            ArrTipoDoc.add(String.format("%1$-100s",ListaDocumentos.get(i).cDescripcion)+ListaDocumentos.get(i).cValor);
        }
        ArrayAdapter adapterTipoDoc = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, ArrTipoDoc);
        spTipoDoc.setAdapter( adapterTipoDoc );
        spTipoDocConyuge.setAdapter( adapterTipoDoc );
    }
}