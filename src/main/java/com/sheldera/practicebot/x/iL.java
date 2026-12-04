package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Transformation;
import org.joml.Vector3d;

public class iL extends iN {
   @Override
   public iI qr() {
      return new iL();
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      Matcher var4 = HologramTrait.ITEM_MATCHER.matcher(var2);
      var4.find();
      Material var5 = SpigotUtil.oG() ? Material.matchMaterial(var4.group(1), false) : Material.matchMaterial(var4.group(1));
      ItemStack var6 = new ItemStack(var5, 1);
      NPC var7 = this.qy().a(EntityType.ITEM_DISPLAY, "", var6);
      var7.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, false);
      if (var4.group(2) != null) {
         String var8 = var4.group(2).substring(1);

         for (ChatColor var12 : ChatColor.values()) {
            if (var8.equalsIgnoreCase(var12.name())) {
               var7.l(ScoreboardTrait.class).setColor(var12);
               return var7;
            }
         }

         ItemStack var13 = Bukkit.getItemFactory().createItemStack(var5 + boM + var8 + boN);
         var7.k(() -> var13.clone());
      }

      return var7;
   }

   @Override
   public void a(NPC var1, Vector3d var2) {
      ItemDisplay var3 = (ItemDisplay)this.boT.jw();
      Transformation var4 = var3.getTransformation();
      var4.getTranslation().y = (float)var2.y + 0.1F;
      var3.setTransformation(var4);
      if (this.boT.jw().getVehicle() == null) {
         lc.mount(var1.jw(), this.boT.jw());
      }
   }

   @Override
   public void k(NPC var1, String var2) {
      this.text = var2;
   }
}
