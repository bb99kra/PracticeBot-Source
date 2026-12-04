package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import com.sheldera.practicebot.x.hD;
import com.sheldera.practicebot.x.hM;
import com.sheldera.practicebot.x.ih;
import com.sheldera.practicebot.x.ii;
import java.io.File;
import java.util.Map;

@TraitName("behavior")
public class BehaviorTrait extends Trait {
   private Memory memory;
   private Behavior root;
   private Map<String, Object> yamlCache;

   public BehaviorTrait() {
      super($e$0);
   }

   public boolean applyBehaviorsFromFile(File var1) {
      YamlStorage var2 = new YamlStorage(var1);
      if (!var2.oJ()) {
         return false;
      } else {
         this.applyBehaviorsFromKey(var2.Y(""));
         return true;
      }
   }

   public void applyBehaviorsFromKey(DataKey var1) {
      if (this.root != null) {
         this.npc.mW().b(this.root);
         this.root = null;
      }

      MemoryDataKey var2 = new MemoryDataKey();
      Map var3 = var1.on();
      var2.b($e$1, var3);
      this.yamlCache = var3;
      this.load(var2);
   }

   public Memory getMemory() {
      return this.memory;
   }

   @Override
   public void load(DataKey var1) {
      if (var1.A($e$1)) {
         this.parse(var1.z1($e$1));
      }

      if (var1.A($e$2)) {
         if (this.memory == null) {
            this.memory = new Memory();
         }

         this.memory.a(var1.z1($e$2));
      }
   }

   @Override
   public void onDespawn() {
      if (this.root != null) {
         this.npc.mW().b(this.root);
         this.root = null;
      }
   }

   private void parse(DataKey var1) {
      if (var1.oo()) {
         if (this.memory == null) {
            this.memory = new Memory();
         }

         ExpressionScope var2 = hM.av(this.npc);
         hD var3 = new hD(NexusCoreAPI.ib());
         Behavior var4 = var3.a(var1.om().iterator().next(), this.npc, var2, this.memory);
         if (var4 != null) {
            this.npc.mW().a(this.root = new ii(var4, var2));
         }
      }
   }

   @Override
   public void save(DataKey var1) {
      if (this.memory != null) {
         this.memory.b(var1.z1($e$2));
      }

      if (this.yamlCache != null) {
         var1.b($e$1, this.yamlCache);
         this.yamlCache = null;
      }
   }

   public static TraitTemplateParser createTemplateParser() {
      return new ih();
   }
}
