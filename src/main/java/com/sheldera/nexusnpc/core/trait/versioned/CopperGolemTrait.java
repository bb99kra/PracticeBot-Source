package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import java.lang.invoke.MethodHandle;
import java.util.Locale;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.CopperGolem;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

@TraitName("coppergolemtrait")
public class CopperGolemTrait extends Trait {
   @Persist
   private Object weather;
   private static MethodHandle PAPER_SET_WEATHER_STATE;
   private static MethodHandle SPIGOT_SET_WEATHER_STATE;
   private static Class WEATHER_STATE_CLASS;

   public CopperGolemTrait() {
      super($e$0);
   }

   private void _setWeatherState(Object var1) {
      try {
         if (PAPER_SET_WEATHER_STATE != null) {
            PAPER_SET_WEATHER_STATE.invoke((Entity)this.npc.jw(), (Object)var1);
         } else {
            SPIGOT_SET_WEATHER_STATE.invoke((Entity)this.npc.jw(), (Object)var1);
         }
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   @Override
   public void load(DataKey var1) {
      if (this.weather != null && this.weather instanceof String) {
         try {
            this.weather = Enum.valueOf(WEATHER_STATE_CLASS, this.weather.toString());
         } catch (IllegalArgumentException var3) {
            Messaging.f($e$1, this.npc, $e$2, this.weather.toString());
         }
      }
   }

   @Override
   public void run() {
      if (this.weather != null && this.npc.getCosmeticEntity() instanceof CopperGolem) {
         this._setWeatherState(this.weather);
      }
   }

   public void setWeatherState(Object var1) {
      this.weather = var1;
   }

   @Command(
      km = {"npc"},
      kv = "coppergolem (--weatherstate state) (--weatheringtick tick)",
      kn = "",
      ks = {"coppergolem"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.coppergolem"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.COPPER_GOLEM}
   )
   public static void copperGolem(
      CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"weatherstate"}) String var3, @Flag(kL = {"weatheringtick"}) Long var4
   ) {
      CopperGolemTrait var5 = var2.l(CopperGolemTrait.class);
      String var6 = "";
      if (var3 != null) {
         try {
            var5.setWeatherState(Enum.valueOf(WEATHER_STATE_CLASS, var3.toUpperCase(Locale.ROOT)));
         } catch (IllegalArgumentException var8) {
            throw new CommandException($e$3);
         }

         var6 = var6 + Messaging.c($e$4, var3);
      }

      if (var4 != null) {
         ((CopperGolem)var2.jw()).setNextWeatheringTick(var4);
         var6 = var6 + Messaging.c($e$5, var4);
      }

      if (!var6.isEmpty()) {
         Messaging.a(var1, var6);
      }
   }

   static {
      try {
         WEATHER_STATE_CLASS = Class.forName($e$6);
         SPIGOT_SET_WEATHER_STATE = lc.a(CopperGolem.class, $e$7, false, WEATHER_STATE_CLASS);
      } catch (ClassNotFoundException var3) {
         try {
            WEATHER_STATE_CLASS = Class.forName($e$8);
            PAPER_SET_WEATHER_STATE = lc.a(CopperGolem.class, $e$9, true, WEATHER_STATE_CLASS);
         } catch (ClassNotFoundException var2) {
            var2.printStackTrace();
         }
      }
   }
}
