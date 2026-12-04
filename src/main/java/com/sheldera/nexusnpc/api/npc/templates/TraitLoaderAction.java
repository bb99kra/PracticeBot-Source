package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$ShortTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TraitParserContext;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Bukkit;

public class TraitLoaderAction implements Consumer<NPC> {
   private final List<Function<NPC, Trait>> aGF = new ArrayList<>();

   public TraitLoaderAction(TemplateRegistry$TemplateErrorReporter var1, TemplateWorkspace var2, DataKey var3) {
      for (DataKey var5 : var3.ok()) {
         if (var5.oo()) {
            if (!var5.A(aGG)) {
               var1.u1(var5.ol() + aGH);
            } else {
               String var6 = var5.getString(aGG);
               TraitTemplateParser var7 = NexusCoreAPI.iq().v1(var6);
               if (var7 == null) {
                  var1.u1(var5.ol() + aGI + var6);
               } else {
                  TraitTemplateParser$TemplateParser var8 = var7.od();
                  if (var8 != null) {
                     this.aGF.add(var3x -> var8.apply(new TraitTemplateParser$TraitParserContext(var3x, var2), var5));
                  }
               }
            }
         } else {
            String var12 = var5.getString("").trim();
            String[] var13 = var12.split(aGJ);
            String var14 = var13[0];
            TraitTemplateParser var9 = NexusCoreAPI.iq().v1(var14);
            if (var9 == null) {
               var1.u1(var5.ol() + aGI + var14);
            } else {
               TraitTemplateParser$ShortTemplateParser var10 = var9.oc();
               if (var10 != null) {
                  CommandContext var11 = new CommandContext(Bukkit.getConsoleSender(), var13);
                  this.aGF.add(var3x -> var10.apply(new TraitTemplateParser$TraitParserContext(var3x, var2), var11));
               }
            }
         }
      }
   }

   public void ak(NPC var1) {
      for (Function var3 : this.aGF) {
         Trait var4 = (Trait)var3.apply(var1);
         if (var4 != null) {
            var1.a(var4);
         }
      }
   }
}
