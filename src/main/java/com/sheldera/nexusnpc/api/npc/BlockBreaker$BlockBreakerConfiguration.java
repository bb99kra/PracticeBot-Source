/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.npc;

import java.util.function.BiConsumer;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

public class BlockBreaker$BlockBreakerConfiguration {
    private BiConsumer<Block, ItemStack> aFb = Block::breakNaturally;
    private Runnable aFc;
    private ItemStack aFd;
    private float aFe = 1.0f;
    private double radius = 0.0;

    public BiConsumer<Block, ItemStack> ng() {
        return this.aFb;
    }

    public void a(BiConsumer<Block, ItemStack> biConsumer) {
        this.aFb = biConsumer;
    }

    public float nh() {
        return this.aFe;
    }

    public BlockBreaker$BlockBreakerConfiguration i(float f2) {
        this.aFe = f2;
        return this;
    }

    public Runnable ni() {
        return this.aFc;
    }

    public BlockBreaker$BlockBreakerConfiguration h(Runnable runnable) {
        this.aFc = runnable;
        return this;
    }

    public ItemStack nj() {
        return this.aFd;
    }

    public BlockBreaker$BlockBreakerConfiguration e(ItemStack itemStack) {
        this.aFd = itemStack;
        return this;
    }

    public double nk() {
        return this.radius;
    }

    public BlockBreaker$BlockBreakerConfiguration o(double d2) {
        this.radius = d2;
        return this;
    }
}

