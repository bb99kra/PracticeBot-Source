/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.iX;
import com.sheldera.practicebot.x.iZ;
import com.sheldera.practicebot.x.lp;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class iY {
    final iX bpA;
    private volatile int t = -1;
    private Supplier<Float> bpB = () -> Float.valueOf(0.0f);
    private Supplier<Float> bpC = this.bpB;
    final /* synthetic */ RotationTrait bpD;

    public iY(RotationTrait rotationTrait, iX iX2) {
        this.bpD = rotationTrait;
        this.bpA = iX2;
    }

    public float qG() {
        return this.bpB.get().floatValue();
    }

    public float qH() {
        switch (RotationTrait.access$000(this.bpD).jw().getType()) {
            case PHANTOM: {
                return lp.o(this.bpC.get().floatValue() + 45.0f);
            }
            case ENDER_DRAGON: {
                return lp.o(this.bpC.get().floatValue() - 180.0f);
            }
        }
        return this.bpC.get().floatValue();
    }

    public boolean isActive() {
        return this.bpA.boG || this.t >= 0;
    }

    public void clear() {
        this.t = -1;
    }

    public void l(Entity entity) {
        this.n(entity instanceof LivingEntity ? ((LivingEntity)entity).getEyeLocation() : entity.getLocation());
    }

    public void n(Location location) {
        this.t = 0;
        this.bpB = this.bpA.lockPitch ? () -> ((Location)this.bpD.getEyeLocation()).getPitch() : () -> {
            Location location2 = this.bpD.getEyeLocation();
            double d2 = location.getX() - location2.getX();
            double d3 = location.getY() - location2.getY();
            double d4 = location.getZ() - location2.getZ();
            double d5 = Math.sqrt((float)(d2 * d2 + d4 * d4));
            return Float.valueOf((float)(-Math.toDegrees(Math.atan2(d3, d5))));
        };
        this.bpC = () -> {
            Location location2 = this.bpD.getEyeLocation();
            return Float.valueOf((float)Math.toDegrees(Math.atan2(location.getZ() - location2.getZ(), location.getX() - location2.getX())) - 90.0f);
        };
    }

    public void a(float f2, float f3) {
        this.t = 0;
        this.bpC = () -> Float.valueOf(f2);
        this.bpB = this.bpA.lockPitch ? () -> ((Location)this.bpD.getEyeLocation()).getPitch() : () -> Float.valueOf(f3);
    }

    public void a(iZ iZ2) {
        if (!this.isActive()) {
            return;
        }
        float f2 = iZ2.bpE = this.bpA.immediate ? this.qH() : lp.o(this.bpA.a(this.t, iZ2.bpE, this.qH()));
        if (!this.bpA.headOnly) {
            float f3 = lp.o(iZ2.bpE - 20.0f);
            float f4 = lp.o(iZ2.bpE + 20.0f);
            if (f4 < 0.0f && f3 > 0.0f) {
                float f5 = f4;
                f4 = f3;
                f3 = f5;
            }
            boolean bl2 = false;
            float f6 = lp.o(iZ2.bodyYaw);
            if (f4 > 0.0f && f3 < 0.0f) {
                bl2 = f6 >= f4 || f6 <= f3;
            } else {
                boolean bl3 = bl2 = f6 >= f3 && f6 <= f4;
            }
            if (!bl2) {
                iZ2.bodyYaw = Math.abs(f6 - f3) > Math.abs(f6 - f4) ? f4 : f3;
            }
        }
        iZ2.pitch = this.bpA.immediate ? this.qG() : this.bpA.b(this.t, iZ2.pitch, this.qG());
        ++this.t;
        if (this.bpA.linkedBody) {
            iZ2.bodyYaw = iZ2.bpE;
        }
        if ((double)(Math.abs(iZ2.pitch - this.qG()) + Math.abs(iZ2.bpE - this.qH())) < 0.1) {
            this.t = -1;
            if (!this.bpA.headOnly) {
                iZ2.bodyYaw = iZ2.bpE;
            }
        }
        iZ2.j(this.bpA.filter);
    }
}

