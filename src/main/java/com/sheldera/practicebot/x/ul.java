package com.sheldera.practicebot.x;

import java.util.Iterator;
import java.util.UUID;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public final class ul implements Iterable<ud> {
   private final uh doF;

   ul(uh var1) {
      this.doF = var1;
   }

   public ud b(EntityType var1, String var2) {
      return this.doF.createNpc(var1, var2);
   }

   public ud b(EntityType var1, UUID var2, int var3, String var4) {
      return this.doF.createNpc(var1, var2, var3, var4);
   }

   public void deregister(ud var1) {
      this.doF.deregister(var1);
   }

   public ud getById(int var1) {
      return this.doF.getById(var1);
   }

   public ud getByUniqueId(UUID var1) {
      return this.doF.getByUniqueId(var1);
   }

   public ud at(Entity var1) {
      return this.doF.getByEntity(var1);
   }

   public boolean f(Entity var1) {
      return this.doF.isNpc(var1);
   }

   @Override
   public Iterator<ud> iterator() {
      return this.doF.allNpcs().iterator();
   }
}
