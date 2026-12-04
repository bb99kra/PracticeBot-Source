package com.sheldera.nexusnpc.api.trait.trait;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.PermissionUtil;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

@TraitName("playerfilter")
public class PlayerFilter extends Trait {
   @Persist
   private double applyRange = -1.0;
   private final Set<UUID> children = Sets.newHashSet();
   private Function<Player, Boolean> filter;
   @Persist
   private Set<String> groups = null;
   private final Set<UUID> hiddenPlayers = Sets.newHashSet();
   private BiConsumer<Player, Entity> hideFunction;
   @Persist
   private PlayerFilter$Mode mode = PlayerFilter$Mode.DENYLIST;
   @Persist
   private Set<String> permissions = null;
   @Persist
   private Set<UUID> players = null;
   private BiConsumer<Player, Entity> viewFunction;
   private final Set<UUID> viewingPlayers = Sets.newHashSet();

   public PlayerFilter() {
      super($e$0);
   }

   public PlayerFilter(BiConsumer<Player, Entity> var1, BiConsumer<Player, Entity> var2) {
      this();
      this.filter = var1x -> {
         if (this.applyRange != -1.0 && this.npc.nv()) {
            if (var1x.getWorld() != this.npc.jw().getWorld()) {
               return false;
            }

            if (var1x.getLocation().distance(this.npc.jw().getLocation()) > this.applyRange) {
               return false;
            }
         }

         switch (this.mode) {
            case ALLOWLIST:
               if (this.players != null && !this.players.contains(var1x.getUniqueId())
                  || this.groups != null && !PermissionUtil.a(this.groups, var1x)
                  || this.permissions != null && !PermissionUtil.b(this.permissions, var1x)) {
                  return true;
               }
               break;
            case DENYLIST:
               if (this.players != null && this.players.contains(var1x.getUniqueId())
                  || this.groups != null && PermissionUtil.a(this.groups, var1x)
                  || this.permissions != null && PermissionUtil.b(this.permissions, var1x)) {
                  return true;
               }
         }

         return false;
      };
      this.hideFunction = var1;
      this.viewFunction = var2;
   }

   public void addChildNPC(NPC var1) {
      this.children.add(var1.iE());
   }

   public void addGroup(String var1) {
      if (this.groups == null) {
         this.groups = Sets.newHashSet();
      }

      this.groups.add(var1);
      this.recalculate();
   }

   public void addPermission(String var1) {
      if (this.permissions == null) {
         this.permissions = Sets.newHashSet();
      }

      this.permissions.add(var1);
      this.recalculate();
   }

   public void addPlayer(UUID var1) {
      if (this.players == null) {
         this.players = Sets.newHashSet();
      }

      this.players.add(var1);
      this.getSet().add(var1);
      this.recalculate();
   }

   public boolean affectsGroup(String var1) {
      return this.groups.contains(var1);
   }

   public boolean affectsPlayer(UUID var1) {
      return this.players.contains(var1);
   }

   public void clear() {
      this.players = null;
      this.groups = null;
      this.permissions = null;
   }

   public double getApplyRange() {
      return this.applyRange;
   }

   public Set<String> getGroups() {
      return this.groups;
   }

   private Set<UUID> getInverseSet() {
      return this.mode == PlayerFilter$Mode.ALLOWLIST ? this.viewingPlayers : this.hiddenPlayers;
   }

   public Set<String> getPermissions() {
      return this.permissions;
   }

   public Set<UUID> getPlayerUUIDs() {
      return this.players;
   }

   private Set<UUID> getSet() {
      return this.mode == PlayerFilter$Mode.DENYLIST ? this.viewingPlayers : this.hiddenPlayers;
   }

   public boolean isAllowlist() {
      return this.mode == PlayerFilter$Mode.ALLOWLIST;
   }

   public boolean isDenylist() {
      return this.mode == PlayerFilter$Mode.DENYLIST;
   }

   public boolean isHidden(Player var1) {
      return this.filter == null ? false : this.filter.apply(var1);
   }

   @Override
   public void onDespawn() {
      this.hiddenPlayers.clear();
      this.viewingPlayers.clear();
   }

   public boolean onSeenByPlayer(Player var1) {
      if (this.isHidden(var1)) {
         this.hiddenPlayers.add(var1.getUniqueId());
         return true;
      } else {
         this.viewingPlayers.add(var1.getUniqueId());
         return false;
      }
   }

   public void recalculate() {
      NPC[] var1 = this.children.stream().map(NexusCoreAPI.il()::o).filter(var0 -> var0 != null).toArray(NPC[]::new);
      Iterator var2 = this.viewingPlayers.iterator();

      while (var2.hasNext()) {
         UUID var3 = (UUID)var2.next();
         Player var4 = Bukkit.getPlayer(var3);
         if (var4 == null) {
            var2.remove();
         } else if (this.hideFunction != null && this.filter.apply(var4)) {
            this.hideFunction.accept(var4, this.npc.jw());

            for (NPC var8 : var1) {
               this.hideFunction.accept(var4, var8.jw());
            }

            var2.remove();
         }
      }

      var2 = this.hiddenPlayers.iterator();

      while (var2.hasNext()) {
         UUID var10 = (UUID)var2.next();
         Player var11 = Bukkit.getPlayer(var10);
         if (var11 == null) {
            var2.remove();
         } else if (this.viewFunction != null && !this.filter.apply(var11)) {
            this.viewFunction.accept(var11, this.npc.jw());

            for (NPC var15 : var1) {
               this.viewFunction.accept(var11, var15.jw());
            }

            var2.remove();
         }
      }
   }

   public void removeGroup(String var1) {
      if (this.groups != null) {
         this.groups.remove(var1);
      }

      this.recalculate();
   }

   public void removePermission(String var1) {
      if (this.permissions != null) {
         this.permissions.remove(var1);
      }

      this.recalculate();
   }

   public void removePlayer(UUID var1) {
      if (this.players != null) {
         this.players.remove(var1);
      }

      this.getInverseSet().add(var1);
      this.recalculate();
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.a(NPC$NPCUpdate.PACKET)) {
         this.recalculate();
      }
   }

   public void setAllowlist() {
      this.mode = PlayerFilter$Mode.ALLOWLIST;
      this.recalculate();
   }

   public void setApplyRange(double var1) {
      this.applyRange = var1;
      this.recalculate();
   }

   public void setDenylist() {
      this.mode = PlayerFilter$Mode.DENYLIST;
      this.recalculate();
   }

   public void setPlayerFilter(Function<Player, Boolean> var1) {
      this.filter = var1;
      this.recalculate();
   }

   public void setPlayers(Set<UUID> var1) {
      this.players = var1 == null ? null : Sets.newHashSet(var1);
   }
}
