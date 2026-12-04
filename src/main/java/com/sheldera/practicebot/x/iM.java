package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.MountTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import java.util.Collection;
import java.util.Collections;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;
import org.joml.Vector3d;

public class iM extends iN {
   private NPC boO;

   @Override
   public iI qr() {
      return new iM();
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      NPC var4 = this.qy().a(EntityType.ARMOR_STAND, "");
      var4.l(ArmorStandTrait.class).setAsPointEntity();
      Matcher var5 = HologramTrait.ITEM_MATCHER.matcher(var2);
      var5.find();
      Material var6 = SpigotUtil.oG() ? Material.matchMaterial(var5.group(1), false) : Material.matchMaterial(var5.group(1));
      ItemStack var7 = new ItemStack(var6, 1);
      this.boO = this.qy().a(lp.b(boP, boQ), "", var7);
      this.boO.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, false);
      if (var5.group(2) != null) {
         String var8 = var5.group(2).substring(1);
         ChatColor var9 = null;

         for (ChatColor var13 : ChatColor.values()) {
            if (var8.equalsIgnoreCase(var13.name())) {
               this.boO.l(ScoreboardTrait.class).setColor(var13);
               var9 = var13;
               break;
            }
         }

         if (var9 == null) {
            ItemStack var14 = Bukkit.getItemFactory().createItemStack(var6 + boR + var8 + boS);
            this.boO.k(() -> var14.clone());
         }
      }

      this.boO.i(var1.nr());
      this.boO.l(MountTrait.class).setMountedOn(var4.iE());
      return var4;
   }

   @Override
   public void mV() {
      super.mV();
      NPC var1 = this.boO;
      this.boO = null;
      d(var1, () -> {});
   }

   @Override
   public Collection<Entity> qt() {
      return (Collection<Entity>)(this.boO != null && this.boO.jw() != null ? ImmutableList.of(this.boT.jw(), this.boO.jw()) : Collections.emptyList());
   }

   @Override
   protected void a(NPC var1, Vector3d var2) {
      SpigotUtil.b(this.boT.jw(), var1.jw().getLocation().clone().add(var2.x, var2.y + lc.p(var1.jw()), var2.z), TeleportCause.PLUGIN);
   }

   @Override
   public void k(NPC var1, String var2) {
      this.text = var2;
   }
}
