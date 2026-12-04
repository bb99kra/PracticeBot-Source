package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Event.Result;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class gT extends gR {
   private InventoryMenu aCH;
   private final NPC bfm;
   private final Player bfn;
   private static final Map<EntityType, Class<? extends InventoryMenuPage>> bfo = Maps.newEnumMap(EntityType.class);
   private static final Map<EntityType, gU> bfp = Maps.newEnumMap(EntityType.class);

   public gT(Player var1, NPC var2) {
      this.bfn = var1;
      this.bfm = var2;
   }

   @Override
   public void pw() {
      if (!bfo.containsKey(this.bfm.jw().getType()) && bfp.containsKey(this.bfm.jw().getType())) {
         Messaging.b(this.bfn, bfr);
      } else {
         HashMap var1 = new HashMap();
         var1.put(bfq, this.bfm);
         this.aCH = InventoryMenu.b(bfo.getOrDefault(this.bfm.jw().getType(), gV.class), var1);
         this.aCH.c(this.bfn);
      }
   }

   @Override
   public void px() {
      if (this.aCH != null) {
         this.aCH.close();
         this.aCH = null;
      } else {
         Messaging.b(this.bfn, bfs);
      }
   }

   @EventHandler
   public void onInventoryClick(InventoryClickEvent var1) {
      if (this.aCH != null && var1.getWhoClicked().equals(this.bfn)) {
         this.aCH.onInventoryClick(var1);
      }
   }

   @EventHandler
   public void onInventoryClick(InventoryDragEvent var1) {
      if (this.aCH != null && var1.getWhoClicked().equals(this.bfn)) {
         this.aCH.onInventoryDrag(var1);
      }
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (this.aCH != null && var1.getPlayer().equals(this.bfn)) {
         this.aCH.onInventoryClose(var1);
         gR.s((Player)var1.getPlayer());
      }
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent var1) {
      if (var1.getAction() == Action.RIGHT_CLICK_AIR && var1.getPlayer().equals(this.bfn)) {
         var1.setUseItemInHand(Result.DENY);
      }
   }

   @EventHandler
   public void onPlayerInteractEntity(PlayerInteractEntityEvent var1) {
      if (this.bfm.nv() && this.aCH == null && var1.getPlayer().equals(this.bfn) && !lp.a(var1) && this.bfm.equals(NexusCoreAPI.il().e(var1.getRightClicked()))
         )
       {
         gU var2 = bfp.get(this.bfm.jw().getType());
         var2.k(var1.getPlayer(), this.bfm);
         var1.setCancelled(true);
      }
   }

   static {
      bfo.put(EntityType.PIG, gY.class);

      try {
         bfo.put(EntityType.valueOf(bft), gY.class);
      } catch (IllegalArgumentException var2) {
      }

      bfo.put(EntityType.ENDERMAN, gS.class);
      bfp.put(EntityType.SHEEP, new gZ());
      bfp.put(EntityType.HORSE, new gX());

      for (EntityType var1 : lp.g(bfu, bfv, bfw, bfx, bfy, bfz, bfA)) {
         bfp.put(var1, new gX());
      }
   }
}
