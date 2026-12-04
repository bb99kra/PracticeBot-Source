package com.sheldera.practicebot.x;

import java.util.Map;

public record oj(int cvq, int cvr, int cvs, int cvt, Map<nN, Integer> cvu, Map<String, Integer> cvv) {
   public oj(int cvq, int cvr, int cvs, int cvt, Map<nN, Integer> cvu, Map<String, Integer> cvv) {
      cvu = Map.copyOf(cvu);
      cvv = Map.copyOf(cvv);
      this.cvq = cvq;
      this.cvr = cvr;
      this.cvs = cvs;
      this.cvt = cvt;
      this.cvu = cvu;
      this.cvv = cvv;
   }

   public int CC() {
      return this.cvq;
   }

   public int CD() {
      return this.cvr;
   }

   public int CE() {
      return this.cvs;
   }

   public int CF() {
      return this.cvt;
   }

   public Map<nN, Integer> CG() {
      return this.cvu;
   }

   public Map<String, Integer> CH() {
      return this.cvv;
   }
}
