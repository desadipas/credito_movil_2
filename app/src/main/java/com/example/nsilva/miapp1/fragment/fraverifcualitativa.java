package com.example.nsilva.miapp1.fragment;

import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.Constantes;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class fraverifcualitativa extends Fragment {
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    AppDatabas appDatabase;
    ClaseGlobal G;
    int nCodCred;
    List<eVerificacionCliente> oVerificacionCliente;
    List<eVerificacionClienteImagenes> oVerificacionClienteImagenes;
    String sDoc;

    Switch swcumpleantiguedad;
    Switch swpropietario;
    Switch swposeeempleados;
    Switch swrotulovisible;
    Switch swnegocioconinfraes;
    Switch swcuentaconpermiso;
    Switch swobsafluenciaclientes;
    Switch swubicacionfacil;
    Switch swbuenasreferenciaszona;
    Switch swbuenactitud;
    Switch swhorarioatencion;
    Switch swalquilacasa;
    Switch swdependientes;
    Button cmdresultado;
    Button cmdhorainicio;
    Button cmdhorafinal;
    Spinner cboniveldelicuencia;
    ArrayList<String> ListaNivelDel;

    EditText txtcuantosempleados;
    EditText txthorarioinicio;
    EditText txthorariofin;
    EditText txtcuantosdependientes;
    EditText txttiempoalquila;

    LinearLayout llycuantosempleados;
    LinearLayout llytiempoalquila;
    LinearLayout llycuantosdependientes;
    LinearLayout llyhorarioatencion;
    LinearLayout llyregistro;

    public int m_horaInicio;
    public int m_minutoInicio;
    public int m_horaFinal;
    public int m_minutoFinal;
    int nModoCSolicitud = 0;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public fraverifcualitativa() {
        // Required empty public constructor
    }

    public static fraverifcualitativa newInstance(String param1, String param2) {
        fraverifcualitativa fragment = new fraverifcualitativa();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            nCodCred = getArguments().getInt("ncodcred");
            sDoc = getArguments().getString("sdoc");
            G=(ClaseGlobal) getArguments().getSerializable("claseglobal");
            nModoCSolicitud = getArguments().getInt("nCSolicitud");
            oNegResp = (outNegocio) getArguments().getSerializable("oSolicitud");

            List<eVerificacionClienteImagenes> oListaImagenes;
            int i;
            if(oNegResp!=null) {
                appDatabase = AppDatabas.getIntance(getContext());

                clsVerificacionClienteImagenes oImagen;
                oListaImagenes = appDatabase.GetVerificacionClienteImagenesDAO().ListaVerifiacionClienteimagenesTodas(oNegResp.oBandejaVerificacion.get(0).nCodCred);
                if (oNegResp.oBandejaVerificacion != null) {
                    oNegResp.oBandejaVerificacion.get(0).oImagenes = new ArrayList<>();
                    for (i = 0; i <= oListaImagenes.size() - 1; i++) {
                        oImagen = new clsVerificacionClienteImagenes();
                        oImagen.cTipo = oListaImagenes.get(i).cTipo;
                        oImagen.iImagen = oListaImagenes.get(i).iImagen;
                        oImagen.nCodCred = oListaImagenes.get(i).nCodCred;
                        oImagen.nID = oListaImagenes.get(i).nID;

                        oNegResp.oBandejaVerificacion.get(0).oImagenes.add(oImagen);
                    }
                }

            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view;
        view = inflater.inflate(R.layout.fragment_fraverifcualitativa, container, false);
        swcumpleantiguedad = view.findViewById(R.id.swcumpleantiguedad);
        swpropietario = view.findViewById(R.id.swpropietario);
        swposeeempleados = view.findViewById(R.id.swposeeempleados);
        swrotulovisible = view.findViewById(R.id.swrotulovisible);
        swnegocioconinfraes = view.findViewById(R.id.swnegocioconinfraes);
        swcuentaconpermiso = view.findViewById(R.id.swcuentaconpermiso);
        swobsafluenciaclientes = view.findViewById(R.id.swobsafluenciaclientes);
        swubicacionfacil = view.findViewById(R.id.swubicacionfacil);
        swbuenasreferenciaszona = view.findViewById(R.id.swbuenasreferenciaszona);
        swbuenactitud = view.findViewById(R.id.swbuenactitud);
        swhorarioatencion = view.findViewById(R.id.swhorarioatencion);
        swalquilacasa = view.findViewById(R.id.swalquilacasa);
        swdependientes = view.findViewById(R.id.swdependientes);
        cmdresultado = view.findViewById(R.id.cmdregistrarverificacion);
        txtcuantosempleados = view.findViewById(R.id.txtcuantosempleados);
        txthorarioinicio = view.findViewById(R.id.txthorarioinicio);
        txthorariofin = view.findViewById(R.id.txthorariofin);
        txtcuantosdependientes = view.findViewById(R.id.txtcuantosdependientes);
        txttiempoalquila = view.findViewById(R.id.txttiempoalquila);
        cmdhorainicio = view.findViewById(R.id.cmdhorainicio);
        cmdhorafinal = view.findViewById(R.id.cmdhorafinal);
        cboniveldelicuencia = view.findViewById(R.id.cboniveldelicuencia);
        llyregistro = view.findViewById(R.id.llyregistro);
        CargaNivel(view);

        llycuantosempleados = view.findViewById(R.id.llycuantosempleados);
        llytiempoalquila = view.findViewById(R.id.llytiempoalquila);
        llycuantosdependientes = view.findViewById(R.id.llycuantosdependientes);
        llyhorarioatencion = view.findViewById(R.id.llyhorarioatencion);

        swposeeempleados.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if( isChecked ){
                    llycuantosempleados.setVisibility(View.VISIBLE);
                    txtcuantosempleados.requestFocus();
                }
                else {
                    llycuantosempleados.setVisibility(View.GONE);
                }
            }
        });

        swhorarioatencion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if( isChecked ){
                    llyhorarioatencion.setVisibility(View.VISIBLE);
                }
                else {
                    llyhorarioatencion.setVisibility(View.GONE);
                }
            }
        });

        swalquilacasa.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if( isChecked ){
                    llytiempoalquila.setVisibility(View.VISIBLE);
                    txttiempoalquila.requestFocus();
                }
                else {
                    llytiempoalquila.setVisibility(View.GONE);
                }
            }
        });

        swdependientes.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if( isChecked ){
                    llycuantosdependientes.setVisibility(View.VISIBLE);
                    txtcuantosdependientes.requestFocus();
                }
                else {
                    llycuantosdependientes.setVisibility(View.GONE);
                }
            }
        });

        cmdhorainicio.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                TimePickerDialog picker = new TimePickerDialog( getContext(), new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute ) {
                        txthorarioinicio.setText( hourOfDay + ":" + minute );
                        m_horaInicio = hourOfDay;
                        m_minutoInicio = minute;
                        txthorariofin.setText( "" );
                    }
                }, m_horaInicio, m_minutoInicio, false );
                picker.show();

            }
        });

        cmdhorafinal.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if ( txthorarioinicio.getText().toString().trim().equals("") ){
                    showAlerta("Debe Ingresar la Hora de Inicio.");
                    return;
                }

                //Hora minima 5:59 A.M
                Calendar dateTimeMin=Calendar.getInstance();
                dateTimeMin.set(Calendar.HOUR_OF_DAY,m_horaInicio);
                dateTimeMin.set(Calendar.MINUTE,m_minutoInicio);

                TimePickerDialog picker = new TimePickerDialog( getContext(), new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute ) {

                        txthorariofin.setText( hourOfDay + ":" + minute );
                        m_horaFinal = hourOfDay;
                        m_minutoFinal = minute;
                    }
                },  dateTimeMin.get(Calendar.HOUR_OF_DAY),dateTimeMin.get(Calendar.MINUTE)+5, false );
                picker.show();
