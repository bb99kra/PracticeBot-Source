package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;

class CommandManager$InjectedCommandArgument {
   private final String[] axI;
   private Arg$CompletionsProvider axJ;
   private final String axK;
   private int index = -1;
   private final String[] axL;
   final Class<?> axM;
   private String tY;
   Arg$FlagValidator<?> axN;

   public CommandManager$InjectedCommandArgument(Injector var1, Class<?> var2, Arg var3) {
      this.axM = var2;
      this.axL = new String[0];
      this.index = var3.value();
      this.axI = var3.ki();
      this.axK = var3.kk().isEmpty() ? null : var3.kk();
      if (var3.kl() != Arg$FlagValidator$Identity.class) {
         this.axN = (Arg$FlagValidator<?>)var1.a(var3.kl());
      }

      if (var3.kj() != Arg$CompletionsProvider$Identity.class) {
         this.axJ = (Arg$CompletionsProvider)var1.a(var3.kj());
      }
   }

   public CommandManager$InjectedCommandArgument(Injector var1, Class<?> var2, Flag var3) {
      this.axM = var2;
      this.axL = var3.kL();

      for (int var4 = 0; var4 < this.axL.length; var4++) {
         this.axL[var4] = this.axL[var4].toLowerCase(Locale.ROOT);
      }

      this.tY = var3.fO().isEmpty() ? null : var3.fO();
      this.axI = var3.ki();
      this.axK = var3.kk().isEmpty() ? null : var3.kk();
      if (var3.kl() != Arg$FlagValidator$Identity.class) {
         this.axN = (Arg$FlagValidator<?>)var1.a(var3.kl());
      }

      if (var3.kj() != Arg$CompletionsProvider$Identity.class) {
         this.axJ = (Arg$CompletionsProvider)var1.a(var3.kj());
      }
   }

   public Object a(CommandContext var1) {
      if (this.axL.length > 0) {
         String var2 = this.axL[0];
         String var3 = var1.k(var2, this.axK);
         if (var3 == null && this.axL.length > 1 && !this.axL[1].isEmpty()) {
            var3 = var1.k(this.axL[1], this.axK);
         }

         return var3;
      } else {
         return var1.getString(this.index, this.axK);
      }
   }

   Collection<String> a(CommandContext var1, CommandSender var2) {
      if (this.tY != null && !var2.hasPermission(this.tY)) {
         return Collections.emptyList();
      } else if (this.axJ != null) {
         return this.axJ.a(var1, var2, NexusCoreAPI.npcSelector().l(var2));
      } else if (this.axI.length > 0) {
         return Arrays.asList(this.axI);
      } else if (SpigotUtil.z(this.axM)) {
         return Bukkit.getRegistry(this.axM).stream().map(Keyed::getKey).map(NamespacedKey::getKey).collect(Collectors.toList());
      } else if (Enum.class.isAssignableFrom(this.axM)) {
         Enum[] var3 = (Enum[])this.axM.getEnumConstants();
         return Lists.transform(Arrays.asList(var3), Enum::name);
      } else {
         return this.axM != boolean.class && this.axM != Boolean.class ? Collections.emptyList() : Arrays.asList(axO, axP);
      }
   }

   public Optional<String> kK() {
      return this.axL.length == 0 ? Optional.empty() : Optional.of(this.axL[0]);
   }

   public boolean H(int var1) {
      return this.index == var1;
   }

   public boolean c0(String var1) {
      return this.axL.length > 0 && (this.axL[0].equalsIgnoreCase(var1) || this.axL.length > 1 && this.axL[1].equalsIgnoreCase(var1));
   }
}
