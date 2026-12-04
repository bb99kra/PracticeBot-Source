/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 */
package com.sheldera.nexusnpc.api.persistence;

import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

public class LocationPersister$LazilyLoadedLocation
extends Location {
    private UUID aHa;
    private final String aHb;

    public LocationPersister$LazilyLoadedLocation(UUID uUID, String string, double d2, double d3, double d4, float f2, float f3) {
        super(null, d2, d3, d4, f2, f3);
        this.aHa = uUID;
        this.aHb = string;
    }

    public World getWorld() {
        if (super.getWorld() == null) {
            super.setWorld(this.aHb != null ? Bukkit.getWorld((String)this.aHb) : Bukkit.getWorld((UUID)this.aHa));
            if (this.aHa == null && super.getWorld() != null) {
                this.aHa = super.getWorld().getUID();
            }
        }
        return super.getWorld();
    }

    public UUID getWorldUUID() {
        return this.aHa;
    }
}

