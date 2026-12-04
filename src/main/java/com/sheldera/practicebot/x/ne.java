package com.sheldera.practicebot.x;

import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.lang.invoke.MethodHandle;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.ServerAdvancementManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;

public class ne extends PlayerAdvancements {
   private static final MethodHandle bWF = lc.d(PlayerAdvancements.class, Map.class);
   private static final List<MethodHandle> bWG = lc.b(PlayerAdvancements.class, Set.class);

   public ne(DataFixer var1, PlayerList var2, ServerPlayer var3) {
      super(var1, var2, new ng(), NexusCoreAPI.ie().toPath(), var3);
      this.save();
   }

   public boolean award(AdvancementHolder var1, String var2) {
      return false;
   }

   public void flushDirty(ServerPlayer var1, boolean var2) {
   }

   public AdvancementProgress getOrStartProgress(AdvancementHolder var1) {
      return new AdvancementProgress();
   }

   public void reload(ServerAdvancementManager var1) {
   }

   public boolean revoke(AdvancementHolder var1, String var2) {
      return false;
   }

   public void save() {
      a(this);
   }

   public void setPlayer(ServerPlayer var1) {
   }

   public void setSelectedTab(AdvancementHolder var1) {
   }

   private static void a(PlayerAdvancements var0) {
      var0.clearTriggers();

      try {
         ((Map)bWF.invoke((PlayerAdvancements)var0)).clear();

         for (MethodHandle var2 : bWG) {
            ((Set)var2.invoke((PlayerAdvancements)var0)).clear();
         }
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }
}
