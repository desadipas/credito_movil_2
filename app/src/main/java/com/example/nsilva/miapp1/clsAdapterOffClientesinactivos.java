package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.eClientesInactivos;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class clsAdapterOffClientesinactivos  extends RecyclerView.Adapter<clsAdapterOffClientesinactivos.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;
    SimpleDateFormat df;
    Double nLatitud;
    Double nLongitud;
    float nLatNeg;
    float nLongNeg;
    Double  nLatNeg_2;
    Double nLongNeg_2;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;
    int p;

    private static List<eClientesInactivos> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblcliente;
        TextView lbldoc;
        TextView lblcelu;
        TextView lblfijo;
        TextView lblnegocio;
        //TextView lbldomicilio;
        TextView lblfecancel;
        TextView lblprestamo;
        Button cmdiraneg;
        //Button cmdiradom;
        Button cmdregistrarprestamo;
        Button cmdconsulta;
        ImageButton cmdeliminar;

        public ViewHolder(View v) {
            super(v);
            lblcliente = (TextView) v.findViewById(R.id.lblcliente );
            lbldoc = (TextView) v.findViewById(R.id.lbldoc);
            lblcelu = (TextView) v.findViewById(R.id.lblcelu);
            lblfijo= (TextView) v.findViewById(R.id.lblfijo);
            lblnegocio = (TextView) v.findViewById(R.id.lblnegocio);
            //lbldomicilio = (TextView) v.findViewById(R.id.lbldomicilio);
            lblfecancel= (TextView) v.findViewById(R.id.lblfecancel);
            lblprestamo= (TextView) v.findViewById(R.id.lblprestamo);
            cmdiraneg=(Button) v.findViewById(R.id.cmdiraneg);
            //cmdiradom=(Button) v.findViewById(R.id.cmdiradom);
            cmdregistrarprestamo=(Button) v.findViewById(R.id.cmdregistrarprestamo);
            cmdeliminar=(ImageButton) v.findViewById(R.id.cmdeliminar);
            cmdconsulta=(Button) v.findViewById(R.id.cmdconsulta);
        }

    }


    public clsAdapterOffClientesinactivos(List<eClientesInactivos> results, Double pnLatitud, Double pnLongitud, ClaseGlobal pGlob, Context pcontext) {

        searchArrayList = results;
        nLatitud=pnLatitud;
        nLongitud=pnLongitud;
        G=pGlob;
        context=pcontext;

    }

    public void LlamaConsulta(String sDoc){
        Intent intent = new Intent(context, consultacliente.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDoc", sDoc);

        context.startActivity(intent);
    }

    @Override
    public clsAdapterOffClientesinactivos.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytclientesinactivos, parent, false);
        context=v.getContext();
        clsAdapterOffClientesinactivos.ViewHolder viewHolder = new clsAdapterOffClientesinactivos.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterOffClientesinactivos.ViewHolder holder, final int position) {
        df = new SimpleDateFormat("dd/MM/yyyy");

        Double Distancia;

        holder.lblcliente.setText(searchArrayList.get(position).cCliente);
        holder.lbldoc.setText("DNI: " + searchArrayList.get(position).cDoc);
        holder.lblcelu.setText("CELULAR 1: " + searchArrayList.get(position).cMovil1);
        holder.lblfijo.setText("FIJO : " + searchArrayList.get(position).cTelfijo);
        holder.lblnegocio.setText("NEGOCIO: " + searchArrayList.get(position).cDirecNegocio);
        //holder.lbldomicilio.setText("DOMICILIO: " + searchArrayList.get(position).cDirecDom);
        holder.lblfecancel.setText("CANCELACION: " + df.format(searchArrayList.get(position).dUltFechaCancel));
        holder.lblprestamo.setText("PRESTAMO: " + String.valueOf(searchArrayList.get(position).nMontoUltPrestamo));


        nLatNeg_2=searchArrayList.get(position).nLatNeg;
        nLongNeg_2=searchArrayList.get(position).nLonNeg;

        Distancia=G.Distancia(nLatitud, nLongitud, nLatNeg_2,nLongNeg_2);
        DecimalFormat df = new DecimalFormat("#.##");

        holder.cmdiraneg.setText("Ir a Negocio A:" + df.format(Distancia) + " KM");

        holder.cmdiraneg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                nLatNeg_2=searchArrayList.get(position).nLatNeg;
                nLongNeg_2=searchArrayList.get(position).nLonNeg;


                LlamaRuta(nLatNeg_2,nLongNeg_2);



            }
        });

        holder.cmdeliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                p=position;

                AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Eliminar al Cliente " + searchArrayList.get(position).cCliente  + ", Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                EliminaCliente(p);

                            }
                        })
                        .setNegativeButton("No", null)						//Do nothing on no
                        .show();


            }
        });



        holder.cmdregistrarprestamo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                int i;
                i=position;

                Intent intent = new Intent(context, solcredpyme.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("sProd", "3");
                intent.putExtra("vDoc", searchArrayList.get(position).cDoc);

                context.startActivity(intent);



            }
        });

        holder.cmdconsulta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                LlamaConsulta(searchArrayList.get(position).cDoc);


            }
        });


    }


    public void EliminaCliente(int position){


        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=34;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.cDoc=searchArrayList.get(position).cDoc;

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                searchArrayList.remove(p);
                notifyItemRemoved(p);



            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (t instanceof IOException){
                    Toast.makeText(context,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(context,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(context,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

    public void LlamaRuta(Double pnLatitud, Double pnLongitud){
        String sLatitudAct;
        String sLongitudAct;
        String sLatitud;
        String sLongitud;

        sLatitudAct=Double.toString(nLatitud);
        sLongitudAct=Double.toString(nLongitud);

        sLatitud=Double.toString(pnLatitud);
        sLongitud=Double.toString(pnLongitud);


        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        context.startActivity(intent);

    }




}
