package com.sheldera.practicebot.x;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

public record uz(boolean dpZ, String dqa, String dqb, String dqc) {
   static uz ak(String var0, String var1) {
      return new uz(true, null, var0, var1);
   }

   static uz eM(String var0) {
      return new uz(false, var0, "", "");
   }

   public String Oq() {
      try {
         byte[] var1 = MessageDigest.getInstance(dqd).digest(this.dqc.getBytes(StandardCharsets.UTF_8));
         return Base64.getUrlEncoder().withoutPadding().encodeToString(var1).substring(0, 22);
      } catch (Exception var2) {
         return "";
      }
   }

   public boolean Ao() {
      return this.dpZ;
   }

   public String hk() {
      return this.dqa;
   }

   public String Or() {
      return this.dqb;
   }

   public String Oo() {
      return this.dqc;
   }
}
