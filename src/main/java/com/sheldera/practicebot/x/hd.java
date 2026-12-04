package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.event.NPCSelectEvent;
import com.sheldera.nexusnpc.api.event.NexusGetSelectedNPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.Directional;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;

public class hd implements NPCSelector, Listener {
   private UUID bfT;
   private final Plugin bfU;

   public hd(Plugin var1) {
      this.bfU = var1;
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   @Override
   public void k(CommandSender var1) {
      if (var1 instanceof ConsoleCommandSender) {
         this.bfT = null;
      } else if (var1 instanceof Metadatable) {
         this.b((Metadatable)var1);
      }
   }

   @Override
   public NPC l(CommandSender var1) {
      NexusGetSelectedNPCEvent var2 = new NexusGetSelectedNPCEvent(var1);
      Bukkit.getPluginManager().callEvent(var2);
      if (var2.lK() != null) {
         return var2.lK();
      } else if (var1 instanceof Player) {
         return this.a((Player)var1);
      } else if (var1 instanceof BlockCommandSender) {
         return this.a(((BlockCommandSender)var1).getBlock());
      } else if (var1 instanceof ConsoleCommandSender) {
         return this.bfT == null ? null : NexusCoreAPI.il().o(this.bfT);
      } else {
         return null;
      }
   }

   private NPC a(Metadatable var1) {
      List var2 = var1.getMetadata(bfV);
      if (var2.size() == 0) {
         return null;
      } else if (((MetadataValue)var2.get(0)).value() == null) {
         var1.removeMetadata(bfV, this.bfU);
         return null;
      } else {
         return NexusCoreAPI.il().o((UUID)((MetadataValue)var2.get(0)).value());
      }
   }

   @EventHandler
   private void onNPCRemove(NPCRemoveEvent var1) {
      NPC var2 = var1.getNPC();
      List var3 = var2.mU().l1(bfW);
      if (var3 != null) {
         for (String var5 : var3) {
            if (var5.equals(bfX)) {
               this.bfT = null;
            } else if (var5.startsWith(bfY)) {
               String[] var6 = var5.substring(1).split(bfZ);
               World var7 = Bukkit.getWorld(var6[0]);
               if (var7 != null) {
                  Block var8 = var7.getBlockAt(Integer.parseInt(var6[1]), Integer.parseInt(var6[2]), Integer.parseInt(var6[3]));
                  this.b(var8);
               }
            } else {
               this.b(Bukkit.getPlayer(UUID.fromString(var5)));
            }
         }

         var2.mU().n0(bfW);
      }
   }

   @EventHandler
   private void onNPCRightClick(NPCRightClickEvent var1) {
      Player var2 = var1.kY();
      NPC var3 = var1.getNPC();
      List var4 = var2.getMetadata(bfV);
      if ((var4 == null || var4.size() == 0 || ((MetadataValue)var4.get(0)).asInt() != var3.mY())
         && lp.e(var2, gw.SELECTION_ITEM.asString())
         && var3.l(Owner.class).isOwnedBy(var2)) {
         var2.removeMetadata(bfV, this.bfU);
         this.d(var2, var3);
         if (!gw.SELECTION_MESSAGE.asString().isEmpty()) {
            Messaging.a(var2, gw.SELECTION_MESSAGE.asString(), var3);
         }

         var1.y(true);
      }
   }

   private void b(Metadatable var1) {
      if (var1 != null) {
         var1.removeMetadata(bfV, this.bfU);
      }
   }

   @Override
   public void d(CommandSender var1, NPC var2) {
      Object var3 = (List)var2.mU().l1(bfW);
      if (var3 == null) {
         var3 = new ArrayList();
         var2.mU().a(bfW, var3);
      }

      if (var1 instanceof Player var4) {
         this.a(var2, var4);
         var3.add(var4.getUniqueId().toString());
         gR.s(var4);
      } else if (var1 instanceof BlockCommandSender) {
         Block var5 = ((BlockCommandSender)var1).getBlock();

         while (var5 != null) {
            this.a(var2, var5);
            var3.add(this.f(var5));
            if (var5.getBlockData() instanceof Directional) {
               var5 = var5.getRelative(((Directional)var5.getBlockData()).getFacing());
               if (!var5.getType().name().contains(bga)) {
                  var5 = null;
               }
            } else {
               var5 = null;
            }
         }
      } else if (var1 instanceof ConsoleCommandSender) {
         this.bfT = var2.iE();
         var3.add(bfX);
      }

      Bukkit.getPluginManager().callEvent(new NPCSelectEvent(var2, var1));
   }

   private void a(NPC var1, Metadatable var2) {
      if (var2.hasMetadata(bfV)) {
         var2.removeMetadata(bfV, this.bfU);
      }

      var2.setMetadata(bfV, new FixedMetadataValue(this.bfU, var1.iE()));
   }

   private String f(Block var1) {
      return '@' + var1.getWorld().getName() + bfZ + Integer.toString(var1.getX()) + bfZ + Integer.toString(var1.getY()) + bfZ + Integer.toString(var1.getZ());
   }
}
