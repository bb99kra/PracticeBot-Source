/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.Path
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nD;
import java.util.Iterator;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.util.Vector;

public class nE
implements Iterator<Vector> {
    Node bVK;
    int dB;
    final /* synthetic */ int bZW;
    final /* synthetic */ Path bZX;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    nE(nD nD2, int n2, Path path) {
        this.bZW = n2;
        this.bZX = path;
        this.bVK = this.bZW > 0 ? this.bZX.getNode(0) : null;
        this.dB = 0;
    }

    @Override
    public boolean hasNext() {
        return this.bVK != null;
    }

    @Override
    public Vector next() {
        Node node = this.bVK;
        this.bVK = this.dB + 1 < this.bZW ? this.bZX.getNode(++this.dB) : null;
        return new Vector(node.x, node.y, node.z);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

