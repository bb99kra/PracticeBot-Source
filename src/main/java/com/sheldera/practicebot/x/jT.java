/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.permission.Permission
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jT
extends jO {
    @Persist
    public List<String> permissions = new ArrayList<String>();
    private static final /* synthetic */ String btK;
    private static final /* synthetic */ String btL;
    private static final /* synthetic */ String btM;

    public jT() {
    }

    public jT(List<String> list) {
        this.permissions = list;
    }

    @Override
    public String qF() {
        String string = this.permissions.size() + btK;
        for (int i2 = 0; i2 < this.permissions.size(); ++i2) {
            string = string + btL + this.permissions.get(i2);
            if (i2 != 3) continue;
            string = string + btM;
            break;
        }
        return string;
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        return -1;
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        Permission permission = jT.rI();
        if (permission == null) {
            return jQ.rz();
        }
        return jQ.a(() -> true, () -> {
            for (String string : this.permissions) {
                permission.playerAdd(null, (OfflinePlayer)player, Placeholders.a(string, (OfflinePlayer)player));
            }
        }, () -> {
            for (String string : this.permissions) {
                permission.playerRemove(null, (OfflinePlayer)player, Placeholders.a(string, (OfflinePlayer)player));
            }
        });
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        Permission permission = jT.rI();
        if (permission == null) {
            return jQ.rz();
        }
        return jQ.a(() -> {
            for (String string : this.permissions) {
                if (permission.playerHas(player, Placeholders.a(string, (OfflinePlayer)player))) continue;
                return false;
            }
            return true;
        }, () -> {
            for (String string : this.permissions) {
                permission.playerRemove(null, (OfflinePlayer)player, Placeholders.a(string, (OfflinePlayer)player));
            }
        }, () -> {
            for (String string : this.permissions) {
                permission.playerAdd(null, (OfflinePlayer)player, Placeholders.a(string, (OfflinePlayer)player));
            }
        });
    }

    private static Permission rI() {
        try {
            return Bukkit.getServicesManager().getRegistration(Permission.class) == null ? null : (Permission)Bukkit.getServicesManager().getRegistration(Permission.class).getProvider();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static {
        btK = nL.h("0JmaHKkaTi84IyqG", -817706812);
        btL = nL.h("+Q==", 1777578853);
        btM = nL.h("TbnL", -1895246777);
    }
}

