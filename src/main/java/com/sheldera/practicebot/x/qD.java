package com.sheldera.practicebot.x;

record qD(String cJW, String cJX, String cJY, qE cJZ, Object cKa, double cKb, double cKc, qC cKd) {

   Object parse(String var1) {
      String var2 = var1 == null ? "" : var1.trim();

      return switch (this.cJZ) {
         case BOOLEAN -> {
            if (!var2.equalsIgnoreCase("true") && !var2.equalsIgnoreCase("false")) {
               throw new IllegalArgumentException("expected true or false");
            }

            Boolean var10 = Boolean.parseBoolean(var2);
            yield var10;
         }
         case INTEGER -> {
            int var13;
            try {
               var13 = Integer.parseInt(var2);
            } catch (NumberFormatException var8) {
               throw new IllegalArgumentException("expected a whole number from " + (int)this.cKb + " to " + (int)this.cKc);
            }

            if (var13 < this.cKb || var13 > this.cKc) {
               throw new IllegalArgumentException("expected " + (int)this.cKb + " to " + (int)this.cKc);
            }

            Integer var9 = var13;
            yield var9;
         }
         case DOUBLE -> {
            double var12;
            try {
               var12 = Double.parseDouble(var2);
            } catch (NumberFormatException var7) {
               throw new IllegalArgumentException("expected a number from " + this.cKb + " to " + this.cKc);
            }

            if (!Double.isFinite(var12) || var12 < this.cKb || var12 > this.cKc) {
               throw new IllegalArgumentException("expected " + this.cKb + " to " + this.cKc);
            }

            Double var3 = var12;
            yield var3;
         }
         case STRING -> {
            String var4 = !var2.equalsIgnoreCase("none") && !var2.equalsIgnoreCase("empty") ? var2.replace("{space}", " ") : "";
            var4 = wc.K(var4).replace("\n", "").replace("\r", "");
            if (var4.length() > (int)this.cKc) {
               throw new IllegalArgumentException("maximum length is " + (int)this.cKc + " characters");
            }

            yield var4;
         }
      };
   }

   String Hg() {
      return switch (this.cJZ) {
         case BOOLEAN -> "true / false";
         case INTEGER -> (int)this.cKb + ".." + (int)this.cKc;
         case DOUBLE -> qB.ay(this.cKb) + ".." + qB.ay(this.cKc);
         case STRING -> "max " + (int)this.cKc + " chars";
      };
   }

   public String Hh() {
      return this.cJW;
   }

   public String Hi() {
      return this.cJX;
   }

   public String fM() {
      return this.cJY;
   }

   public qE Hj() {
      return this.cJZ;
   }

   public Object defaultValue() {
      return this.cKa;
   }

   public double Hk() {
      return this.cKb;
   }

   public double Hl() {
      return this.cKc;
   }

   public qC Hm() {
      return this.cKd;
   }
}
