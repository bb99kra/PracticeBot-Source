package com.sheldera.practicebot.x;

import java.util.List;

record uG(boolean dqs, double dqt, int dqu, int dqv, long dqw, uF dqx, String dqy, List<String> dqz) {

   public boolean enabled() {
      return this.dqs;
   }

   public double Oy() {
      return this.dqt;
   }

   public int Oz() {
      return this.dqu;
   }

   public int OA() {
      return this.dqv;
   }

   public long OB() {
      return this.dqw;
   }

   public uF OC() {
      return this.dqx;
   }

   public String OD() {
      return this.dqy;
   }

   public List<String> OE() {
      return this.dqz;
   }
}
