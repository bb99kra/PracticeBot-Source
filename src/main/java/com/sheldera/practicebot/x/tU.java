package com.sheldera.practicebot.x;

import org.bukkit.util.Vector;

public record tU(Vector dod, boolean doe, boolean dof, boolean dog, tW doh) {
   public tU(Vector dod, boolean doe, boolean dof, boolean dog, tW doh) {
      dod = dod == null ? new Vector() : dod.clone().setY(0.0);
      if (dod.lengthSquared() > 1.0E-8) {
         dod.normalize();
      }

      this.dod = dod;
      this.doe = doe;
      this.dof = dof;
      this.dog = dog;
      this.doh = doh;
   }

   public tU(Vector var1, boolean var2, boolean var3, tW var4) {
      this(var1, var2, false, var3, var4);
   }

   public boolean NI() {
      return this.doh == tW.DIRECT;
   }

   public boolean NJ() {
      return this.dod.lengthSquared() > 1.0E-8;
   }

   public Vector NK() {
      return this.dod;
   }

   public boolean NL() {
      return this.doe;
   }

   public boolean NM() {
      return this.dof;
   }

   public boolean NN() {
      return this.dog;
   }

   public tW NO() {
      return this.doh;
   }
}
