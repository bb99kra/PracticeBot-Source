/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.DyeColor
 *  org.bukkit.Material
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Sheep
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.material.Dye
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.SheepTrait;
import com.sheldera.nexusnpc.core.trait.WoolColor;
import com.sheldera.practicebot.x.gU;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sheep;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.Dye;

public class gZ
implements gU {
    private static final /* synthetic */ String bfH;
    private static final /* synthetic */ String bfI;
    private static final /* synthetic */ String bfJ;
    private static final /* synthetic */ String bfK;
    private static final /* synthetic */ String bfL;

    @Override
    public void k(Player player, NPC nPC) {
        ItemStack itemStack = player.getInventory().getItemInHand();
        Sheep sheep = (Sheep)nPC.jw();
        if (itemStack.getType() == Material.SHEARS) {
            Messaging.b((CommandSender)player, nPC.l(SheepTrait.class).toggleSheared() ? bfH : bfI, nPC.jx());
        } else if (itemStack.getType() != null && itemStack.getType().name().contains(bfJ)) {
            Dye dye = (Dye)itemStack.getData();
            if (sheep.getColor() == dye.getColor()) {
                return;
            }
            DyeColor dyeColor = dye.getColor();
            nPC.l(WoolColor.class).setColor(dyeColor);
            Messaging.b((CommandSender)player, bfK, nPC.jx(), lp.a(dyeColor));
            itemStack.setAmount(itemStack.getAmount() - 1);
        } else {
            nPC.l(WoolColor.class).setColor(DyeColor.WHITE);
            Messaging.b((CommandSender)player, bfK, nPC.jx(), bfL);
        }
        player.getInventory().setItemInHand(itemStack);
    }

    static {
        bfH = nL.h("9p9RmzvwkLPDgcQKt+RyB/ltMNdidZp8LHXGSJ2JdL9oVxdRTWU=", 880800957);
        bfI = nL.h("G9j9wDQvBUX4y6wmgG9A/vslJzzDzcvTkmlhMgw12os8wepxqA4yE/ba", -715568711);
        bfJ = nL.h("aqJoon/Fyw==", 675425610);
        bfK = nL.h("j0bVSDIyi4JDDRCz5bohPu4idyUqcE1K5EeMNozXQFYTbe4vb6dnC5A=", 1377268276);
        bfL = nL.h("XprG4fc=", 330271579);
    }
}

