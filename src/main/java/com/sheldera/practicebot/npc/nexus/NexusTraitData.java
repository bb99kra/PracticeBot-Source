package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.uq;

final class NexusTraitData implements uq {
   private final DataKey delegate;

   NexusTraitData(DataKey var1) {
      this.delegate = var1;
   }

   @Override
   public boolean getBoolean(String var1, boolean var2) {
      return this.delegate.getBoolean(var1, var2);
   }

   @Override
   public double getDouble(String var1, double var2) {
      return this.delegate.getDouble(var1, var2);
   }

   @Override
   public int getInt(String var1, int var2) {
      return this.delegate.getInt(var1, var2);
   }

   @Override
   public long getLong(String var1, long var2) {
      return this.delegate.getLong(var1, var2);
   }

   @Override
   public String getString(String var1) {
      return this.delegate.getString(var1);
   }

   @Override
   public String getString(String var1, String var2) {
      return this.delegate.getString(var1, var2);
   }

   @Override
   public void setBoolean(String var1, boolean var2) {
      this.delegate.setBoolean(var1, var2);
   }

   @Override
   public void setDouble(String var1, double var2) {
      this.delegate.setDouble(var1, var2);
   }

   @Override
   public void setInt(String var1, int var2) {
      this.delegate.setInt(var1, var2);
   }

   @Override
   public void setLong(String var1, long var2) {
      this.delegate.setLong(var1, var2);
   }

   @Override
   public void setString(String var1, String var2) {
      this.delegate.setString(var1, var2);
   }
}
