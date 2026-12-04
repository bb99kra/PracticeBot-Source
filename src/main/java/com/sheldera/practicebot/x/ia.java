package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import org.bukkit.NamespacedKey;

public interface ia extends hZ {
   @Override
   default void applyTexture(ln var1) {
      this.getUnderlying().applyTexture(var1);
   }

   @Override
   default GameProfile gameProfile() {
      return this.getUnderlying().gameProfile();
   }

   @Override
   default hS getSkinTracker() {
      return this.getUnderlying().getSkinTracker();
   }

   hZ getUnderlying();

   @Override
   default void setSkinFlags(byte var1) {
      this.getUnderlying().setSkinFlags(var1);
   }

   @Override
   default void setSkinPatch(ib var1, NamespacedKey var2, NamespacedKey var3, NamespacedKey var4) {
      this.getUnderlying().setSkinPatch(var1, var2, var3, var4);
   }
}
