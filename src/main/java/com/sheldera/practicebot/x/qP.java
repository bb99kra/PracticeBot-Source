/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.permissions.Permission
 *  org.bukkit.permissions.PermissionAttachment
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nO;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.plugin.Plugin;

public final class qP {
    private static final String cLf = "practicebot-anticheat-permissions";
    private static final Set<String> cLg = Set.of("angleguard.bypass", "angleguard.bypass.*", "angleguard.exempt", "angleguard.ignore");
    private final PracticeBotPlugin cLh;
    private final nO cLi;
    private final AtomicBoolean cLj = new AtomicBoolean();

    public qP(PracticeBotPlugin practiceBotPlugin, nO nO2) {
        this.cLh = practiceBotPlugin;
        this.cLi = nO2;
    }

    public void m0(Player player) {
        Object object22;
        if (player == null) {
            return;
        }
        PermissionAttachment permissionAttachment = this.m1(player);
        if (permissionAttachment == null) {
            permissionAttachment = player.addAttachment((Plugin)this.cLh);
            player.setMetadata(cLf, (MetadataValue)new FixedMetadataValue((Plugin)this.cLh, (Object)permissionAttachment));
        }
        for (Object object22 : Set.copyOf(permissionAttachment.getPermissions().keySet())) {
            permissionAttachment.unsetPermission((String)object22);
        }
        if (!this.cLi.xN()) {
            player.recalculatePermissions();
            return;
        }
        Plugin plugin = this.Hp();
        object22 = new LinkedHashSet();
        if (plugin != null) {
            Bukkit.getPluginManager().getPermissions().forEach(arg_0 -> qP.a((Set)object22, arg_0));
        }
        Set<String> set = qP.a(this.cLi.xO(), (Collection<String>)object22, plugin != null);
        for (String object3 : set) {
            permissionAttachment.setPermission(object3, true);
        }
        player.recalculatePermissions();
        if (plugin != null && this.cLj.compareAndSet(false, true)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String string : set) {
                if (player.hasPermission(string)) continue;
                linkedHashSet.add(string);
            }
            if (linkedHashSet.isEmpty()) {
                this.cLh.getLogger().info("AngleGuard detected; verified " + set.size() + " bot exemption permission(s).");
            } else {
                this.cLh.getLogger().warning("AngleGuard bot exemption verification failed for: " + String.join((CharSequence)", ", linkedHashSet));
            }
        }
    }

    static Set<String> a(Collection<String> collection, Collection<String> collection2, boolean bl2) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        if (collection != null) {
            collection.stream().filter(string -> string != null && !string.isBlank()).map(string -> string.trim().toLowerCase(Locale.ROOT)).forEach(linkedHashSet::add);
        }
        if (linkedHashSet.isEmpty()) {
            linkedHashSet.addAll(cLg);
        }
        if (bl2 && collection2 != null) {
            collection2.stream().filter(qP::dJ).map(string -> string.toLowerCase(Locale.ROOT)).forEach(linkedHashSet::add);
        }
        return linkedHashSet;
    }

    static boolean dJ(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        boolean bl2 = string2.startsWith("angleguard.") || string2.startsWith("angle.guard.") || string2.startsWith("ag.");
        boolean bl3 = string2.contains("bypass") || string2.contains("exempt") || string2.contains("ignore");
        return bl2 && bl3;
    }

    private PermissionAttachment m1(Player player) {
        for (MetadataValue metadataValue : player.getMetadata(cLf)) {
            Object object;
            if (metadataValue.getOwningPlugin() != this.cLh || !((object = metadataValue.value()) instanceof PermissionAttachment)) continue;
            PermissionAttachment permissionAttachment = (PermissionAttachment)object;
            return permissionAttachment;
        }
        return null;
    }

    private Plugin Hp() {
        for (Plugin plugin : Bukkit.getPluginManager().getPlugins()) {
            String string = plugin.getName().replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT);
            if (!string.contains("angleguard")) continue;
            return plugin;
        }
        return null;
    }

    private static /* synthetic */ void a(Set set, Permission permission) {
        set.add(permission.getName());
    }
}

