package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class EntidadVencidos implements Serializable {
        private String NomEnt;
        private String MontDeu;
        private String DiaVen;
        private String NumDoc;
        private String TipEnt;
        private String FlgCont;

        public String getNomEnt() {
                return NomEnt;
        }

        public void setNomEnt(String nomEnt) {
                NomEnt = nomEnt;
        }

        public String getMontDeu() {
                return MontDeu;
        }

        public void setMontDeu(String montDeu) {
                MontDeu = montDeu;
        }

        public String getDiaVen() {
                return DiaVen;
        }

        public void setDiaVen(String diaVen) {
                DiaVen = diaVen;
        }

        public String getNumDoc() {
                return NumDoc;
        }

        public void setNumDoc(String numDoc) {
                NumDoc = numDoc;
        }

        public String getTipEnt() {
                return TipEnt;
        }

        public void setTipEnt(String tipEnt) {
                TipEnt = tipEnt;
        }

        public String getFlgCont() {
                return FlgCont;
        }

        public void setFlgCont(String flgCont) {
                FlgCont = flgCont;
        }
}
