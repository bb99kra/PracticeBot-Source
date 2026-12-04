package com.sheldera.practicebot.x;

import java.util.Base64;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;

public class wh {
   private final Collection<String> dKh = new LinkedList<>();
   private final Collection<String> dKi = new LinkedList<>();
   private String OS;
   private String dJY;
   private String dJZ;
   private String cqk;
   private String dKb;
   private byte[] dKc;
   private boolean dKg;
   private final Collection<wq> dKj = new LinkedList<>();

   public wh fD(String var1) {
      this.dKh.add(Objects.requireNonNull(var1, "url"));
      return this;
   }

   public wh fE(String var1) {
      this.dKi.add(Objects.requireNonNull(var1, "repository").endsWith("/") ? var1 : var1 + '/');
      return this;
   }

   public wh fF(String var1) {
      this.OS = var1 != null ? var1 : UUID.randomUUID().toString();
      return this;
   }

   public wh fG(String var1) {
      this.dJY = Objects.requireNonNull(var1, "groupId");
      return this;
   }

   public wh fH(String var1) {
      this.dJZ = Objects.requireNonNull(var1, "artifactId");
      return this;
   }

   public wh fI(String var1) {
      this.cqk = Objects.requireNonNull(var1, "version");
      return this;
   }

   public wh fJ(String var1) {
      this.dKb = Objects.requireNonNull(var1, "classifier");
      return this;
   }

   public wh g(byte[] var1) {
      this.dKc = Objects.requireNonNull(var1, "checksum");
      return this;
   }

   public wh fK(String var1) {
      return this.g(Base64.getDecoder().decode(Objects.requireNonNull(var1, "checksum")));
   }

   public wh aE(boolean var1) {
      this.dKg = var1;
      return this;
   }

   public wh a(wq var1) {
      this.dKj.add(Objects.requireNonNull(var1, "relocation"));
      return this;
   }

   public wh an(String var1, String var2) {
      return this.a(new wq(var1, var2));
   }

   public wf RK() {
      return new wf(this.dKh, this.dKi, this.OS, this.dJY, this.dJZ, this.cqk, this.dKb, this.dKc, this.dKj, this.dKg, null);
   }
}
