/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.ItemDisplay
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.Transformation
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Transformation;
import org.joml.Vector3d;

public class iL
extends iN {
    private static final /* synthetic */ String boM;
    private static final /* synthetic */ String boN;

    @Override
    public iI qr() {
        return new iL();
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        Matcher matcher = HologramTrait.ITEM_MATCHER.matcher(string);
        matcher.find();
        Material material = SpigotUtil.oG() ? Material.matchMaterial((String)matcher.group(1), (boolean)false) : Material.matchMaterial((String)matcher.group(1));
        ItemStack itemStack = new ItemStack(material, 1);
        NPC nPC2 = this.qy().a(EntityType.ITEM_DISPLAY, "", itemStack);
        nPC2.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, false);
        if (matcher.group(2) != null) {
            String string2 = matcher.group(2).substring(1);
            for (ChatColor chatColor : ChatColor.values()) {
                if (!string2.equalsIgnoreCase(chatColor.name())) continue;
                nPC2.l(ScoreboardTrait.class).setColor(chatColor);
                return nPC2;
            }
            ItemStack itemStack2 = Bukkit.getItemFactory().createItemStack(material + boM + string2 + boN);
            nPC2.k(() -> itemStack2.clone());
        }
        return nPC2;
    }

    @Override
    public void a(NPC nPC, Vector3d vector3d) {
        ItemDisplay itemDisplay = (ItemDisplay)this.boT.jw();
        Transformation transformation = itemDisplay.getTransformation();
        transformation.getTranslation().y = (float)vector3d.y + 0.1f;
        itemDisplay.setTransformation(transformation);
        if (this.boT.jw().getVehicle() == null) {
            lc.mount(nPC.jw(), this.boT.jw());
        }
    }

    @Override
    public void k(NPC nPC, String string) {
        this.text = string;
    }

    static {
        boM = nL.h("Yw==", -1882886985);
        boN = nL.h("6w==", -394600406);
    }
}

