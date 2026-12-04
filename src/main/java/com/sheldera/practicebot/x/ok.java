package com.sheldera.practicebot.x;

record ok(String cvw, String cvx, String cvy, boolean cvz) {

   boolean CI() {
      return this.cvx != null && !this.cvx.isBlank() && this.cvy != null;
   }

   static ok da(String var0) {
      return new ok(var0, null, null, false);
   }

   public String CJ() {
      return this.cvw;
   }

   public String texture() {
      return this.cvx;
   }

   public String signature() {
      return this.cvy;
   }

   public boolean CK() {
      return this.cvz;
   }
}
