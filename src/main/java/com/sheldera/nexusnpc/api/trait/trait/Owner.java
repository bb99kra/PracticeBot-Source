package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

@TraitName("owner")
public class Owner extends Trait {
   @Persist
   private UUID uuid;

   public Owner() {
      super($e$0);
   }

   @Deprecated
   public String getOwner() {
      return this.uuid == null ? $e$1 : this.uuid.toString();
   }

   public UUID getOwnerId() {
      return this.uuid;
   }

   public boolean isOwnedBy(CommandSender var1) {
      if (var1 == null) {
         return false;
      } else {
         return this.uuid == null && var1 instanceof ConsoleCommandSender
            ? true
            : var1.hasPermission($e$2)
               || var1.hasPermission($e$3)
               || this.uuid != null && var1 instanceof OfflinePlayer && ((OfflinePlayer)var1).getUniqueId().equals(this.uuid)
               || this.uuid != null && var1 instanceof Player && ((Player)var1).getUniqueId().equals(this.uuid);
      }
   }

   public boolean isOwnedBy(String var1) {
      return this.uuid == null ? $e$1.equals(var1) : this.uuid != null && this.uuid.toString().equalsIgnoreCase(var1);
   }

   public boolean isOwnedBy(UUID var1) {
      return this.uuid == null ? var1 == null : this.uuid.equals(var1);
   }

   public void setOwner(CommandSender var1) {
      if (var1 instanceof OfflinePlayer) {
         this.uuid = ((OfflinePlayer)var1).getUniqueId();
      } else if (var1 instanceof Player) {
         this.uuid = ((Player)var1).getUniqueId();
      } else {
         this.uuid = null;
      }
   }

   @Deprecated
   public void setOwner(String var1) {
      this.setOwner(var1, null);
   }

   @Deprecated
   public void setOwner(String var1, UUID var2) {
      this.uuid = var2;
   }

   public void setOwner(UUID var1) {
      this.uuid = var1;
   }

   @Override
   public String toString() {
      return $e$4 + this.uuid + $e$5;
   }
}
