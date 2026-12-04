/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AABB
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import java.util.function.Supplier;
import net.minecraft.world.phys.AABB;

public class mH {
    private mH() {
    }

    public static AABB convert(BoundingBox boundingBox) {
        return new AABB(boundingBox.aIr, boundingBox.aIs, boundingBox.aIt, boundingBox.aIo, boundingBox.aIp, boundingBox.aIq);
    }

    public static AABB makeBB(NPC nPC, AABB aABB) {
        return nPC == null || !nPC.mU().b(NPC$Metadata.BOUNDING_BOX_FUNCTION) ? aABB : mH.convert((BoundingBox)((Supplier)nPC.mU().a(NPC$Metadata.BOUNDING_BOX_FUNCTION)).get());
    }

    public static BoundingBox wrap(AABB aABB) {
        return new BoundingBox(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
    }
}

