/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.meta.SkullMeta
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nL;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.SkullMeta;

public class oa
implements NMSHelper {
    private static final /* synthetic */ String csW;

    public oa(PracticeBotPlugin practiceBotPlugin) {
    }

    @Override
    public OfflinePlayer a(BlockCommandSender blockCommandSender) {
        return null;
    }

    @Override
    public String a(SkullMeta skullMeta) {
        return null;
    }

    @Override
    public SpigotUtil.InventoryViewAPI a(Player player, Inventory inventory, String string) {
        throw new UnsupportedOperationException(csW);
    }

    @Override
    public void a(String string, SkullMeta skullMeta) {
    }

    @Override
    public void updateInventoryTitle(Player player, SpigotUtil.InventoryViewAPI inventoryViewAPI, String string) {
        throw new UnsupportedOperationException(csW);
    }

    static {
        csW = nL.h("Vsp6ErTNRRoWb3SQCcJQcipeBWLpSWZC/tCQAzS5wrzNWBNsLhM/SbQmhDrtQm551vM6VWGF1bkPiA==", 165248229);
    }
}

