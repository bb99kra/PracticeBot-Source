package com.sheldera.practicebot.x;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;

public class wf {
   private final Collection<String> dJV;
   private final Collection<String> dJW;
   private final String dJX;
   private final String dJY;
   private final String dJZ;
   private final String dKa;
   private final String dKb;
   private final byte[] dKc;
   private final Collection<wq> dKd;
   private final String dKe;
   private final String dKf;
   private final boolean dKg;

   private wf(Collection<String> var1, String var2, String var3, String var4, String var5, String var6, byte[] var7, Collection<wq> var8, boolean var9) {
      this(var1, null, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private wf(
      Collection<String> var1,
      Collection<String> var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      byte[] var8,
      Collection<wq> var9,
      boolean var10
   ) {
      this.dJV = var1 != null ? Collections.unmodifiableList(new LinkedList<>(var1)) : Collections.emptyList();
      this.dJX = var3 != null ? var3 : UUID.randomUUID().toString();
      this.dJY = Objects.requireNonNull(var4, "groupId").replace("{}", ".");
      this.dJZ = Objects.requireNonNull(var5, "artifactId");
      this.dKa = Objects.requireNonNull(var6, "version");
      this.dKb = var7;
      this.dKc = var8;
      this.dKd = var9 != null ? Collections.unmodifiableList(new LinkedList<>(var9)) : Collections.emptyList();
      String var11 = this.dJY.replace('.', '/') + '/' + var5 + '/' + var6 + '/' + var5 + '-' + var6;
      if (this.RC()) {
         var11 = var11 + '-' + var7;
      }

      this.dKe = var11 + ".jar";
      this.dJW = var2 != null ? Collections.unmodifiableList(new LinkedList<>(var2)) : Collections.emptyList();
      this.dKf = this.RG() ? var11 + "-relocated.jar" : null;
      this.dKg = var10;
   }

   public Collection<String> Rw() {
      return this.dJV;
   }

   public Collection<String> Rx() {
      return this.dJW;
   }

   public String Ry() {
      return this.dJX;
   }

   public String Rz() {
      return this.dJY;
   }

   public String RA() {
      return this.dJZ;
   }

   public String getVersion() {
      return this.dKa;
   }

   public String RB() {
      return this.dKb;
   }

   public boolean RC() {
      return this.dKb != null;
   }

   public byte[] RD() {
      return this.dKc;
   }

   public boolean RE() {
      return this.dKc != null;
   }

   public Collection<wq> RF() {
      return this.dKd;
   }

   public boolean RG() {
      return !this.dKd.isEmpty();
   }

   public String ol() {
      return this.dKe;
   }

   public String RH() {
      return this.dKf;
   }

   public boolean RI() {
      return this.dKg;
   }

   @Override
   public String toString() {
      String var1 = this.dJY + ':' + this.dJZ + ':' + this.dKa;
      if (this.RC()) {
         var1 = var1 + ':' + this.dKb;
      }

      return var1;
   }

   public static wh RJ() {
      return new wh();
   }
}
