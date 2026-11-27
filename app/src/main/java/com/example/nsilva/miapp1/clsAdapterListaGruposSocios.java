package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class clsAdapterListaGruposSocios extends RecyclerView.Adapter<clsAdapterListaGruposSocios.ViewHolder> {
    Context context;
    RestService restService;
    inNegocio CC;
    ClaseGlobal G;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    int p;
    public int nAmpiacion=0;
    public int nProd=9;

    private static ArrayList<clsGrupoComunalSocio> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtDNINomApe;
        TextView txtCodCred;
        TextView txtSaldo;
        TextView txtEstado;
        TextView txtDiasAtraso;
        TextView txtCargo;
        ImageButton cmdElimina;
        ImageButton cmdsol;

        public ViewHolder(View v) {
            super(v);
            txtDNINomApe = (TextView) v.findViewById(R.id.txtDNINomApe );
            txtCodCred = (TextView) v.findViewById(R.id.txtCodCred);
            txtSaldo = (TextView) v.findViewById(R.id.txtSaldo);
            txtEstado = (TextView) v.findViewById(R.id.txtEstado);
            txtDiasAtraso = (TextView) v.findViewById(R.id.txtDiasAtraso);
            txtCargo= (TextView) v.findViewById(R.id.txtCargo);
            cmdElimina= (ImageButton) v.findViewById(R.id.cmdElimina);
            cmdsol= (ImageButton) v.findViewById(R.id.cmdsol);

        }

    }


    public clsAdapterListaGruposSocios(ArrayList<clsGrupoComunalSocio> results, ClaseGlobal pGlobal, int pnAmpiacion, int pnProd ) {
        nAmpiacion=pnAmpiacion;
        nProd=pnProd;
        searchArrayList = results;
        G=pGlobal;

    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytgrupocomunalsocio, parent, false);
        ViewHolder viewHolder = new ViewHolder(v);
        context=v.getContext();
        return viewHolder;
    }

    public void EliminarItem(int nPos){
        restService= new RestService();
        CC= new inNegocio();

        p=nPos;
        CC.sCodUsu="";
        CC.nSolicitud=13;
        CC.sToken="";
        CC.oSocio=new clsGrupoComunalSocio();
        CC.oSocio.nIdGrupo=searchArrayList.get(p).nIdGrupo;
        CC.oSocio.cDNI=searchArrayList.get(p).cDNI;

        this.pd = ProgressDialog.show(context, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (response.body().nResultado==1){
                    searchArrayList.remove(p);
                    notifyItemRemoved(p);

                }

                if (pd != null) {
                    pd.dismiss();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();

            }



        });



    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        holder.txtDNINomApe.setText("Cliente: " + searchArrayList.get(position).cDNI+ " - " + searchArrayList.get(position).cNombres+ " - " + searchArrayList.get(position).cApellidos);
        holder.txtCodCred.setText("Credito: " + String.valueOf(searchArrayList.get(position).nCodAge)+"-"+String.valueOf(searchArrayList.get(position).nCodCred));
        holder.txtSaldo.setText("Saldo: " + String.valueOf(searchArrayList.get(position).nSaldoK));
        holder.txtEstado.setText("Estado: " + searchArrayList.get(position).cEstado);
        holder.txtDiasAtraso.setText("DiasAtraso: " + String.valueOf(searchArrayList.get(position).nDiasAtraso));
        holder.txtCargo.setText("Cargo : " + searchArrayList.get(position).cNomCargo);

        holder.cmdElimina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int i;
                i=position;

                AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Eliminar al Socio " + searchArrayList.get(position).cNombres + " " + searchArrayList.get(position).cApellidos + ", Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                //EliminarItem(position);

                            }
                        })
                        .setNegativeButton("No", null)						//Do nothing on no
                        .show();

            }
        });

        holder.cmdsol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int i;
                i=position;

                Intent intent = new Intent(context, solcredpyme.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("vDoc", searchArrayList.get(position).cDNI);
                if (nProd==9){
                    intent.putExtra("sProd", "9");
                }else{
                    intent.putExtra("sProd", "15");
                }

                if(nAmpiacion==1){
                    intent.putExtra("nAmpliado", "1");
                }else {
                    intent.putExtra("nAmpliado", "0");
                }
                intent.putExtra("bDatosTemporales", true); // muestra el botón Datos Temporales y la precarga

                context.startActivity(intent);

            }
        });


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
