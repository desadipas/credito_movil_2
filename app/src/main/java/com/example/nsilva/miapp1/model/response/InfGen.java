package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class InfGen implements Serializable {
        private List<Direcc> Direcc;
        private RepLeg RepLeg;
        private EsRepLegDe EsRepLegDe;

        public List<Direcc> getDirecc() {
                return Direcc;
        }

        public void setDirecc(List<Direcc> direcc) {
                Direcc = direcc;
        }

        public RepLeg getRepLeg() {
                return RepLeg;
        }

        public void setRepLeg(RepLeg repLeg) {
                RepLeg = repLeg;
        }

        public EsRepLegDe getEsRepLegDe() {
                return EsRepLegDe;
        }

        public void setEsRepLegDe(EsRepLegDe esRepLegDe) {
                EsRepLegDe = esRepLegDe;
        }
}