/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

@TraitName(value="forcefieldtrait")
public class ForcefieldTrait
extends Trait {
    @Persist
    private Double height;
    @Persist
    private Double strength;
    @Persist
    private Double verticalStrength;
    @Persist
    private Double width;
    private static final /* synthetic */ String $e$0;

    public ForcefieldTrait() {
        super($e$0);
    }

    public double getHeight() {
        return this.height == null ? this.npc.jw().getHeight() : this.height.doubleValue();
    }

    public Double getConfiguredHeight() {
        return this.height;
    }

    public Double getConfiguredStrength() {
        return this.strength;
    }

    public Double getConfiguredVerticalStrength() {
        return this.verticalStrength;
    }

    public Double getConfiguredWidth() {
        return this.width;
    }

    public double getStrength() {
        return this.strength == null ? 0.1 : this.strength;
    }

    public double getVerticalStrength() {
        return this.verticalStrength == null ? 0.0 : this.verticalStrength;
    }

    public double getWidth() {
        return this.width == null ? this.npc.jw().getWidth() : this.width.doubleValue();
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        double d2 = this.getHeight();
        double d3 = this.getWidth();
        double d4 = this.getStrength();
        double d5 = this.getVerticalStrength();
        Location location = this.npc.jw().getLocation();
        for (Player player : NexusCoreAPI.ii().a(this.npc.jw(), new double[]{location.getX() - d3 / 1.9, location.getY(), location.getZ() - d3 / 1.9}, new double[]{location.getX() + d3 / 1.9, location.getY() + d2, location.getZ() + d3 / 1.9})) {
            NexusCoreAPI.in().b((Entity)player, () -> {
                if (!player.isOnline()) {
                    return;
                }
                Location location2 = player.getLocation();
                if (location2.getWorld() != location.getWorld() || location2.getX() < location.getX() - d3 / 1.9 || location2.getX() > location.getX() + d3 / 1.9 || location2.getY() < location.getY() || location2.getY() > location.getY() + d2 || location2.getZ() < location.getZ() - d3 / 1.9 || location2.getZ() > location.getZ() + d3 / 1.9) {
                    return;
                }
                Vector vector = location2.clone().subtract(location).toVector();
                if (vector.isZero()) {
                    return;
                }
                vector = vector.normalize().setY(d5);
                player.setVelocity(player.getVelocity().add(vector.multiply(d4)));
            });
        }
    }

    public void setHeight(Double d2) {
        this.height = d2;
    }

    public void setStrength(Double d2) {
        this.strength = d2;
    }

    public void setVerticalStrength(Double d2) {
        this.verticalStrength = d2;
    }

    public void setWidth(Double d2) {
        this.width = d2;
    }

    static {
        $e$0 = nL.h("IVcKIb8O0GvNBLg8+RD/", -1200563555);
    }
}

