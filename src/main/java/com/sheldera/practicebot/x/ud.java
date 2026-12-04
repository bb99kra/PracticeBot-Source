package com.sheldera.practicebot.x;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public final class ud {
   private final uh doy;
   private final Object doz;
   private final ui doA;
   private final uf doB;

   public ud(uh var1, Object var2) {
      this.doy = Objects.requireNonNull(var1, "backend");
      this.doz = Objects.requireNonNull(var2, "handle");
      this.doA = new ui(this);
      this.doB = Objects.requireNonNull(var1.navigator(this), "navigator");
   }

   public uh NU() {
      return this.doy;
   }

   public Object NV() {
      return this.doz;
   }

   public ui NW() {
      return this.doA;
   }

   public void despawn() {
      this.doy.despawn(this);
   }

   public Entity jw() {
      return this.doy.getEntity(this);
   }

   public int mY() {
      return this.doy.getId(this);
   }

   public String jx() {
      return this.doy.getName(this);
   }

   public uf NX() {
      return this.doB;
   }

   public Location nr() {
      return this.doy.getStoredLocation(this);
   }

   public <T> T ag(Class<T> var1) {
      return this.doy.getTrait(this, var1, true);
   }

   public <T> T ah(Class<T> var1) {
      return this.doy.getTrait(this, var1, false);
   }

   public UUID iE() {
      return this.doy.getUniqueId(this);
   }

   public boolean o(Class<?> var1) {
      return this.doy.hasTrait(this, var1);
   }

   public boolean nv() {
      return this.doy.isSpawned(this);
   }

   public void s0(String var1) {
      this.doy.setName(this, var1);
   }

   public void ac(boolean var1) {
      this.doy.setProtected(this, var1);
   }

   public void NY() {
      this.doy.useExternalNameplate(this);
   }

   public void NZ() {
      this.doy.resetProviderRotation(this);
   }

   public boolean a(Location var1, up var2, Consumer<Entity> var3) {
      return this.doy.spawn(this, var1, var2, var3);
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof ud var2 && this.doy.id().equals(var2.doy.id()) && this.doz == var2.doz;
   }

   @Override
   public int hashCode() {
      return 31 * this.doy.id().hashCode() + System.identityHashCode(this.doz);
   }
}
