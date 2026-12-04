/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.entity.Entity;

@TraitName(value="mounttrait")
public class MountTrait
extends Trait {
    private UUID currentMount;
    @Persist(value="mountedon")
    private UUID uuid;
    private static final /* synthetic */ String $e$0;

    public MountTrait() {
        super($e$0);
    }

    public void checkMounted() {
        if (this.uuid == null || this.uuid.equals(this.currentMount)) {
            return;
        }
        NPC nPC = NexusCoreAPI.il().o(this.uuid);
        if (nPC != null && nPC.nv()) {
            lc.mount(nPC.jw(), this.npc.jw());
            this.currentMount = this.uuid;
        }
    }

    public UUID getMountedOn() {
        return this.currentMount;
    }

    @Override
    public void onDespawn() {
        if (this.currentMount != null) {
            this.npc.jw().leaveVehicle();
            this.currentMount = null;
        }
    }

    @Override
    public void onRemove() {
        this.onDespawn();
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        Entity entity = lc.getVehicle(this.npc.jw());
        if (entity == null && this.currentMount != null) {
            this.currentMount = null;
        } else if (entity instanceof hz) {
            this.setMountedOn(((hz)entity).getNPC().iE());
        }
        this.checkMounted();
    }

    public void setMountedOn(UUID uUID) {
        this.uuid = uUID;
        if (this.npc.nv()) {
            this.checkMounted();
        }
    }

    public void unmount() {
        if (this.currentMount == null) {
            return;
        }
        this.onDespawn();
        this.uuid = null;
    }

    static {
        $e$0 = nL.h("7yU1R3YaLNclJA==", -510990996);
    }
}

