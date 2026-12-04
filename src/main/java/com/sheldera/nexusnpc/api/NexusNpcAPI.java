package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;

public interface NexusNpcAPI {
   String aor = nL.h("VxDu", 962832312);

   CompletableFuture<NPC> a(NexusNpcCreateRequest var1);

   CompletableFuture<Boolean> f(UUID var1);

   CompletableFuture<Void> a(NPC var1, Player var2, NexusTrigger var3);

   Optional<NPC> bf(String var1);

   Optional<NPC> g(UUID var1);

   NexusInteractionStats l(NPC var1);

   String getApiVersion();

   String c(UUID var1, NPC var2, String var3, String var4);

   String m(NPC var1);

   List<NexusNpcDescriptor> hy();

   void g(Player var1, NPC var2);

   void h(Player var1, NPC var2);

   CompletableFuture<Boolean> a(NPC var1, NexusEquipmentSlot var2, String var3, String var4);

   CompletableFuture<Boolean> d(NPC var1, String var2);

   void d(UUID var1, NPC var2, String var3, String var4);

   CompletableFuture<Boolean> e(NPC var1, String var2);
}
