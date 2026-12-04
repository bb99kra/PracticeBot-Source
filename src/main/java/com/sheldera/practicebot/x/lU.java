/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AxisAlignedBB
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import java.util.function.Supplier;
import net.minecraft.world.phys.AxisAlignedBB;

public class lU {
    private lU() {
    }

    public static AxisAlignedBB convert(BoundingBox boundingBox) {
        return new AxisAlignedBB(boundingBox.aIr, boundingBox.aIs, boundingBox.aIt, boundingBox.aIo, boundingBox.aIp, boundingBox.aIq);
    }

    public static AxisAlignedBB makeBB(NPC nPC, AxisAlignedBB axisAlignedBB) {
        return nPC == null || !nPC.mU().b(NPC$Metadata.BOUNDING_BOX_FUNCTION) ? axisAlignedBB : lU.convert((BoundingBox)((Supplier)nPC.mU().a(NPC$Metadata.BOUNDING_BOX_FUNCTION)).get());
    }

    public static BoundingBox wrap(AxisAlignedBB axisAlignedBB) {
        return new BoundingBox(axisAlignedBB.a, axisAlignedBB.b, axisAlignedBB.c, axisAlignedBB.d, axisAlignedBB.e, axisAlignedBB.f);
    }
}

