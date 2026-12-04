package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.npc.MemoryNPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerAdapter;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.FoliaScheduler;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.SpigotScheduler;
import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public final class NexusCoreAPI {
   private static volatile NexusPlugin aoh = null;
   private static SchedulerAdapter aoi;

   private NexusCoreAPI() {
   }

   public static NPCRegistry a(NPCDataStore var0) {
      return ih().a(var0);
   }

   public static NPCRegistry bn(String var0) {
      return ih().a(var0, new MemoryNPCDataStore());
   }

   public static NPCRegistry a(String var0, NPCDataStore var1) {
      return ih().a(var0, var1);
   }

   public static AsyncChunkCache ia() {
      return ih().ia();
   }

   public static BehaviorRegistry ib() {
      return ih().ib();
   }

   public static CommandManager ic() {
      return ih().ic();
   }

   public static File ie() {
      return ih().getDataFolder();
   }

   public static NPCSelector npcSelector() {
      return ih().npcSelector();
   }

   public static ExpressionRegistry ig() {
      return ih().ig();
   }

   private static NexusPlugin ih() {
      if (aoh == null) {
         throw new IllegalStateException(aoj);
      } else {
         return aoh;
      }
   }

   public static LocationLookup ii() {
      return ih().ii();
   }

   public static NPCRegistry bo(String var0) {
      return ih().bo(var0);
   }

   public static NMSHelper ij() {
      return ih().ij();
   }

   public static Iterable<NPCRegistry> ik() {
      return ih().ik();
   }

   public static NPCRegistry il() {
      return ih().il();
   }

   public static Plugin im() {
      return ih();
   }

   public static SchedulerAdapter in() {
      if (aoi == null) {
         if (SpigotUtil.oF()) {
            aoi = new FoliaScheduler(im());
         } else {
            aoi = new SpigotScheduler(im());
         }
      }

      return aoi;
   }

   public static TemplateRegistry io() {
      return ih().io();
   }

   public static NPCRegistry ip() {
      return ih().ip();
   }

   public static TraitFactory iq() {
      return ih().iq();
   }

   public static boolean ir() {
      return aoh != null;
   }

   public static void a(Listener var0) {
      if (Bukkit.getServer() != null && im() != null) {
         Bukkit.getPluginManager().registerEvents(var0, im());
      }
   }

   public static void bp(String var0) {
      ih().bp(var0);
   }

   public static void a(NexusPlugin var0) {
      if (var0 != null && ir()) {
         ih().iG();
      }

      aoh = var0;
   }

   public static void shutdown() {
      aoh = null;
      aoi = null;
   }
}
