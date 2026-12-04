/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;

public abstract class ha
implements hb {
    private Entity bfM;
    private static final /* synthetic */ String bfN;
    private static final /* synthetic */ String bfO;
    private static final /* synthetic */ String bfP;
    private static final /* synthetic */ String bfQ;

    @Override
    public void create(Location location, NPC nPC) {
        this.bfM = this.createEntity(location, nPC);
        if (nPC != null) {
            this.bfM.setMetadata(bfN, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)true));
            this.bfM.setMetadata(bfO, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)nPC.mY()));
            this.bfM.setMetadata(bfP, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)nPC.mX()));
        }
    }

    protected abstract Entity createEntity(Location var1, NPC var2);

    @Override
    public void die() {
        if (this.bfM == null) {
            return;
        }
        this.bfM.removeMetadata(bfN, NexusCoreAPI.im());
        this.bfM.removeMetadata(bfO, NexusCoreAPI.im());
        this.bfM.removeMetadata(bfP, NexusCoreAPI.im());
        this.bfM = null;
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bfM;
    }

    @Override
    public void remove() {
        block11: {
            if (this.bfM == null) {
                return;
            }
            Entity entity = this.bfM;
            try {
                if (entity instanceof Player) {
                    block10: {
                        try {
                            lc.removeFromWorld(entity);
                        }
                        catch (IllegalStateException illegalStateException) {
                            if (this.a(illegalStateException)) break block10;
                            throw illegalStateException;
                        }
                    }
                    try {
                        lc.remove(entity);
                        break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        if (!this.a(illegalStateException)) {
                            throw illegalStateException;
                        }
                        break block11;
                    }
                }
                entity.remove();
            }
            finally {
                entity.removeMetadata(bfN, NexusCoreAPI.im());
                entity.removeMetadata(bfO, NexusCoreAPI.im());
                entity.removeMetadata(bfP, NexusCoreAPI.im());
                this.bfM = null;
            }
        }
    }

    private boolean a(IllegalStateException illegalStateException) {
        String string = illegalStateException.getMessage();
        return string != null && string.contains(bfQ);
    }

    @Override
    public void spawn(Location location, Consumer<Boolean> consumer) {
        lc.addEntityToWorld(this.bfM, CreatureSpawnEvent.SpawnReason.CUSTOM, consumer);
    }

    static {
        bfN = nL.h("gSXm", -2072625033);
        bfO = nL.h("AdrJtJvZ", 745776658);
        bfP = nL.h("UW2Dzm0/VtM=", 1704691170);
        bfQ = nL.h("zqLmh9IT0Bm91RM8LeqXf3rcjqT6DrxiKLVlYkLwx99TtmgPJ+W7gw==", 664311324);
    }
}

