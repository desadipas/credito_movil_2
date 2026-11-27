package com.example.nsilva.miapp1;

import android.content.Context;
import android.os.StrictMode;
import android.util.Log;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.ParseException;

/**
 * Created by nsilva on 14/11/2017.
 */

@SuppressWarnings("serial")
public class ClaseGlobal implements Serializable {


    //NUBE
    //public final String sURL = "http://creditomovil.eastus.cloudapp.azure.com:9095/WebService.asmx";

    //Nube Produccion
    public final String sURL = "http://168.62.168.175:9095/WebService.asmx";
    //Actual
    //Antes 8085
    //public final String sURLApi="http://20.102.119.245:9090/api/";
    // LOcal HP RED
    //public final String sURLApi="http://192.168.68.59/FastCredWebAPI/api/";
    //public final String sURLApi="http://192.168.18.227:2000/api/";
    // Publico Desarrollo
    public final String sURLApi="http://192.168.56.1:2000/api/";

    // PRODUCCION
    //Anterior 8787
    //public final String sURLApi="http://168.62.168.175:8088/api/";

    //PRUEBAS LOCALES
    //public final String sURLApi="http://192.168.68.50/FastCredWebAPI/api/";



    public Double pi=3.1415926535897931;
    public Double Igv=0.18;

    public String sUser;
    public String sClave;
    public String sTipoTarifario;
    public String sIMEI;
    public String sCodAge;
    public String sRol;
    public Double nMontoLimiteCob;
    public int nHoraIni;
    public int nHoraFin;
    public int nCierre;
    public int nOffLine=0;




    public String GetURL() {
        return sURL;
    }

    public String GetTarifario() {
        return sTipoTarifario;
    }

    public void SetTarifario(String psTipoTarifario) {

        sTipoTarifario = psTipoTarifario;
    }


    public String GetUser() {
        return sUser;
    }

    public void SetUser(String psUser) {

        sUser = psUser;
    }

    public String GetClave() {
        return sClave;
    }

    public void SetClave(String psClave) {

        sClave = psClave;
    }

    public String ValidaUsuario_2(String psRol) {

        final String Metodo = "ValidaUsuario";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/ValidaUsuario";

        String url = GetURL();

        try {

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodUsu", GetUser()); // Paso parametros al WS
            request.addProperty("psClave", GetClave()); // Paso parametros al WS
            request.addProperty("psRol", psRol); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            if (obj1.getProperty(0).toString().trim().compareTo("1")==0) {
                return  "1";
            }
            else{

                return obj1.getProperty(1).toString();
            }

        } catch (Exception e) {
            return "Error Volver a Intentar";

        }


    }

    public String ValidaUsuarioOffLine(String psRol, Context pcontext){

        String V;
        V="";
                    sUser=sUser.toUpperCase();
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(pcontext);
                    if (appDatabase.GetUsuariorolesDAO().NumRolExiste(sUser,psRol)>=1){
                        V="1";
                    } else{
                        V="No tiene Rol Asignado para esta opcion";
                    }

                    return V;

    }

