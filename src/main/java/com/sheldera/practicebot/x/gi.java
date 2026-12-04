/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.meta.SkullMeta
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.SkullMeta;

class gi
implements NMSHelper {
    private boolean aTg = false;
    private static final /* synthetic */ String aTh;
    private static final /* synthetic */ String aTi;

    gi(gh gh2) {
        try {
            SkullMeta.class.getMethod(aTh, new Class[0]);
            this.aTg = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public OfflinePlayer a(BlockCommandSender blockCommandSender) {
        Entity entity = lc.getSource(blockCommandSender);
        return entity instanceof OfflinePlayer ? (OfflinePlayer)entity : null;
    }

    @Override
    public String a(SkullMeta skullMeta) {
        ln ln2 = ln.aw(lc.getProfile(skullMeta));
        return ln2 == null ? null : ln2.bMB;
    }

    @Override
    public SpigotUtil$InventoryViewAPI a(Player player, Inventory inventory, String string) {
        return new SpigotUtil$InventoryViewAPI(lc.openAnvilInventory(player, inventory, string));
    }

    @Override
    public void a(String string, SkullMeta skullMeta) {
        GameProfile gameProfile = lc.getProfile(skullMeta);
        if (gameProfile == null) {
            gameProfile = this.aTg ? new GameProfile(skullMeta.getOwnerProfile().getUniqueId(), skullMeta.getOwnerProfile().getName()) : new GameProfile(UUID.randomUUID(), null);
        }
        lc.setProfile(skullMeta, new ln(aTi, string, null).ap(gameProfile));
    }

    @Override
    public void updateInventoryTitle(Player player, SpigotUtil$InventoryViewAPI spigotUtil$InventoryViewAPI, String string) {
        Inventory inventory = spigotUtil$InventoryViewAPI.oH();
        if (inventory.getType() == InventoryType.CRAFTING || inventory.getType() == InventoryType.CREATIVE || inventory.getType() == InventoryType.PLAYER) {
            return;
        }
        lc.updateInventoryTitle(player, spigotUtil$InventoryViewAPI, string);
    }

    static {
        aTh = nL.h("pW+q7kSfvg2P7Zrhn+5P", 456497400);
        aTi = nL.h("3utFCFIHFB0=", 1354565737);
    }
}

