/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.NexusPlugin;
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
import com.sheldera.practicebot.x.nL;
import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class NexusCoreAPI {
    private static volatile NexusPlugin aoh;
    private static SchedulerAdapter aoi;
    private static final /* synthetic */ String aoj;

    private NexusCoreAPI() {
    }

    public static NPCRegistry a(NPCDataStore nPCDataStore) {
        return NexusCoreAPI.ih().a(nPCDataStore);
    }

    public static NPCRegistry bn(String string) {
        return NexusCoreAPI.ih().a(string, new MemoryNPCDataStore());
    }

    public static NPCRegistry a(String string, NPCDataStore nPCDataStore) {
        return NexusCoreAPI.ih().a(string, nPCDataStore);
    }

    public static AsyncChunkCache ia() {
        return NexusCoreAPI.ih().ia();
    }

    public static BehaviorRegistry ib() {
        return NexusCoreAPI.ih().ib();
    }

    public static CommandManager ic() {
        return NexusCoreAPI.ih().ic();
    }

    public static File ie() {
        return NexusCoreAPI.ih().getDataFolder();
    }

    public static NPCSelector if() {
        return NexusCoreAPI.ih().if();
    }

    public static ExpressionRegistry ig() {
        return NexusCoreAPI.ih().ig();
    }

    private static NexusPlugin ih() {
        if (aoh == null) {
            throw new IllegalStateException(aoj);
        }
        return aoh;
    }

    public static LocationLookup ii() {
        return NexusCoreAPI.ih().ii();
    }

    public static NPCRegistry bo(String string) {
        return NexusCoreAPI.ih().bo(string);
    }

    public static NMSHelper ij() {
        return NexusCoreAPI.ih().ij();
    }

    public static Iterable<NPCRegistry> ik() {
        return NexusCoreAPI.ih().ik();
    }

    public static NPCRegistry il() {
        return NexusCoreAPI.ih().il();
    }

    public static Plugin im() {
        return NexusCoreAPI.ih();
    }

    public static SchedulerAdapter in() {
        if (aoi == null) {
            aoi = SpigotUtil.oF() ? new FoliaScheduler(NexusCoreAPI.im()) : new SpigotScheduler(NexusCoreAPI.im());
        }
        return aoi;
    }

    public static TemplateRegistry io() {
        return NexusCoreAPI.ih().io();
    }

    public static NPCRegistry ip() {
        return NexusCoreAPI.ih().ip();
    }

    public static TraitFactory iq() {
        return NexusCoreAPI.ih().iq();
    }

    public static boolean ir() {
        return aoh != null;
    }

    public static void a(Listener listener) {
        if (Bukkit.getServer() != null && NexusCoreAPI.im() != null) {
            Bukkit.getPluginManager().registerEvents(listener, NexusCoreAPI.im());
        }
    }

    public static void bp(String string) {
        NexusCoreAPI.ih().bp(string);
    }

    public static void a(NexusPlugin nexusPlugin) {
        if (nexusPlugin != null && NexusCoreAPI.ir()) {
            NexusCoreAPI.ih().iG();
        }
        aoh = nexusPlugin;
    }

    public static void shutdown() {
        aoh = null;
        aoi = null;
    }

    static {
        aoj = nL.h("3/guNEtJcDudPe0fwuVCNO4uwgGE", -1039359951);
        aoh = null;
    }
}

