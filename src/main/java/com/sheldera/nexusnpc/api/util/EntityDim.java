/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import org.bukkit.entity.Entity;

public class EntityDim {
    public final float height;
    public final float width;
    private static final /* synthetic */ String aIA;
    private static final /* synthetic */ String aIB;
    private static final /* synthetic */ String aIC;

    public EntityDim(double d2, double d3) {
        this((float)d2, (float)d3);
    }

    public EntityDim(float f2, float f3) {
        this.width = f2;
        this.height = f3;
    }

    public EntityDim oq() {
        return new EntityDim(this.width, this.height);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        EntityDim entityDim = (EntityDim)object;
        return Double.doubleToLongBits(this.height) == Double.doubleToLongBits(entityDim.height) && Double.doubleToLongBits(this.width) == Double.doubleToLongBits(entityDim.width);
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.height), Float.valueOf(this.width));
    }

    public EntityDim j(float f2) {
        return new EntityDim(this.width * f2, this.height * f2);
    }

    public String toString() {
        return aIA + this.height + aIB + this.width + aIC;
    }

    public static EntityDim a(BoundingBox boundingBox) {
        return new EntityDim(boundingBox.aIo - boundingBox.aIr, boundingBox.aIp - boundingBox.aIs);
    }

    public static EntityDim g(Entity entity) {
        return new EntityDim(entity.getWidth(), entity.getHeight());
    }

    public /* synthetic */ Object clone() {
        return this.oq();
    }

    static {
        aIA = nL.h("CCn2xl0vdRIhUdrjaRvNWEQW", -728679787);
        aIB = nL.h("n5bdOILmh88=", -1445446718);
        aIC = nL.h("Qw==", 467617969);
    }
}

