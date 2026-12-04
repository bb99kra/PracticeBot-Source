package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.NamespacedKey;

public class Template {
   private final List<Consumer<NPC>> aFS = new ArrayList<>();
   private final NamespacedKey aFT;

   private Template(NamespacedKey var1) {
      this.aFT = var1;
   }

   private void c(Consumer<NPC> var1) {
      this.aFS.add(var1);
   }

   public void al(NPC var1) {
      boolean var2 = var1.nv();
      if (var2) {
         var1.a(DespawnReason.PENDING_RESPAWN);
      }

      for (Consumer var4 : this.aFS) {
         var4.accept(var1);
      }

      if (var2) {
         var1.i(var1.nr());
      }
   }

   public NamespacedKey nC() {
      return this.aFT;
   }

   public static Template a(TemplateRegistry$TemplateErrorReporter var0, TemplateWorkspace var1, NamespacedKey var2, DataKey var3) {
      Template var4 = new Template(var2);
      if (var3.A(aFU)) {
         var4.c(PersistenceLoader.a(YamlReplacementAction.class, var3.z1(aFU)));
      }

      if (var3.A(aFV)) {
         var4.c(new TraitLoaderAction(var0, var1, var3.z1(aFV)));
      }

      if (var3.A(aFW)) {
         a(var4, var1, var3.z1(aFW));
      }

      return var4;
   }

   private static void a(Template var0, TemplateWorkspace var1, DataKey var2) {
      for (DataKey var4 : var2.om()) {
         ArrayList var5 = Lists.newArrayList(Iterables.transform(var4.ok(), var0x -> var0x.getString("")));
         if (var4.name().equals(aFX)) {
            var0.c(new CommandEventAction(NPCSpawnEvent.class, new CommandListExecutor(var5)));
         } else if (var4.name().equals(aFY)) {
            var0.c(new CommandEventAction(NPCDeathEvent.class, new CommandListExecutor(var5)));
         } else if (var4.name().equals(aFZ)) {
            var0.c(new CommandEventAction(NPCDamageEvent.class, new CommandListExecutor(var5)));
         } else if (var4.name().equals(aGa)) {
            var0.c(new CommandEventAction(NPCLeftClickEvent.class, new CommandListExecutor(var5)));
         } else if (var4.name().equals(aGb)) {
            var0.c(new CommandEventAction(NPCRightClickEvent.class, new CommandListExecutor(var5)));
         } else if (var4.name().equals(aGc)) {
            CommandListExecutor var6 = new CommandListExecutor(var5);
            var0.c(var1x -> var6.ak(var1x));
         }
      }
   }
}
