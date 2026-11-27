package com.example.nsilva.miapp1.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class AvalCod implements Serializable {
        private List<AvalDe> AvalDe;
        @SerializedName("QuiAval")
        private List<AvalDe> QuiAval;
        @SerializedName("Codeuda")
        private List<AvalDe> Codeuda;

        public List<AvalDe> getAvalDe() {
                return AvalDe;
        }

        public void setAvalDe(List<AvalDe> avalDe) {
                AvalDe = avalDe;
        }

        public List<AvalDe> getQuiAval() {
                return QuiAval;
        }

        public void setQuiAval(List<AvalDe> quiAval) {
                QuiAval = quiAval;
        }

        public List<AvalDe> getCodeuda() {
                return Codeuda;
        }

        public void setCodeuda(List<AvalDe> codeuda) {
                Codeuda = codeuda;
        }
}