package com.example.nsilva.miapp1;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;
import com.example.nsilva.miapp1.entidad.eSolicitud;
import com.example.nsilva.miapp1.entidad.eVerificacion;

import java.text.SimpleDateFormat;
import java.util.List;

public class clsAdapterOffListaSolicitudesSalidas extends RecyclerView.Adapter<clsAdapterOffListaSolicitudesSalidas.ViewHolder> {
    AppDatabas appDatabase;

    Context context;
    SimpleDateFormat df;
    ClaseGlobal G;
    private static List<eSolicitud> searchArrayList;
    private static List<eVerificacion> searchArrayList_verif;
    private static List<eCreditosXDesemb> searchArrayList_Desem;
    public Boolean bEnviados=false;

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView lbldni;
        TextView lblcliente;
        TextView lblPrestamo;
        TextView lblcuotas;
        TextView lblproducto;
        TextView lblresultado;
        Button cmdactualizar;
        ImageButton cmdeliminar;

        public ViewHolder(View v) {
            super(v);
            lbldni = (TextView) v.findViewById(R.id.lbldni);
            lblcliente = (TextView) v.findViewById(R.id.lblcliente);
            lblPrestamo = (TextView) v.findViewById(R.id.lblPrestamo);
            lblcuotas = (TextView) v.findViewById(R.id.lblcuotas);
            lblproducto = (TextView) v.findViewById(R.id.lblproducto);
            lblresultado = (TextView) v.findViewById(R.id.lblresultado);
            cmdactualizar= (Button) v.findViewById(R.id.cmdactualizar);
            cmdeliminar= (ImageButton) v.findViewById(R.id.cmdeliminar);

        }

    }


    public clsAdapterOffListaSolicitudesSalidas(List<eSolicitud> results, Context pcontext, ClaseGlobal pG,boolean pbEnviados,List<eVerificacion> results2,List<eCreditosXDesemb> results3) {

        searchArrayList_Desem = results3;
        context=pcontext;
        G=pG;
        bEnviados=pbEnviados;
    }


    public clsAdapterOffListaSolicitudesSalidas(List<eSolicitud> results, Context pcontext, ClaseGlobal pG,boolean pbEnviados,List<eVerificacion> results2) {

        searchArrayList_verif = results2;
        context=pcontext;
        G=pG;
        bEnviados=pbEnviados;
    }

    public clsAdapterOffListaSolicitudesSalidas(List<eSolicitud> results, Context pcontext, ClaseGlobal pG) {

        searchArrayList = results;
        context=pcontext;
        G=pG;
    }

    public clsAdapterOffListaSolicitudesSalidas(List<eSolicitud> results, Context pcontext, ClaseGlobal pG, boolean pbEnviados) {

        searchArrayList = results;
        context=pcontext;
        G=pG;
        bEnviados=pbEnviados;
    }

    @Override
    public clsAdapterOffListaSolicitudesSalidas.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytsolicitudenvio, parent, false);
        context = v.getContext();
        clsAdapterOffListaSolicitudesSalidas.ViewHolder viewHolder = new clsAdapterOffListaSolicitudesSalidas.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterOffListaSolicitudesSalidas.ViewHolder holder, final int position) {

        if (searchArrayList_Desem!=null){

            df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            holder.lbldni.setText("DNI : " + searchArrayList_Desem.get(position).cDoc);
            holder.lblcliente.setText(searchArrayList_Desem.get(position).Cliente);
            holder.lblPrestamo.setText("Prestamo: " + String.valueOf(searchArrayList_Desem.get(position).nPrestamo));
            holder.lblcuotas.setText("Cuotas: " + String.valueOf(searchArrayList_Desem.get(position).nCuotas)) ;
            holder.lblproducto.setText("");
            holder.lblresultado.setText("Resultado: " + String.valueOf(searchArrayList_Desem.get(position).cResultado));
            if (bEnviados) {
                holder.cmdeliminar.setEnabled(false);
            }
            holder.cmdactualizar.setEnabled(false);


            //cmdactualizar
            holder.cmdeliminar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    int i;
                    i = position;

                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder
                            .setTitle("Atencion!!!")
                            .setMessage("Se va a Anular el Desembolso, Desea Continuar?")
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    //Yes button clicked, do something
                                    String cDoc;

                                    cDoc = searchArrayList_Desem.get(position).cDoc;

                                    appDatabase = AppDatabas.getIntance(context);
                                    appDatabase.GetCreditosXDesembDAO().AnulaSolicitud(cDoc);

                                    searchArrayList_Desem.remove(position);
                                    notifyItemRemoved(position);

                                }
                            })
                            .setNegativeButton("NO", null)                        //Do nothing on no
                            .show();

                }
            });




        }



        if (searchArrayList_verif!=null){

            df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            holder.lbldni.setText("DNI : " + searchArrayList_verif.get(position).cDoc);
            holder.lblcliente.setText(searchArrayList_verif.get(position).cCliente);
            holder.lblPrestamo.setText("Prestamo: " + String.valueOf(searchArrayList_verif.get(position).nPrestamo));
            holder.lblcuotas.setText("") ;
            holder.lblproducto.setText("");
            holder.lblresultado.setText("Resultado: " + String.valueOf(searchArrayList_verif.get(position).cResultado));
            if (bEnviados) {
                holder.cmdeliminar.setEnabled(false);
            }
            holder.cmdactualizar.setEnabled(false);


            //cmdactualizar
            holder.cmdeliminar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    int i;
                    i = position;

                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder
                            .setTitle("Atencion!!!")
                            .setMessage("Se va a Anular la Verificacion, Desea Continuar?")
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    //Yes button clicked, do something
                                    String cDoc;

                                    cDoc = searchArrayList_verif.get(position).cDoc;

                                    appDatabase = AppDatabas.getIntance(context);
                                    appDatabase.GetVerificacionDAO().AnulaSolicitud(cDoc);
                                    appDatabase.GetVerificacionFotosDAO().EliminaFotosVerif(cDoc);

                                    searchArrayList_verif.remove(position);
                                    notifyItemRemoved(position);

                                }
                            })
                            .setNegativeButton("NO", null)                        //Do nothing on no
                            .show();

                }
            });




        }
        if (searchArrayList!=null) {

            df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            holder.lbldni.setText("DNI : " + searchArrayList.get(position).cDoc);
            holder.lblcliente.setText(searchArrayList.get(position).cCliente);
            holder.lblPrestamo.setText("Prestamo: " + String.valueOf(searchArrayList.get(position).nPrestamo));
            holder.lblcuotas.setText("Cuotas: " + String.valueOf(searchArrayList.get(position).nNumCuotas));
            holder.lblproducto.setText("Producto: " + String.valueOf(searchArrayList.get(position).cNomProd));
            holder.lblresultado.setText("Resultado: " + String.valueOf(searchArrayList.get(position).cResultado));
            if (bEnviados) {
                holder.cmdactualizar.setEnabled(false);
                holder.cmdeliminar.setEnabled(false);
            }

            //cmdactualizar
            holder.cmdeliminar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    int i;
                    i = position;

                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder
                            .setTitle("Atencion!!!")
                            .setMessage("Se va a Anular la Solicitud del Cliente, Desea Continuar?")
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    //Yes button clicked, do something
                                    String cDoc;

                                    cDoc = searchArrayList.get(position).cDoc;

                                    appDatabase = AppDatabas.getIntance(context);
                                    appDatabase.GetSolicitudDAO().AnulaSolicitud(cDoc);
                                    searchArrayList.remove(position);
                                    notifyItemRemoved(position);

                                }
                            })
                            .setNegativeButton("NO", null)                        //Do nothing on no
                            .show();

                }
            });


            holder.cmdactualizar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    int i;
                    i = position;

                    if (searchArrayList.get(position).nProd == 3) {
                        Intent intent = new Intent(context, solcredpyme.class);
                        intent.putExtra("DatosGloables", G);
                        intent.putExtra("sProd", String.valueOf(searchArrayList.get(position).nProd));
                        intent.putExtra("vDoc", searchArrayList.get(position).cDoc);

                        context.startActivity(intent);
                    }
                    if (searchArrayList.get(position).nProd == 4) {
                        Intent intent = new Intent(context, SolCred.class);
                        intent.putExtra("DatosGloables", G);
                        intent.putExtra("sProd", String.valueOf(searchArrayList.get(position).nProd));
                        intent.putExtra("vDoc", searchArrayList.get(position).cDoc);

                        context.startActivity(intent);
                    }
                    if (searchArrayList.get(position).nProd == 5) {
                        Intent intent = new Intent(context, solicitudempenio.class);
                        intent.putExtra("DatosGloables", G);
                        intent.putExtra("sProd", String.valueOf(searchArrayList.get(position).nProd));
                        intent.putExtra("vDoc", searchArrayList.get(position).cDoc);

                        context.startActivity(intent);
                    }

                }
            });

        }
    }

    @Override
    public int getItemCount() {

        if (searchArrayList_verif!=null){
            return searchArrayList_verif.size();
        }else{
            if (searchArrayList_Desem!=null){

                return searchArrayList_Desem.size();
            }else {
                return searchArrayList.size();
            }
        }

    }





}
