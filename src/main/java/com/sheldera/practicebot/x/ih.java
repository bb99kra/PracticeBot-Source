package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.TemplateWorkspace;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$ShortTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TemplateParser;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.BehaviorTrait;
import java.io.File;

public class ih implements TraitTemplateParser {
   @Override
   public TraitTemplateParser$ShortTemplateParser oc() {
      return (var1, var2) -> {
         if (var2.ky() < 2) {
            return null;
         } else {
            String var3 = var2.E(1);
            return this.a(var1.aIi, var1.aIj, var3);
         }
      };
   }

   @Override
   public TraitTemplateParser$TemplateParser od() {
      return (var0, var1) -> {
         BehaviorTrait var2 = var0.aIi.l(BehaviorTrait.class);
         var2.applyBehaviorsFromKey(var1.z1(bng));
         return null;
      };
   }

   private BehaviorTrait a(NPC var1, TemplateWorkspace var2, String var3) {
      File var4 = var2 != null ? var2.v0(var3) : null;
      if (var4 == null) {
         var4 = new File(NexusCoreAPI.ie(), bnd + var3);
      }

      if (!var4.exists()) {
         Messaging.f(bne, var3);
         return null;
      } else {
         BehaviorTrait var5 = var1.l(BehaviorTrait.class);
         if (!var5.applyBehaviorsFromFile(var4)) {
            Messaging.f(bnf, var3);
         }

         return null;
      }
   }
}
