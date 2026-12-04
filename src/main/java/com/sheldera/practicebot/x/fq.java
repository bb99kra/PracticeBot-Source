/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.EntityType
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.practicebot.x.eE;
import com.sheldera.practicebot.x.eG;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

final class fq {
    final Map<eG, List<eE>> aiz = new EnumMap<eG, List<eE>>(eG.class);
    boolean abR = true;
    long aiA;
    String abW;
    final Map<Equipment$EquipmentSlot, ItemStack> aiB = new EnumMap<Equipment$EquipmentSlot, ItemStack>(Equipment$EquipmentSlot.class);
    ChatColor aiC = ChatColor.WHITE;
    boolean aci;
    String OS;
    boolean aiD;
    double acC = -1.0;
    boolean aiE;
    String name;
    float pitch;
    MemoryDataKey aiF;
    boolean aiG;
    String skinName;
    EntityType type = EntityType.PLAYER;
    int aiH = -1;
    final List<String> aiI = new ArrayList<String>();
    String aiJ;
    double aiK;
    double aiL;
    float aiM;
    double aiN;

    fq() {
    }
}

