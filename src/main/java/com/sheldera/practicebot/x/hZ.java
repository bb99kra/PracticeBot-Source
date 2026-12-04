package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import java.util.Locale;
import java.util.Set;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.LivingEntity;

public interface hZ extends hz {
   void applyTexture(ln var1);

   GameProfile gameProfile();

   default LivingEntity getBukkitEntity() {
      return (LivingEntity)this.getNPC().jw();
   }

   default String getSkinName() {
      String var1 = this.getNPC().l(SkinTrait.class).getSkinName();
      if (var1 == null) {
         var1 = this.getNPC().jx();
      }

      return var1.toLowerCase(Locale.ROOT);
   }

   hS getSkinTracker();

   void setSkinFlags(byte var1);

   default void d(Set<jo> var1) {
      this.setSkinFlags(jo.toByte(var1));
   }

   default void setSkinPatch(ib var1, NamespacedKey var2, NamespacedKey var3, NamespacedKey var4) {
   }
}
