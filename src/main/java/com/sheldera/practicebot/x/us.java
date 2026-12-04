/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.MemoryNPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.gv;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.hT;
import com.sheldera.practicebot.x.hh;
import com.sheldera.practicebot.x.if;
import com.sheldera.practicebot.x.jA;
import com.sheldera.practicebot.x.jB;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lg;
import com.sheldera.practicebot.x.lk;
import com.sheldera.practicebot.x.ur;
import com.sheldera.practicebot.x.ut;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public final class us {
    private final List<NPCRegistry> doL = new ArrayList<NPCRegistry>();
    private final Map<String, NPCRegistry> doM = new LinkedHashMap<String, NPCRegistry>();
    private final PracticeBotPlugin doN;
    private AsyncChunkCache aRt;
    private NPCDataStore doO;
    private LocationLookup aRx;
    private NPCRegistry doP;
    private lk doQ;
    private jB aRF;
    private hT aOk;
    private NPCRegistry aRJ;
    private ut doR;
    private boolean enabled;

    public us(PracticeBotPlugin practiceBotPlugin) {
        this.doN = practiceBotPlugin;
    }

    public void fR() {
        if (this.enabled) {
            return;
        }
        lg.sS();
        NexusCoreAPI.a(this.doN);
        try {
            File file = new File(this.doN.getDataFolder(), "npc-engine");
            us.i(file);
            new gv(file);
            lc.sG();
            this.aRF = new jA(this.doN);
            Bukkit.getOnlinePlayers().forEach(this.aRF::addPlayer);
            this.doR = new ut(this.doN, this.aRF);
            Bukkit.getPluginManager().registerEvents((Listener)this.doR, (Plugin)this.doN);
            this.doO = new MemoryNPCDataStore();
            this.doP = new hh(this.doO, this.doN, "practicebot");
            this.aRJ = new hh(new MemoryNPCDataStore(), this.doN, "practicebot-temporary");
            this.aRx = new LocationLookup(this.doP);
            this.aRx.a((Plugin)this.doN, 0L, 5L);
            this.doQ = new lk();
            this.doQ.a((Plugin)this.doN, 0L, 1L);
            this.aOk = new hT();
            Bukkit.getPluginManager().registerEvents((Listener)new ur(this), (Plugin)this.doN);
            this.enabled = true;
        }
        catch (Throwable throwable) {
            RuntimeException runtimeException;
            this.fQ();
            if (throwable instanceof RuntimeException) {
                RuntimeException runtimeException2 = (RuntimeException)throwable;
                runtimeException = runtimeException2;
            } else {
                runtimeException = new IllegalStateException("Could not start embedded NPC engine", throwable);
            }
            throw runtimeException;
        }
    }

    static void i(File file) {
        File file2 = new File(file, "runtime");
        if (!file2.exists() && !file2.mkdirs()) {
            throw new IllegalStateException("Could not create embedded NPC runtime folder");
        }
        File file3 = new File(file2, "engine.yml");
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file3);
        String string = "entity-defaults.enable-scoreboard-teams";
        String string2 = "npc.default.enable-scoreboard-teams";
        boolean bl2 = yamlConfiguration.contains(string) && !yamlConfiguration.getBoolean(string, true);
        boolean bl3 = yamlConfiguration.contains(string2);
        if (bl2 && !bl3) {
            return;
        }
        yamlConfiguration.set(string, (Object)false);
        yamlConfiguration.set(string2, null);
        try {
            yamlConfiguration.save(file3);
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Could not disable embedded NPC scoreboard teams", iOException);
        }
    }

    public void fQ() {
        if (this.doP != null && !Bukkit.isStopping()) {
            this.doP.b(DespawnReason.RELOAD);
        }
        if (this.aRJ != null && !Bukkit.isStopping()) {
            this.aRJ.b(DespawnReason.RELOAD);
        }
        for (NPCRegistry nPCRegistry : this.doM.values()) {
            if (Bukkit.isStopping()) continue;
            nPCRegistry.b(DespawnReason.RELOAD);
        }
        for (NPCRegistry nPCRegistry : this.doL) {
            if (Bukkit.isStopping()) continue;
            nPCRegistry.b(DespawnReason.RELOAD);
        }
        if (this.doQ != null) {
            us.a(this.doQ);
            this.doQ = null;
        }
        if (this.aRx != null) {
            us.a(this.aRx);
        }
        if (this.aRt != null) {
            this.aRt.shutdown();
            this.aRt = null;
        }
        if (this.aRF != null) {
            this.aRF.close();
            this.aRF = null;
        }
        if.shutdown();
        hQ.qg();
        lc.shutdown();
        NexusCoreAPI.shutdown();
        this.doL.clear();
        this.doM.clear();
        this.doO = null;
        this.aRx = null;
        this.doP = null;
        this.aOk = null;
        this.aRJ = null;
        this.doR = null;
        this.enabled = false;
    }

    public NPCRegistry c(NPCDataStore nPCDataStore) {
        hh hh2 = new hh(nPCDataStore, this.doN, "practicebot-anonymous-" + String.valueOf(UUID.randomUUID()));
        this.doL.add(hh2);
        return hh2;
    }

    public NPCRegistry b(String string, NPCDataStore nPCDataStore) {
        hh hh2 = new hh(nPCDataStore, this.doN, string);
        this.doM.put(string, hh2);
        return hh2;
    }

    public AsyncChunkCache ia() {
        if (this.aRt == null) {
            this.aRt = new AsyncChunkCache(this.doN, Runtime.getRuntime().availableProcessors() > 12 ? 4 : 2, gw.NEXUS_PATHFINDER_ASYNC_CHUNK_CACHE_TTL.asDuration().toMillis());
        }
        return this.aRt;
    }

    public LocationLookup ii() {
        return this.aRx;
    }

    public NPCRegistry eI(String string) {
        if (this.doP != null && this.doP.jx().equals(string)) {
            return this.doP;
        }
        return this.doM.get(string);
    }

    public Iterable<NPCRegistry> Oc() {
        ArrayList<NPCRegistry> arrayList = new ArrayList<NPCRegistry>();
        if (this.doP != null) {
            arrayList.add(this.doP);
        }
        arrayList.addAll(this.doM.values());
        arrayList.addAll(this.doL);
        if (this.aRJ != null) {
            arrayList.add(this.aRJ);
        }
        return arrayList;
    }

    public NPCRegistry Od() {
        return this.doP;
    }

    PracticeBotPlugin Nf() {
        return this.doN;
    }

    public NPCRegistry Oe() {
        return this.aRJ;
    }

    public TraitFactory iq() {
        return this.doR;
    }

    public hT Of() {
        return this.aOk;
    }

    public jB pc() {
        return this.aRF;
    }

    public void eJ(String string) {
        this.doM.remove(string);
    }

    public void d(NPCDataStore nPCDataStore) {
        if (nPCDataStore == null) {
            throw new IllegalArgumentException("store must not be null");
        }
        if (this.doP != null && !Bukkit.isStopping()) {
            this.doP.b(DespawnReason.RELOAD);
        }
        this.doO = nPCDataStore;
        this.doP = new hh(this.doO, this.doN, "practicebot");
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    private static void a(SchedulerRunnable schedulerRunnable) {
        try {
            schedulerRunnable.cancel();
        }
        catch (IllegalStateException illegalStateException) {
            // empty catch block
        }
    }
}