    public void RecuperaDatos(){

        final String Metodo = "RecuperaDatosUsuarios";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaDatosUsuarios";

        String url = GetURL();

        try {

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodUsu", GetUser()); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            SetTarifario( obj1.getProperty(0).toString().trim());
            sIMEI= obj1.getProperty(1).toString().trim();
            sCodAge= obj1.getProperty(2).toString().trim();
            sRol= obj1.getProperty(3).toString().trim();

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());

        }


    }

    public void ActualizaIMEI_2(String psImei){

        final String Metodo = "ActualizaIMEI";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/ActualizaIMEI";

        String url = GetURL();

        try {

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psUser", GetUser()); // Paso parametros al WS
            request.addProperty("psIMEI", psImei); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());

        }


    }

    private Double deg2rad( Double Deg){

        Double R;

        R=Deg*pi/180.00;

        return R;
    }
    private Double acos( Double rad){

        Double R;
        R=0.0;

        if (Math.abs(rad)!=1){
            R=pi/2-Math.atan(rad/Math.sqrt(1 - rad * rad));

        }else{
            if(rad==-1){
                R=pi;
            }else{

            }
        }
        return R;
    }

    public Double rad2deg(Double Rad){

        Double R;
        R=0.0;

        R=Rad * 180 / pi;

        return R;
    }

    public Double Distancia(Double Lat1, Double Long1,Double Lat2, Double Long2){
        Double D;
        Double theta;

        D=0.0;

        theta=Long1-Long2;
        D=Math.sin(deg2rad(Lat1))*Math.sin(deg2rad(Lat2))+Math.cos(deg2rad(Lat1))*Math.cos(deg2rad(Lat2))*Math.cos(deg2rad(theta));
        D=acos(D);
        D=rad2deg(D);
        D=D* 60 * 1.1515;
        //D=D* 1.609344;
        D=D* 1.884;

        return  D;
    }

    public Double CuotaPeriodoFijo(Double pTasaComp, Double pTasaComision,
                                   Double pnTasaSeguro,
                                   Double pnCuotas, Double vMonto, int pnPlazoParam ){

        Double nResp;
        Double nTasaTmp;
        Double nTasaComiTmp;
        Double Pot1;
        Double pnPlazo;

        pnPlazo=Double.valueOf( pnPlazoParam);

        nResp=0.0;
        nTasaTmp= Math.pow((1+(pTasaComp/100.00)),(pnPlazo / 30))-1;
        if(pnPlazo==7.00){
            nTasaTmp = nTasaTmp * 1.18;
        }
        nTasaComiTmp= Math.pow((1+(pTasaComision/100.00)),(pnPlazo / 30))-1;
        nTasaTmp = nTasaTmp + nTasaComiTmp;
        nTasaTmp=nTasaTmp * (1 + (pnTasaSeguro / 100));

        //Obtengo la cuota de pago
        Pot1=Math.pow((1 + nTasaTmp) , pnCuotas);
        nResp=((Pot1 * nTasaTmp) / (Pot1 - 1)) * vMonto;
        return nResp;
    }

    public Double MontoCuota_2(Double pnPrestamo, int pnCuotas, Double pnTasa, int pnTipoPlazo, String psTipoTarifario, int nProd, int pnPlazo) {
        Double pnTasaNeta;
        Double nCuotaNeta;
        Double nGastoFijo;
        Double nPlazoCuotas;

        Double nResp;
        nResp=0.0;
        pnTasaNeta=2.98;
        nCuotaNeta=0.0;
        nGastoFijo=0.0;

        if (nProd==3){
            nPlazoCuotas=Double.valueOf(pnCuotas)/ 30.00;
            nResp = CuotaPeriodoFijo(pnTasa * 1.18, 0.0, 0.0, nPlazoCuotas, pnPrestamo, 30) / 30;
            nCuotaNeta = CuotaPeriodoFijo((pnTasaNeta * 1.18), 0.0, 0.0, nPlazoCuotas, pnPrestamo, 30) / 30;
            nGastoFijo = nResp - nCuotaNeta;
            //nGastoFijo = Math.ceil((nGastoFijo / 1.18));
            nGastoFijo = nGastoFijo / 1.18;
            nResp = nCuotaNeta + nGastoFijo + (nGastoFijo * 0.18);

        }else {

            nResp = CuotaPeriodoFijo((pnTasa * 1.18), 0.0, 0.0, 1.00, pnPrestamo, pnPlazo);
        }


        return  nResp;
    }

    public static boolean isNumeric(String str)
    {

        DecimalFormat D;
        D=new DecimalFormat("###,###,###.00");
        try {
            double d = D.parse(str).doubleValue();
        } catch (ParseException e) {
            return  false;
        }

        return true;
    }

    public final static String IP_EXPERIAN = "https://api.experian.com.pe";
    public final static String Content = "application/json";
    public final static String Client_id = "V63yUUOrxLtkGVFwNfq1ylXCstbGbnP3";
    public final static String Client_secret = "RC2LmnVMelpuiHlG";
    public final static String usernameToken = "napoleon_silva@hotmail.com";
    public final static String passwordToken = "@189*Cmovil";
    public final static String Gx_Key = "0D910906E0E5AC631B82977E1C54F087";
    public final static String Gx_usuario = "20602421806";

}

