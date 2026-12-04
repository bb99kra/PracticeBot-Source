package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.nms.v26_1_R1.entity.EntityHumanNPC;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import org.bukkit.Location;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class mk extends ha {
   @Override
   protected Entity createEntity(Location var1, NPC var2) {
      ServerLevel var3 = ((CraftWorld)var1.getWorld()).getHandle();
      String var4 = var2.mX();
      String var5 = var4.length() > 16 ? var4.substring(0, 16) : var4;
      UUID var6 = var2.na();
      String var7 = lp.s(var6);
      if (var2.ne()) {
         var5 = var7;
      }

      if (gw.USE_SCOREBOARD_TEAMS.asBoolean()) {
         var2.l(ScoreboardTrait.class).createTeam(var5);
      }

      GameProfile var8 = new GameProfile(var6, var5);
      EntityHumanNPC var9 = new EntityHumanNPC(MinecraftServer.getServer(), var3, var8, ClientInformation.createDefault(), var2);
      var9.absSnapTo(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
      hQ var10 = var9.getSkinTracker().ql();
      if (var10 != null) {
         var10.a(var9);
      }

      NMSImpl.clearFluidTracker(var2, var9);
      if (NMSImpl.MOONRISE_IS_REAL_PLAYER != null) {
         try {
            NMSImpl.MOONRISE_IS_REAL_PLAYER.invoke((EntityHumanNPC)var9, (boolean)(!var2.nw()));
         } catch (Throwable var12) {
            var12.printStackTrace();
         }
      }

      NexusCoreAPI.in().a(() -> {
         if (this.getBukkitEntity() != null && this.getBukkitEntity().isValid() && this.getBukkitEntity() == var9.getBukkitEntity()) {
            lc.addOrRemoveFromPlayerList(this.getBukkitEntity(), var2.nw());
         }
      }, 20L);
      var9.getBukkitEntity().setSleepingIgnored(true);
      return var9.getBukkitEntity();
   }

   public Player getBukkitEntity() {
      return (Player)super.getBukkitEntity();
   }
}
