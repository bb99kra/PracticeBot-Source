package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ja {
   @Persist("")
   String name;
   @Persist(
      nG = true
   )
   final List<je> pages = new ArrayList<>();
   @Persist(
      nG = true
   )
   jj storage = new jj();
   @Persist
   private String title;
   @Persist
   private jn type = jn.DEFAULT;
   @Persist
   private String viewPermission;

   private ja() {
   }

   public ja(String var1) {
      this.name = var1;
   }

   public boolean c(NPC var1, CommandSender var2) {
      return var2.hasPermission(bpF) || var2.hasPermission(bpG) || var2.hasPermission(bpH + this.jx()) || var1 != null && var1.l(Owner.class).isOwnedBy(var2);
   }

   public boolean ac(Player var1) {
      return this.viewPermission != null && !var1.hasPermission(this.viewPermission)
         ? false
         : gw.SHOP_GLOBAL_VIEW_PERMISSION.asString().isEmpty() || var1.hasPermission(gw.SHOP_GLOBAL_VIEW_PERMISSION.asString());
   }

   public void a(jj var1, Player var2) {
      if (this.ac(var2)) {
         if (this.pages.size() == 0) {
            Messaging.c(var2, bpI);
         } else {
            lr.d(this.jx(), var2);
            if (this.type == jn.TRADER) {
               NexusCoreAPI.a(new jm(this, var1, var2));
            } else if (!lu.open(this, var1, var2)) {
               InventoryMenu.c(new jl(this, var1, var2)).c(var2);
            }
         }
      }
   }

   public void display(Player var1) {
      this.a(this.storage, var1);
   }

   public void a(ShopTrait var1, Player var2) {
      InventoryMenu.c(new jh(var1, this)).c(var2);
   }

   public String jx() {
      return this.name == null ? "" : this.name;
   }

   public Optional<NPC> qK() {
      if (this.name.contains(bpJ)) {
         try {
            UUID var1 = UUID.fromString(this.name);
            return Optional.ofNullable(NexusCoreAPI.il().o(var1));
         } catch (IllegalArgumentException var2) {
         }
      }

      return Optional.empty();
   }

   public je aD(int var1) {
      while (this.pages.size() <= var1) {
         this.pages.add(new je(var1));
      }

      return this.pages.get(var1);
   }

   public List<je> qL() {
      return this.pages;
   }

   public String qM() {
      return this.viewPermission;
   }

   public jn qN() {
      return this.type == null ? (this.type = jn.DEFAULT) : this.type;
   }

   public String getTitle() {
      return this.title == null ? "" : this.title;
   }

   public void g0(int var1) {
      for (int var2 = 0; var2 < this.pages.size(); var2++) {
         if (this.pages.get(var2).index == var1) {
            this.pages.remove(var2--);
            var1 = -1;
         } else if (var1 == -1) {
            this.pages.get(var2).index--;
         }
      }
   }

   public void aO(String var1) {
      this.viewPermission = var1;
      if (this.viewPermission != null && this.viewPermission.isEmpty()) {
         this.viewPermission = null;
      }
   }

   public void a(jn var1) {
      this.type = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }
}
