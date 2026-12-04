/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.un;
import com.sheldera.practicebot.x.up;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public interface uh {
    public String id();

    public String pluginName();

    public boolean isReady();

    public void initialize(PracticeBotPlugin var1);

    public List<ud> allNpcs();

    public ud createNpc(EntityType var1, String var2);

    public ud createNpc(EntityType var1, UUID var2, int var3, String var4);

    public ud getById(int var1);

    public ud getByUniqueId(UUID var1);

    public ud getByEntity(Entity var1);

    public boolean isNpc(Entity var1);

    public void deregister(ud var1);

    public ud wrap(Object var1);

    public Entity getEntity(ud var1);

    public int getId(ud var1);

    public String getName(ud var1);

    public void setName(ud var1, String var2);

    public UUID getUniqueId(ud var1);

    public Location getStoredLocation(ud var1);

    public boolean isSpawned(ud var1);

    public boolean spawn(ud var1, Location var2, up var3, Consumer<Entity> var4);

    public void despawn(ud var1);

    public void setProtected(ud var1, boolean var2);

    default public void useExternalNameplate(ud ud2) {
    }

    default public void resetProviderRotation(ud ud2) {
    }

    default public void applyPlayerRotation(Player player, float f2, float f3) {
        player.setRotation(f2, f3);
    }

    public uf navigator(ud var1);

    public boolean hasTrait(ud var1, Class<?> var2);

    public <T> T getTrait(ud var1, Class<T> var2, boolean var3);

    public Object dataGet(ud var1, Object var2);

    public boolean dataHas(ud var1, Object var2);

    public void dataSet(ud var1, Object var2, Object var3, boolean var4);

    public void dataRemove(ud var1, Object var2);

    public CompletableFuture<un> fetchSkin(String var1);

    default public nM bc(ud ud2) {
        return this.getTrait(ud2, nM.class, false);
    }
}

