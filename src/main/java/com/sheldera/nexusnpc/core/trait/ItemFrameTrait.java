/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Rotation
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.ItemFrame
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Rotation;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ItemFrame;
import org.bukkit.inventory.ItemStack;

@TraitName(value="itemframe")
public class ItemFrameTrait
extends Trait {
    @Persist
    private BlockFace facing = BlockFace.NORTH;
    @Persist
    private Boolean fixed;
    @Persist
    private ItemStack item;
    @Persist
    private Rotation rotation = Rotation.NONE;
    @Persist
    private boolean visible = true;
    private static final /* synthetic */ String $e$0;

    public ItemFrameTrait() {
        super($e$0);
    }

    public BlockFace getFacing() {
        return this.facing;
    }

    public Boolean getFixed() {
        return this.fixed;
    }

    public ItemStack getItem() {
        return this.item;
    }

    public Rotation getRotation() {
        return this.rotation;
    }

    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public void onSpawn() {
        if (this.npc.getCosmeticEntity() instanceof ItemFrame) {
            ItemFrame itemFrame = (ItemFrame)this.npc.getCosmeticEntity();
            if (this.rotation != null) {
                itemFrame.setRotation(this.rotation);
            }
            if (this.item != null) {
                itemFrame.setItem(this.item);
            }
            if (this.facing != null) {
                itemFrame.setFacingDirection(this.facing);
            }
            if (this.fixed != null) {
                itemFrame.setFixed(this.fixed.booleanValue());
            } else {
                itemFrame.setFixed(this.npc.nt());
            }
            itemFrame.setVisible(this.visible);
        }
    }

    public void setFacing(BlockFace blockFace) {
        this.facing = blockFace;
        this.onSpawn();
    }

    public void setFixed(boolean bl2) {
        this.fixed = bl2;
        this.onSpawn();
    }

    public void setItem(ItemStack itemStack) {
        this.item = itemStack;
        this.onSpawn();
    }

    public void setRotation(Rotation rotation) {
        this.rotation = rotation;
        this.onSpawn();
    }

    public void setVisible(boolean bl2) {
        this.visible = bl2;
        this.onSpawn();
    }

    static {
        $e$0 = nL.h("Hxoy0SATWX+H", 821383370);
    }
}

