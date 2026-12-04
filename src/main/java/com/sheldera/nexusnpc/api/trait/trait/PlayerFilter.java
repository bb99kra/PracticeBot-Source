/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter$Mode;
import com.sheldera.nexusnpc.api.util.PermissionUtil;
import com.sheldera.practicebot.x.nL;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

@TraitName(value="playerfilter")
public class PlayerFilter
extends Trait {
    @Persist
    private double applyRange = -1.0;
    private final Set<UUID> children = Sets.newHashSet();
    private Function<Player, Boolean> filter;
    @Persist
    private Set<String> groups = null;
    private final Set<UUID> hiddenPlayers = Sets.newHashSet();
    private BiConsumer<Player, Entity> hideFunction;
    @Persist
    private PlayerFilter$Mode mode = PlayerFilter$Mode.DENYLIST;
    @Persist
    private Set<String> permissions = null;
    @Persist
    private Set<UUID> players = null;
    private BiConsumer<Player, Entity> viewFunction;
    private final Set<UUID> viewingPlayers = Sets.newHashSet();
    private static final /* synthetic */ String $e$0;

    public PlayerFilter() {
        super($e$0);
    }

    public PlayerFilter(BiConsumer<Player, Entity> biConsumer, BiConsumer<Player, Entity> biConsumer2) {
        this();
        this.filter = player -> {
            if (this.applyRange != -1.0 && this.npc.nv()) {
                if (player.getWorld() != this.npc.jw().getWorld()) {
                    return false;
                }
                if (player.getLocation().distance(this.npc.jw().getLocation()) > this.applyRange) {
                    return false;
                }
            }
            switch (this.mode.ordinal()) {
                case 1: {
                    if (!(this.players != null && this.players.contains(player.getUniqueId()) || this.groups != null && PermissionUtil.a(this.groups, player) == true) && (this.permissions == null || !PermissionUtil.b(this.permissions, (Entity)player))) break;
                    return true;
                }
                case 0: {
                    if (!(this.players != null && !this.players.contains(player.getUniqueId()) || this.groups != null && PermissionUtil.a(this.groups, player) == false) && (this.permissions == null || PermissionUtil.b(this.permissions, (Entity)player))) break;
                    return true;
                }
            }
            return false;
        };
        this.hideFunction = biConsumer;
        this.viewFunction = biConsumer2;
    }

    public void addChildNPC(NPC nPC) {
        this.children.add(nPC.iE());
    }

    public void addGroup(String string) {
        if (this.groups == null) {
            this.groups = Sets.newHashSet();
        }
        this.groups.add(string);
        this.recalculate();
    }

    public void addPermission(String string) {
        if (this.permissions == null) {
            this.permissions = Sets.newHashSet();
        }
        this.permissions.add(string);
        this.recalculate();
    }

    public void addPlayer(UUID uUID) {
        if (this.players == null) {
            this.players = Sets.newHashSet();
        }
        this.players.add(uUID);
        this.getSet().add(uUID);
        this.recalculate();
    }

    public boolean affectsGroup(String string) {
        return this.groups.contains(string);
    }

    public boolean affectsPlayer(UUID uUID) {
        return this.players.contains(uUID);
    }

    public void clear() {
        this.players = null;
        this.groups = null;
        this.permissions = null;
    }

    public double getApplyRange() {
        return this.applyRange;
    }

    public Set<String> getGroups() {
        return this.groups;
    }

    private Set<UUID> getInverseSet() {
        return this.mode == PlayerFilter$Mode.ALLOWLIST ? this.viewingPlayers : this.hiddenPlayers;
    }

    public Set<String> getPermissions() {
        return this.permissions;
    }

    public Set<UUID> getPlayerUUIDs() {
        return this.players;
    }

    private Set<UUID> getSet() {
        return this.mode == PlayerFilter$Mode.DENYLIST ? this.viewingPlayers : this.hiddenPlayers;
    }

    public boolean isAllowlist() {
        return this.mode == PlayerFilter$Mode.ALLOWLIST;
    }

    public boolean isDenylist() {
        return this.mode == PlayerFilter$Mode.DENYLIST;
    }

    public boolean isHidden(Player player) {
        return this.filter == null ? false : this.filter.apply(player);
    }

    @Override
    public void onDespawn() {
        this.hiddenPlayers.clear();
        this.viewingPlayers.clear();
    }

    public boolean onSeenByPlayer(Player player) {
        if (this.isHidden(player)) {
            this.hiddenPlayers.add(player.getUniqueId());
            return true;
        }
        this.viewingPlayers.add(player.getUniqueId());
        return false;
    }

    public void recalculate() {
        Player player;
        UUID uUID;
        NPC[] nPCArray = (NPC[])this.children.stream().map(NexusCoreAPI.il()::o).filter(nPC -> nPC != null).toArray(NPC[]::new);
        Iterator<UUID> iterator = this.viewingPlayers.iterator();
        while (iterator.hasNext()) {
            uUID = iterator.next();
            player = Bukkit.getPlayer((UUID)uUID);
            if (player == null) {
                iterator.remove();
                continue;
            }
            if (this.hideFunction == null || !this.filter.apply(player).booleanValue()) continue;
            this.hideFunction.accept(player, this.npc.jw());
            for (NPC nPC2 : nPCArray) {
                this.hideFunction.accept(player, nPC2.jw());
            }
            iterator.remove();
        }
        iterator = this.hiddenPlayers.iterator();
        while (iterator.hasNext()) {
            uUID = iterator.next();
            player = Bukkit.getPlayer((UUID)uUID);
            if (player == null) {
                iterator.remove();
                continue;
            }
            if (this.viewFunction == null || this.filter.apply(player).booleanValue()) continue;
            this.viewFunction.accept(player, this.npc.jw());
            for (NPC nPC2 : nPCArray) {
                this.viewFunction.accept(player, nPC2.jw());
            }
            iterator.remove();
        }
    }

    public void removeGroup(String string) {
        if (this.groups != null) {
            this.groups.remove(string);
        }
        this.recalculate();
    }

    public void removePermission(String string) {
        if (this.permissions != null) {
            this.permissions.remove(string);
        }
        this.recalculate();
    }

    public void removePlayer(UUID uUID) {
        if (this.players != null) {
            this.players.remove(uUID);
        }
        this.getInverseSet().add(uUID);
        this.recalculate();
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !this.npc.a(NPC$NPCUpdate.PACKET)) {
            return;
        }
        this.recalculate();
    }

    public void setAllowlist() {
        this.mode = PlayerFilter$Mode.ALLOWLIST;
        this.recalculate();
    }

    public void setApplyRange(double d2) {
        this.applyRange = d2;
        this.recalculate();
    }

    public void setDenylist() {
        this.mode = PlayerFilter$Mode.DENYLIST;
        this.recalculate();
    }

    public void setPlayerFilter(Function<Player, Boolean> function) {
        this.filter = function;
        this.recalculate();
    }

    public void setPlayers(Set<UUID> set) {
        this.players = set == null ? null : Sets.newHashSet(set);
    }

    static {
        $e$0 = nL.h("hQp1ICwffi1luH1L", 2069428848);
    }
}

