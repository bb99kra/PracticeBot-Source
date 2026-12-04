/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uh;
import com.sheldera.practicebot.x.ui;
import com.sheldera.practicebot.x.up;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public final class ud {
    private final uh doy;
    private final Object doz;
    private final ui doA;
    private final uf doB;

    public ud(uh uh2, Object object) {
        this.doy = Objects.requireNonNull(uh2, "backend");
        this.doz = Objects.requireNonNull(object, "handle");
        this.doA = new ui(this);
        this.doB = Objects.requireNonNull(uh2.navigator(this), "navigator");
    }

    public uh NU() {
        return this.doy;
    }

    public Object NV() {
        return this.doz;
    }

    public ui NW() {
        return this.doA;
    }

    public void despawn() {
        this.doy.despawn(this);
    }

    public Entity jw() {
        return this.doy.getEntity(this);
    }

    public int mY() {
        return this.doy.getId(this);
    }

    public String jx() {
        return this.doy.getName(this);
    }

    public uf NX() {
        return this.doB;
    }

    public Location nr() {
        return this.doy.getStoredLocation(this);
    }

    public <T> T ag(Class<T> clazz) {
        return this.doy.getTrait(this, clazz, true);
    }

    public <T> T ah(Class<T> clazz) {
        return this.doy.getTrait(this, clazz, false);
    }

    public UUID iE() {
        return this.doy.getUniqueId(this);
    }

    public boolean o(Class<?> clazz) {
        return this.doy.hasTrait(this, clazz);
    }

    public boolean nv() {
        return this.doy.isSpawned(this);
    }

    public void s0(String string) {
        this.doy.setName(this, string);
    }

    public void ac(boolean bl2) {
        this.doy.setProtected(this, bl2);
    }

    public void NY() {
        this.doy.useExternalNameplate(this);
    }

    public void NZ() {
        this.doy.resetProviderRotation(this);
    }

    public boolean a(Location location, up up2, Consumer<Entity> consumer) {
        return this.doy.spawn(this, location, up2, consumer);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ud)) return false;
        ud ud2 = (ud)object;
        if (!this.doy.id().equals(ud2.doy.id())) return false;
        if (this.doz != ud2.doz) return false;
        return true;
    }

    public int hashCode() {
        return 31 * this.doy.id().hashCode() + System.identityHashCode(this.doz);
    }
}

