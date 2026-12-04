package com.sheldera.practicebot.x;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import net.minecraft.SharedConstants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.ServerStatsCounter;
import net.minecraft.stats.Stat;
import net.minecraft.world.entity.player.Player;

public class mt extends ServerStatsCounter {
   private static final JsonElement bSy;

   public mt() {
      super(MinecraftServer.getServer(), NexusCoreAPI.ie().toPath());
   }

   public void markAllDirty() {
   }

   public void parse(DataFixer var1, JsonElement var2) {
   }

   public void save() {
   }

   public void sendStats(ServerPlayer var1) {
   }

   public void setValue(Player var1, Stat<?> var2, int var3) {
   }

   protected JsonElement toJson() {
      return bSy;
   }

   static {
      JsonObject var0 = new JsonObject();
      var0.add(bSz, new JsonObject());
      var0.addProperty(bSA, SharedConstants.getCurrentVersion().dataVersion().version());
      bSy = var0;
   }
}
