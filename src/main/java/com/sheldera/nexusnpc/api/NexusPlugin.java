package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import org.bukkit.plugin.Plugin;

public interface NexusPlugin extends Plugin {
   NPCRegistry a(NPCDataStore var1);

   NPCRegistry a(String var1, NPCDataStore var2);

   AsyncChunkCache ia();

   BehaviorRegistry ib();

   CommandManager ic();

   NPCSelector npcSelector();

   ExpressionRegistry ig();

   LocationLookup ii();

   NPCRegistry bo(String var1);

   NMSHelper ij();

   Iterable<NPCRegistry> ik();

   NPCRegistry il();

   ClassLoader iF();

   TemplateRegistry io();

   NPCRegistry ip();

   TraitFactory iq();

   void iG();

   void bp(String var1);

   void b(NPCDataStore var1);
}
