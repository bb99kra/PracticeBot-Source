/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Chunk
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.kS;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Chunk;
import org.bukkit.plugin.Plugin;

@TraitName(value="chunktickettrait")
public class ChunkTicketTrait
extends Trait {
    private kS active;
    private Chunk activeChunk;
    private int ticks;
    private long timeout;
    private static boolean SUPPORT_CHUNK_TICKETS;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public ChunkTicketTrait() {
        super($e$0);
    }

    @Override
    public void onDespawn() {
        if (!SUPPORT_CHUNK_TICKETS) {
            return;
        }
        if (this.activeChunk != null) {
            this.removeTicket(this.activeChunk, this.ticks < 0);
            this.active = null;
            this.activeChunk = null;
            this.ticks = 0;
            this.timeout = System.currentTimeMillis() + 1000L;
        }
    }

    @Override
    public void onRemove() {
        this.onDespawn();
    }

    @Override
    public void onSpawn() {
        if (!SUPPORT_CHUNK_TICKETS) {
            return;
        }
        if (this.npc.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean()).booleanValue()) {
            this.ticks = -1;
        }
        if (this.ticks >= 0 && SpigotUtil.oE()[1] <= 21 && (SpigotUtil.oE().length < 3 || SpigotUtil.oE()[2] <= 8) && this.timeout < System.currentTimeMillis()) {
            this.ticks = 2;
        }
        if (this.ticks != 0) {
            Chunk chunk = this.npc.jw().getLocation().getChunk();
            this.active = new kS(chunk);
            this.activeChunk = chunk;
            this.addTicket(chunk, this.ticks == -1);
        }
    }

    @Override
    public void run() {
        if (this.npc.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean()).booleanValue()) {
            this.ticks = -1;
        } else if (this.ticks < 0) {
            this.ticks = 0;
            this.onDespawn();
            return;
        }
        if (!SUPPORT_CHUNK_TICKETS || this.ticks == 0) {
            return;
        }
        if (--this.ticks == 0) {
            this.onDespawn();
            return;
        }
        if (this.active == null) {
            return;
        }
        Chunk chunk = this.npc.jw().getLocation().getChunk();
        kS kS2 = new kS(chunk);
        if (!kS2.equals(this.active)) {
            if (this.activeChunk != null) {
                this.removeTicket(this.activeChunk, this.ticks < 0);
            }
            this.addTicket(chunk, this.ticks < 0);
            this.active = kS2;
            this.activeChunk = chunk;
        }
    }

    private void addTicket(Chunk chunk, boolean bl2) {
        this.mutateChunkState(() -> {
            chunk.addPluginChunkTicket(NexusCoreAPI.im());
            if (bl2) {
                chunk.setForceLoaded(true);
            }
        });
    }

    private void mutateChunkState(Runnable runnable) {
        if (SpigotUtil.oF()) {
            NexusCoreAPI.in().i(runnable);
        } else {
            runnable.run();
        }
    }

    private void removeTicket(Chunk chunk, boolean bl2) {
        this.mutateChunkState(() -> {
            if (bl2) {
                chunk.setForceLoaded(false);
            }
            chunk.removePluginChunkTicket(NexusCoreAPI.im());
        });
    }

    static {
        $e$0 = nL.h("jxoyr58itssT07IAXLthqw==", 2121931247);
        $e$1 = nL.h("6oGtbhxUQkKstrF2+H7/T0POCV+pJV8=", -1233451063);
        SUPPORT_CHUNK_TICKETS = true;
        try {
            Chunk.class.getMethod($e$1, Plugin.class);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            SUPPORT_CHUNK_TICKETS = false;
        }
    }
}

