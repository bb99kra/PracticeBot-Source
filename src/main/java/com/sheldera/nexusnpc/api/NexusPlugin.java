/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NMSHelper;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public interface NexusPlugin
extends Plugin {
    public NPCRegistry a(NPCDataStore var1);

    public NPCRegistry a(String var1, NPCDataStore var2);

    public AsyncChunkCache ia();

    public BehaviorRegistry ib();

    public CommandManager ic();

    public NPCSelector if();

    public ExpressionRegistry ig();

    public LocationLookup ii();

    public NPCRegistry bo(String var1);

    public NMSHelper ij();

    public Iterable<NPCRegistry> ik();

    public NPCRegistry il();

    public ClassLoader iF();

    public TemplateRegistry io();

    public NPCRegistry ip();

    public TraitFactory iq();

    public void iG();

    public void bp(String var1);

    public void b(NPCDataStore var1);
}

