package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.DelegatePersistence;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;

public class YamlReplacementAction implements Consumer<NPC> {
   final boolean aGK;
   final Map<String, Object> aGL;

   @DelegatePersistence(
      mC = YamlReplacementAction$YRAPersister.class
   )
   YamlReplacementAction(boolean var1, Map<String, Object> var2) {
      this.aGL = var2;
      this.aGK = var1;
   }

   public void ak(NPC var1) {
      MemoryDataKey var2 = new MemoryDataKey();
      var1.save(var2);
      ArrayList var3 = Lists.newArrayList(new YamlReplacementAction$Node[]{new YamlReplacementAction$Node("", this.aGL)});

      for (int var4 = 0; var4 < var3.size(); var4++) {
         YamlReplacementAction$Node var5 = (YamlReplacementAction$Node)var3.get(var4);

         for (Entry var7 : var5.aGN.entrySet()) {
            String var8 = var5.aGM.isEmpty() ? (String)var7.getKey() : var5.aGM + '.' + (String)var7.getKey();
            if (var7.getValue() instanceof Map) {
               var3.add(new YamlReplacementAction$Node(var8, (Map<String, Object>)var7.getValue()));
            } else if (!var2.A(var8) || this.aGK) {
               var2.g(var8, var7.getValue());
            }
         }
      }

      var1.load(var2);
   }
}
