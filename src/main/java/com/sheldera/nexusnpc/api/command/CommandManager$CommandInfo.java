package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Collections2;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.bukkit.command.CommandSender;

public class CommandManager$CommandInfo {
   List<Annotation> axA;
   final Command axB;
   final CommandManager$CommandHandler axC;
   public Object axD;
   final Map<Integer, CommandManager$InjectedCommandArgument> axE;
   public boolean axF;
   private Collection<String> axG;

   public CommandManager$CommandInfo(CommandManager var1, Command var2, CommandManager$CommandHandler var3) {
      this.axH = var1;
      this.axA = new ArrayList<>();
      this.axE = new HashMap<>();
      this.axB = var2;
      this.axC = var3;
   }

   public void a(int var1, Class<?> var2, Arg var3) {
      this.axE.put(var1, new CommandManager$InjectedCommandArgument(this.axH.awM, var2, var3));
   }

   public void a(int var1, Class<?> var2, Flag var3) {
      this.axE.put(var1, new CommandManager$InjectedCommandArgument(this.axH.awM, var2, var3));
   }

   private Collection<String> kH() {
      this.axG = new HashSet<>();

      for (CommandManager$InjectedCommandArgument var2 : this.axE.values()) {
         var2.kK().ifPresent(var1 -> this.axG.add(var1));
      }

      this.axG.addAll(Arrays.asList(this.axB.kw()));
      return this.axG;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         CommandManager$CommandInfo var2 = (CommandManager$CommandInfo)var1;
         return Objects.equals(this.axB, var2.axB);
      } else {
         return false;
      }
   }

   public Collection<? extends String> a(CommandContext var1, CommandSender var2, int var3) {
      ArrayList var4 = new ArrayList();

      for (CommandManager$InjectedCommandArgument var6 : this.axE.values()) {
         if (var6.H(var3)) {
            String var7 = var3 < var1.ky() ? var1.getString(var3) : "";
            var4.addAll(Collections2.filter(var6.a(var1, var2), var1x -> var7.isEmpty() || var1x.toLowerCase().startsWith(var7.toLowerCase())));
         }
      }

      return var4;
   }

   public Command kI() {
      return this.axB;
   }

   public Collection<String> a(CommandContext var1, CommandSender var2, String var3) {
      ArrayList var4 = new ArrayList();

      for (CommandManager$InjectedCommandArgument var6 : this.axE.values()) {
         if (var6.c0(var3)) {
            String var7 = var1.k(var3, "");
            var4.addAll(Collections2.filter(var6.a(var1, var2), var1x -> var7.isEmpty() || var1x.toLowerCase().startsWith(var7.toLowerCase())));
         }
      }

      return var4;
   }

   @Override
   public int hashCode() {
      return 31 + (this.axB == null ? 0 : this.axB.hashCode());
   }

   public Collection<String> kJ() {
      return this.axG == null ? this.kH() : this.axG;
   }
}
