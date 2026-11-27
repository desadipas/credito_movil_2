package com.example.nsilva.miapp1.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class ComExt implements Serializable {
        private List<PorEjer> PorEjer;
        @SerializedName("PorMes")
        private List<PorEjer> PorMes;

        public List<PorEjer> getPorEjer() {
                return PorEjer;
        }

        public void setPorEjer(List<PorEjer> porEjer) {
                PorEjer = porEjer;
        }

        public List<PorEjer> getPorMes() {
                return PorMes;
        }

        public void setPorMes(List<PorEjer> porMes) {
                PorMes = porMes;
        }
}