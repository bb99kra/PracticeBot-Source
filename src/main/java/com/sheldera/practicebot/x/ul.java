/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uh;
import java.util.Iterator;
import java.util.UUID;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public final class ul
implements Iterable<ud> {
    private final uh doF;

    ul(uh uh2) {
        this.doF = uh2;
    }

    public ud b(EntityType entityType, String string) {
        return this.doF.createNpc(entityType, string);
    }

    public ud b(EntityType entityType, UUID uUID, int n2, String string) {
        return this.doF.createNpc(entityType, uUID, n2, string);
    }

    public void deregister(ud ud2) {
        this.doF.deregister(ud2);
    }

    public ud getById(int n2) {
        return this.doF.getById(n2);
    }

    public ud getByUniqueId(UUID uUID) {
        return this.doF.getByUniqueId(uUID);
    }

    public ud at(Entity entity) {
        return this.doF.getByEntity(entity);
    }

    public boolean f(Entity entity) {
        return this.doF.isNpc(entity);
    }

    @Override
    public Iterator<ud> iterator() {
        return this.doF.allNpcs().iterator();
    }
}

