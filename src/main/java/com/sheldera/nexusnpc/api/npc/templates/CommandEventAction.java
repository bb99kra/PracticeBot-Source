package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.RegisteredListener;

public class CommandEventAction implements Consumer<NPC> {
   private final Set<UUID> aFE = Sets.newHashSet();
   private static MethodHandle aFF = null;

   public CommandEventAction(Class<? extends NPCEvent> var1, Consumer<NPC> var2) {
      try {
         HandlerList var3 = (HandlerList)var1.getMethod(aFG).invoke(null);
         var3.register(new RegisteredListener(new CommandEventAction$1(this), (var3x, var4x) -> {
            try {
               if (var4x.getClass() != var1) {
                  return;
               }

               NPC var5 = (NPC)aFF.invoke((Event)var4x);
               if (this.aFE.contains(var5.iE())) {
                  var2.accept(var5);
               }
            } catch (Throwable var6) {
               var6.printStackTrace();
            }
         }, EventPriority.NORMAL, NexusCoreAPI.im(), true));
      } catch (Throwable var4) {
         Messaging.f(aFH);
         var4.printStackTrace();
      }
   }

   public void ak(NPC var1) {
      this.aFE.add(var1.iE());
   }

   static {
      try {
         aFF = MethodHandles.publicLookup().findVirtual(NPCEvent.class, aFI, MethodType.methodType(NPC.class));
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }
}
