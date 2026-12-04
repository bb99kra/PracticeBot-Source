package com.sheldera.practicebot.x;

import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.lang.invoke.MethodHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.server.AdvancementDataPlayer;
import net.minecraft.server.AdvancementDataWorld;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.players.PlayerList;

public class lD extends AdvancementDataPlayer {
   private static final MethodHandle bOC = lc.d(AdvancementDataPlayer.class, Map.class);
   private static final List<MethodHandle> bOD = lc.b(AdvancementDataPlayer.class, Set.class);

   public lD(DataFixer var1, PlayerList var2, EntityPlayer var3) {
      super(var1, var2, new lF(), NexusCoreAPI.ie().toPath(), var3);
      this.b();
   }

   public boolean a(AdvancementHolder var1, String var2) {
      return false;
   }

   public void a(EntityPlayer var1, boolean var2) {
   }

   public AdvancementProgress b(AdvancementHolder var1) {
      return new AdvancementProgress();
   }

   public void a(AdvancementDataWorld var1) {
   }

   public boolean b(AdvancementHolder var1, String var2) {
      return false;
   }

   public void b() {
      a(this);
   }

   public void a(EntityPlayer var1) {
   }

   public void a(AdvancementHolder var1) {
   }

   public void a() {
      super.a();
   }

   private static void a(AdvancementDataPlayer var0) {
      var0.a();

      try {
         ((Map)bOC.invoke((AdvancementDataPlayer)var0)).clear();

         for (MethodHandle var2 : bOD) {
            ((Set)var2.invoke((AdvancementDataPlayer)var0)).clear();
         }
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }
}
