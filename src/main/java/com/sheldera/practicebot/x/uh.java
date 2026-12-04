package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public interface uh {
   String id();

   String pluginName();

   boolean isReady();

   void initialize(PracticeBotPlugin var1);

   List<ud> allNpcs();

   ud createNpc(EntityType var1, String var2);

   ud createNpc(EntityType var1, UUID var2, int var3, String var4);

   ud getById(int var1);

   ud getByUniqueId(UUID var1);

   ud getByEntity(Entity var1);

   boolean isNpc(Entity var1);

   void deregister(ud var1);

   ud wrap(Object var1);

   Entity getEntity(ud var1);

   int getId(ud var1);

   String getName(ud var1);

   void setName(ud var1, String var2);

   UUID getUniqueId(ud var1);

   Location getStoredLocation(ud var1);

   boolean isSpawned(ud var1);

   boolean spawn(ud var1, Location var2, up var3, Consumer<Entity> var4);

   void despawn(ud var1);

   void setProtected(ud var1, boolean var2);

   default void useExternalNameplate(ud var1) {
   }

   default void resetProviderRotation(ud var1) {
   }

   default void applyPlayerRotation(Player var1, float var2, float var3) {
      var1.setRotation(var2, var3);
   }

   uf navigator(ud var1);

   boolean hasTrait(ud var1, Class<?> var2);

   <T> T getTrait(ud var1, Class<T> var2, boolean var3);

   Object dataGet(ud var1, Object var2);

   boolean dataHas(ud var1, Object var2);

   void dataSet(ud var1, Object var2, Object var3, boolean var4);

   void dataRemove(ud var1, Object var2);

   CompletableFuture<un> fetchSkin(String var1);

   default nM bc(ud var1) {
      return this.getTrait(var1, nM.class, false);
   }
}
