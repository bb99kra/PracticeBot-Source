/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.Persistable;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.UUID;
import java.util.function.Function;
import org.bukkit.entity.Player;

public class iX
implements Persistable,
Cloneable {
    public Function<Player, Boolean> filter;
    @Persist
    boolean headOnly;
    @Persist
    boolean immediate;
    @Persist
    boolean linkedBody;
    @Persist
    boolean lockPitch;
    @Persist
    private float maxPitchPerTick = 10.0f;
    @Persist
    private float maxYawPerTick = 40.0f;
    volatile boolean boG = false;
    private float[] bpo = new float[]{-180.0f, 180.0f};
    public Collection<UUID> bpp;
    private float[] bpq = new float[]{-180.0f, 180.0f};
    private static final /* synthetic */ String bpr;
    private static final /* synthetic */ String bps;
    private static final /* synthetic */ String bpt;
    private static final /* synthetic */ String bpu;
    private static final /* synthetic */ String bpv;
    private static final /* synthetic */ String bpw;
    private static final /* synthetic */ String bpx;
    private static final /* synthetic */ String bpy;
    private static final /* synthetic */ String bpz;

    public boolean ab(Player player) {
        return this.filter.apply(player);
    }

    public iX qE() {
        try {
            return (iX)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            return null;
        }
    }

    public String qF() {
        if (this.immediate) {
            return bpr;
        }
        return bps + (this.headOnly ? bpt : "") + bpu + this.maxPitchPerTick + bpv + this.maxYawPerTick + bpw;
    }

    public iX k(Function<Player, Boolean> function) {
        this.filter = function;
        return this;
    }

    public iX al(boolean bl2) {
        this.headOnly = bl2;
        return this;
    }

    public iX am(boolean bl2) {
        this.immediate = bl2;
        return this;
    }

    public iX an(boolean bl2) {
        this.linkedBody = bl2;
        return this;
    }

    @Override
    public void load(DataKey dataKey) {
        String[] stringArray;
        if (dataKey.A(bpx)) {
            stringArray = dataKey.getString(bpx).split(bpy);
            this.bpq = new float[]{Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1])};
        }
        if (dataKey.A(bpz)) {
            stringArray = dataKey.getString(bpz).split(bpy);
            this.bpo = new float[]{Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1])};
        }
    }

    public iX ao(boolean bl2) {
        this.lockPitch = bl2;
        return this;
    }

    public iX k(float f2) {
        this.maxPitchPerTick = f2;
        return this;
    }

    public iX l(float f2) {
        this.maxYawPerTick = f2;
        return this;
    }

    public iX ap(boolean bl2) {
        this.boG = bl2;
        return this;
    }

    public iX a(float[] fArray) {
        this.bpo = fArray;
        return this;
    }

    public float a(int n2, float f2, float f3) {
        float f4 = this.a(f2, f3, this.maxYawPerTick);
        return lp.a(f4, this.bpq[0], this.bpq[1], 360.0f);
    }

    public float b(int n2, float f2, float f3) {
        float f4 = this.a(f2, f3, this.maxPitchPerTick);
        return lp.a(f4, this.bpo[0], this.bpo[1], 360.0f);
    }

    private float a(float f2, float f3, float f4) {
        float f5 = lp.o(f3 - f2);
        return f2 + RotationTrait.clamp(f5, -f4, f4);
    }

    @Override
    public void save(DataKey dataKey) {
        if (this.bpo[0] != -180.0f || this.bpo[1] != 180.0f) {
            dataKey.setString(bpz, this.bpo[0] + bpy + this.bpo[1]);
        } else {
            dataKey.B(bpz);
        }
        if (this.bpq[0] != -180.0f || this.bpq[1] != 180.0f) {
            dataKey.setString(bpx, this.bpq[0] + bpy + this.bpq[1]);
        } else {
            dataKey.B(bpx);
        }
    }

    public iX f(Collection<UUID> collection) {
        this.bpp = collection;
        this.filter = player -> collection.contains(player.getUniqueId());
        return this;
    }

    public iX a(UUID ... uUIDArray) {
        return this.f(Sets.newHashSet((Object[])uUIDArray));
    }

    public iX b(float[] fArray) {
        this.bpq = fArray;
        return this;
    }

    public /* synthetic */ Object clone() {
        return this.qE();
    }

    static {
        bpr = nL.h("TiOOb55oO9+mY1OOeSJzgzjOpIXQi3iRmFd7Xh7RvEA+J1tL", 2073614846);
        bps = nL.h("Pk8J2OGb9A==", -423129251);
        bpt = nL.h("tlbWUoId", 11544470);
        bpu = nL.h("aTUgDRVv0zipBj4/UF79fkYFdQ==", 2110591486);
        bpv = nL.h("q2GszHI/dKhSA/H2W0D5VdKN4oSeGge+2kw=", -1882382210);
        bpw = nL.h("Th8GJchWnsoGHkUwLDQUvas4TXz1GfDTPtw=", -1869149603);
        bpx = nL.h("ruIryG87JNs=", -2140996069);
        bpy = nL.h("hQ==", 631792787);
        bpz = nL.h("4Lu4I+L5OJ+jRg==", -1818544786);
    }
}

