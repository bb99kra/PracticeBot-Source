package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import org.bukkit.DyeColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Shulker;

@TraitName("shulkertrait")
public class ShulkerTrait extends Trait {
   @Persist("color")
   private DyeColor color = DyeColor.PURPLE;
   private int lastPeekSet = 0;
   @Persist("peek")
   private int peek = 0;

   public ShulkerTrait() {
      super($e$0);
   }

   public DyeColor getColor() {
      return this.color;
   }

   public int getPeek() {
      return this.peek;
   }

   @Override
   public void onSpawn() {
      this.setPeek(this.peek);
   }

   @Override
   public void run() {
      if (this.color == null) {
         this.color = DyeColor.PURPLE;
      }

      if (this.npc.getCosmeticEntity() instanceof Shulker) {
         if (this.peek != this.lastPeekSet) {
            lc.setPeekShulker(this.npc.getCosmeticEntity(), this.peek);
            this.lastPeekSet = this.peek;
         }

         ((Shulker)this.npc.getCosmeticEntity()).setColor(this.color);
      }
   }

   public void setColor(DyeColor var1) {
      this.color = var1;
   }

   public void setPeek(int var1) {
      this.peek = var1;
      this.lastPeekSet = -1;
   }

   @Command(
      km = {"npc"},
      kv = "shulker (--peek [peek] --color [color])",
      kn = "",
      ks = {"shulker"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.shulker"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.SHULKER}
   )
   public static void shulker(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"peek"}) Integer var3, @Flag(kL = {"color"}) DyeColor var4) {
      ShulkerTrait var5 = var2.l(ShulkerTrait.class);
      boolean var6 = false;
      if (var3 != null) {
         var5.setPeek((byte)var3.intValue());
         Messaging.b(var1, $e$1, var2.jx(), var3);
         var6 = true;
      }

      if (var0.bz($e$2)) {
         if (var4 == null) {
            Messaging.a(var1, $e$3, lp.h(DyeColor.values()));
            return;
         }

         var5.setColor(var4);
         Messaging.b(var1, $e$4, var2.jx(), lp.a(var4));
         var6 = true;
      }

      if (!var6) {
         throw new CommandUsageException();
      }
   }
}
