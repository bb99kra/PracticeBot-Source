package com.sheldera.practicebot.x;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.DataFixer;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import net.minecraft.SharedConstants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.stats.ServerStatisticManager;
import net.minecraft.stats.Statistic;
import net.minecraft.world.entity.player.EntityHuman;

public class lG extends ServerStatisticManager {
   private static final JsonElement bOE;

   public lG() {
      super(MinecraftServer.getServer(), NexusCoreAPI.ie().toPath());
   }

   public void c() {
   }

   public void a(DataFixer var1, JsonElement var2) {
   }

   public void a() {
   }

   public void a(EntityPlayer var1) {
   }

   public void a(EntityHuman var1, Statistic<?> var2, int var3) {
   }

   protected JsonElement b() {
      return bOE;
   }

   static {
      JsonObject var0 = new JsonObject();
      var0.add(bOF, new JsonObject());
      var0.addProperty(bOG, SharedConstants.b().a().b());
      bOE = var0;
   }
}
