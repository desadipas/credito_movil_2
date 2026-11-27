package com.example.nsilva.miapp1.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class Fuentes implements Serializable {
        private int IdFue;
        private String NomFue;
        private String VenTot;
        private String MaxDiaVen;
        @SerializedName("Entidad")
        private List<EntidadVencidos> Entidad;

        public int getIdFue() {
                return IdFue;
        }

        public void setIdFue(int idFue) {
                IdFue = idFue;
        }

        public String getNomFue() {
                return NomFue;
        }

        public void setNomFue(String nomFue) {
                NomFue = nomFue;
        }

        public String getVenTot() {
                return VenTot;
        }

        public void setVenTot(String venTot) {
                VenTot = venTot;
        }

        public String getMaxDiaVen() {
                return MaxDiaVen;
        }

        public void setMaxDiaVen(String maxDiaVen) {
                MaxDiaVen = maxDiaVen;
        }

        public List<EntidadVencidos> getEntidad() {
                return Entidad;
        }

        public void setEntidad(List<EntidadVencidos> entidad) {
                Entidad = entidad;
        }
}