/*
                TimePickerDialog.OnTimeSetListener timePickerListener = new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hour, int minute) {
                        txthorariofin.setText( hour + ":" + minute );
                        m_horaFinal = hour;
                        m_minutoFinal = minute;
                    }
                };
                Calendar c = Calendar.getInstance();
                final TimePickerDialog timePickerDialog = new TimePickerDialog( getContext(),timePickerListener,
                        c.get(Calendar.HOUR_OF_DAY),c.get(Calendar.MINUTE)+5,false);
                timePickerDialog.show();
                */

            }
        });

        cmdresultado.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //BotonRegistro();
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Registrar la Verificación, Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                return;

                            }
                        })
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                BotonRegistro();
                                return;

                            }
                        })
                        .show();

            }
        });

        RecuperaEvaluacion();
        return view;
    }

    private void BotonRegistro() {
        if(!ValidaDatos()){
            return;
        }

        eVerificacionCliente oVerificacionClienteItem;
        oVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
        oVerificacionClienteItem=oVerificacionCliente.get(0);
        oVerificacionClienteItem.nCodCred=nCodCred;

        oVerificacionClienteItem.nCumpleConAntNeg = getValorSwitch(swcumpleantiguedad);
        oVerificacionClienteItem.nPropietario = getValorSwitch( swpropietario );
        oVerificacionClienteItem.nPoseeEmpleados = getValorSwitch(swposeeempleados);
        oVerificacionClienteItem.nNroEmpleados = swposeeempleados.isChecked() ? Integer.valueOf( txtcuantosempleados.getEditableText().toString().trim() ) : 0;
        oVerificacionClienteItem.nRotuloVisible = getValorSwitch(swrotulovisible);
        oVerificacionClienteItem.nCuentaNegoInfra = getValorSwitch(swnegocioconinfraes);
        oVerificacionClienteItem.nCuentaPermiOpe = getValorSwitch(swcuentaconpermiso);
        oVerificacionClienteItem.nObservaAfluCli = getValorSwitch(swobsafluenciaclientes);
        oVerificacionClienteItem.nUbicaFacilAcceso = getValorSwitch(swubicacionfacil);
        oVerificacionClienteItem.nBuenaRefeZona = getValorSwitch(swbuenasreferenciaszona);
        oVerificacionClienteItem.nTieneBuenaActit = getValorSwitch(swbuenactitud);
        oVerificacionClienteItem.nTieneHoraAtencion = getValorSwitch(swhorarioatencion);
        oVerificacionClienteItem.cHoraInicio = swhorarioatencion.isChecked() ? txthorarioinicio.getEditableText().toString().trim() : "";
        oVerificacionClienteItem.cHoraFinal = swhorarioatencion.isChecked() ? txthorariofin.getEditableText().toString().trim() : "";
        oVerificacionClienteItem.nAquilaCasa = getValorSwitch(swalquilacasa);
        oVerificacionClienteItem.nTiempoAquila = swalquilacasa.isChecked() ? Integer.valueOf( txttiempoalquila.getEditableText().toString().trim() ) : 0;
        oVerificacionClienteItem.nDependientes = getValorSwitch(swdependientes);
        oVerificacionClienteItem.nNroDependientes = swdependientes.isChecked() ? Integer.valueOf( txtcuantosdependientes.getEditableText().toString().trim() ) : 0;
        oVerificacionClienteItem.nVerifCualitativa = 1;
        oVerificacionClienteItem.nNivelDelincuencia = Integer.parseInt(cboniveldelicuencia.getSelectedItem().toString().substring(cboniveldelicuencia.getSelectedItem().toString().length()-12).trim());
        appDatabase.GetVerificacionClienteDAO().update(oVerificacionClienteItem);
        cmdresultado.setText("Ya se Verificó");
        cmdresultado.setEnabled(false);
        habilitarControles(false);
    }

    private void showAlerta(String mensaje){
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder.setMessage(mensaje)
                .setTitle("Atención!!")
                .setCancelable(false)
                .setNeutralButton("Aceptar",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        });
        androidx.appcompat.app.AlertDialog alert = builder.create();
        alert.show();
    }

    private boolean ValidaDatos(){
        if( swposeeempleados.isChecked() ){
            if ( !txtcuantosempleados.getEditableText().toString().trim().equals("") ) {
                if ( Integer.valueOf( txtcuantosempleados.getText().toString().trim() ) <= 0 ){
                    showAlerta("Ingresar el Número de Empleados.");
                    txtcuantosempleados.requestFocus();
                    return false;
                }
            }
            else{
                showAlerta("Ingresar el Número de Empleados.");
                return false;
            }
        }
        if( swhorarioatencion.isChecked() ){
            if ( txthorarioinicio.getText().toString().trim().equals( "" ) || txthorariofin.getText().toString().trim().equals( "" ) ){
                showAlerta("Ingresar el Horario Correcto.");
                return false;
            }
        }
        if( swalquilacasa.isChecked() ){
            if ( !txttiempoalquila.getEditableText().toString().trim().equals("") ) {
                if ( Integer.valueOf( txttiempoalquila.getText().toString().trim() ) <= 0 ){
                    showAlerta("Ingresar el Numero de tiempo.");
                    txttiempoalquila.requestFocus();
                    return false;
                }
            }
            else{
                showAlerta("Ingresar el Numero de tiempo.");
                txttiempoalquila.requestFocus();
                return false;
            }
        }
        if( swdependientes.isChecked() ){
            if ( !txtcuantosdependientes.getEditableText().toString().trim().equals("") ) {
                if ( Integer.valueOf( txtcuantosdependientes.getText().toString().trim() ) <= 0 ){
                    showAlerta("Ingresar el Numero de Dependientes.");
                    txtcuantosdependientes.requestFocus();
                    return false;
                }
            }
            else{
                showAlerta("Ingresar el Numero de Dependientes.");
                txtcuantosdependientes.requestFocus();
                return false;
            }
        }
        if ( (int) cboniveldelicuencia.getSelectedItemId() == 0 ){
            showAlerta("Ingresar Nivel de Delincuencia.");
            cboniveldelicuencia.requestFocus();
            return false;
        }
        return true;
    }

    private int getValorSwitch( Switch sw ){
        return sw.isChecked() ? 1 : 0;
    }

    private void RecuperaEvaluacion(){
        appDatabase = AppDatabas.getIntance(getContext());
        if( nModoCSolicitud == 1 ){
            llyregistro.setVisibility(View.GONE);
            swcumpleantiguedad.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nCumpleConAntNeg ) );
            swpropietario.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nEsPropietario ) );
            swposeeempleados.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nPoseeEmpleados ) );
            swrotulovisible.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nTieneRotuloVisible ) );
            swnegocioconinfraes.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nNegoCuentaInfra ) );
            swcuentaconpermiso.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nCuentaPermiOpe ) );
            swobsafluenciaclientes.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nObservaAfluCli ) );
            swbuenasreferenciaszona.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nTieneBuenaRefeZona ) );
            swbuenactitud.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nTieneProspBuenaActi ) );
            swhorarioatencion.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nTieneHoraAtencion ) );
            swalquilacasa.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nAquilaCasa ) );
            swdependientes.setChecked( getChecked( oNegResp.oBandejaVerificacion.get(0).nTieneDependientes ) );
            txtcuantosempleados.setText( String.valueOf( oNegResp.oBandejaVerificacion.get(0).nNroEmpleados) );
            txttiempoalquila.setText( String.valueOf(oNegResp.oBandejaVerificacion.get(0).nTiempoAquila) );
            txthorarioinicio.setText( oNegResp.oBandejaVerificacion.get(0).cHoraInicio );
            txthorariofin.setText( oNegResp.oBandejaVerificacion.get(0).cHoraFinal );
            txtcuantosdependientes.setText(  String.valueOf( oNegResp.oBandejaVerificacion.get(0).nNroDependientes ) );
            cboniveldelicuencia.setSelection( oNegResp.oBandejaVerificacion.get(0).nNivelDelincuencia );
            habilitarControles(false);
        }
        else {
            oVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);

            if( oVerificacionCliente.get(0).nVerifCualitativa!=0 ){
                cmdresultado.setText("Ya se Verifició");
                swcumpleantiguedad.setChecked( getChecked( oVerificacionCliente.get(0).nCumpleConAntNeg ) );
                swpropietario.setChecked( getChecked( oVerificacionCliente.get(0).nPropietario ) );
                swposeeempleados.setChecked( getChecked( oVerificacionCliente.get(0).nPoseeEmpleados ) );
                swrotulovisible.setChecked( getChecked( oVerificacionCliente.get(0).nRotuloVisible ) );
                swnegocioconinfraes.setChecked( getChecked( oVerificacionCliente.get(0).nCuentaNegoInfra ) );
                swcuentaconpermiso.setChecked( getChecked( oVerificacionCliente.get(0).nCuentaPermiOpe ) );
                swobsafluenciaclientes.setChecked( getChecked( oVerificacionCliente.get(0).nObservaAfluCli ) );
                swbuenasreferenciaszona.setChecked( getChecked( oVerificacionCliente.get(0).nBuenaRefeZona ) );
                swbuenactitud.setChecked( getChecked( oVerificacionCliente.get(0).nTieneBuenaActit ) );
                swhorarioatencion.setChecked( getChecked( oVerificacionCliente.get(0).nTieneHoraAtencion ) );
                swalquilacasa.setChecked( getChecked( oVerificacionCliente.get(0).nAquilaCasa ) );
                swdependientes.setChecked( getChecked( oVerificacionCliente.get(0).nDependientes ) );
                txtcuantosempleados.setText( String.valueOf( oVerificacionCliente.get(0).nNroEmpleados) );
                txttiempoalquila.setText( String.valueOf(oVerificacionCliente.get(0).nTiempoAquila) );
                txthorarioinicio.setText( oVerificacionCliente.get(0).cHoraInicio );
                txthorariofin.setText( oVerificacionCliente.get(0).cHoraFinal );
                txtcuantosdependientes.setText(  String.valueOf(oVerificacionCliente.get(0).nNroDependientes ) );
                cboniveldelicuencia.setSelection( oVerificacionCliente.get(0).nNivelDelincuencia );
                habilitarControles(false);
            }
        }
    }

    private boolean getChecked( int valor ){
        return valor == 1 ? true : false;
    }

    private void habilitarControles(boolean bHab) {
        swcumpleantiguedad.setEnabled(bHab);
        swpropietario.setEnabled(bHab);
        swposeeempleados.setEnabled(bHab);
        swrotulovisible.setEnabled(bHab);
        swnegocioconinfraes.setEnabled(bHab);
        swcuentaconpermiso.setEnabled(bHab);
        swobsafluenciaclientes.setEnabled(bHab);
        swubicacionfacil.setEnabled(bHab);
        swbuenasreferenciaszona.setEnabled(bHab);
        swbuenactitud.setEnabled(bHab);
        swhorarioatencion.setEnabled(bHab);
        swalquilacasa.setEnabled(bHab);
        swdependientes.setEnabled(bHab);
        cmdresultado.setEnabled(bHab);
        cmdhorainicio.setEnabled(bHab);
        cmdhorafinal.setEnabled(bHab);
        txtcuantosempleados.setEnabled(bHab);
        txthorarioinicio.setEnabled(bHab);
        txthorariofin.setEnabled(bHab);
        txtcuantosdependientes.setEnabled(bHab);
        txttiempoalquila.setEnabled(bHab);
        cboniveldelicuencia.setEnabled(bHab);
    }

    public void CargaNivel( View view ){ // mdipas 2024
        appDatabase = AppDatabas.getIntance(getContext());
        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(Constantes.CATALOGO_NIVEL_DELINCUENCIA,String.valueOf( Constantes.CATALOGO_NIVEL_DELINCUENCIA ));
        ListaNivelDel=new ArrayList<>();
        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){
            ListaNivelDel.add(String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }
        //cboniveldelicuencia = view.findViewById(R.id.cbodestino);
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item,ListaNivelDel );
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        cboniveldelicuencia.setAdapter(dataAdapter);
    }

    @Override
    public void onStart() {
        super.onStart();
        RecuperaEvaluacion();
    }
}
