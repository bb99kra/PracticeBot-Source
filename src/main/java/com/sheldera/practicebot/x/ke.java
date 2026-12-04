/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class ke<T> {
    private final Map<T, Entity> buF = new HashMap<T, Entity>();
    private final NPCRegistry buG = NexusCoreAPI.ip();
    private EntityType type;
    private static final /* synthetic */ String buH;
    private static final /* synthetic */ String buI;
    private static final /* synthetic */ String buJ;

    public ke() {
        this(lp.b(buH, buI, buJ));
    }

    public ke(EntityType entityType) {
        this.type = entityType;
    }

    public Entity a(T t2, Location location) {
        Entity entity = this.a(location.getWorld(), location);
        if (entity == null) {
            return null;
        }
        this.buF.put(t2, entity);
        return entity;
    }

    public void rM() {
        for (Entity entity : this.buF.values()) {
            ((hz)entity).getNPC().mV();
        }
        this.buF.clear();
    }

    public void an(T t2) {
        Entity entity = this.buF.remove(t2);
        if (entity != null) {
            ((hz)entity).getNPC().mV();
        }
    }

    public Entity a(World world, Location location) {
        NPC nPC = this.buG.a(this.type, "");
        nPC.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)false);
        nPC.a(location.clone().add(0.5, 0.0, 0.5), SpawnReason.CREATE);
        return nPC.jw();
    }

    static {
        buH = nL.h("YFKW+IGNgnbYIendBm0=", -1401633243);
        buI = nL.h("qsaM6HDyv0mJ3A==", -813439600);
        buJ = nL.h("YeagtxSWAyi5pGQ=", -1995876182);
    }
}

