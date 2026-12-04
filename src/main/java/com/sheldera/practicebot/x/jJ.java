/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.Damageable
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.Repairable
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Repairable;

public class jJ
extends jO {
    @Persist
    public List<ItemStack> items = new ArrayList<ItemStack>();
    @Persist
    public List<String> metaFilter = new ArrayList<String>();
    @Persist
    public boolean requireUndamaged = true;
    private static boolean bsU;
    private static final /* synthetic */ String bsV;
    private static final /* synthetic */ String bsW;
    private static final /* synthetic */ String bsX;
    private static final /* synthetic */ String bsY;
    private static final /* synthetic */ String bsZ;
    private static final /* synthetic */ String bta;
    private static final /* synthetic */ String btb;
    private static final /* synthetic */ String btc;
    private static final /* synthetic */ String btd;
    private static final /* synthetic */ String bte;
    private static final /* synthetic */ String btf;
    private static final /* synthetic */ String btg;

    public jJ() {
    }

    public jJ(ItemStack ... itemStackArray) {
        this(Arrays.asList(itemStackArray));
    }

    public jJ(List<ItemStack> list) {
        this.m(list);
    }

    private Boolean a(kZ kZ2, int n2) {
        ItemStack[] itemStackArray = kZ2.rd();
        int n3 = 0;
        for (ItemStack itemStack : itemStackArray) {
            if (itemStack != null && itemStack.getType() != Material.AIR) continue;
            ++n3;
        }
        return n3 >= this.items.size() * n2;
    }

    @Override
    public String qF() {
        if (this.items.size() == 1) {
            return this.m(this.items.get(0));
        }
        String string = this.items.size() + bsV;
        for (int i2 = 0; i2 < this.items.size(); ++i2) {
            ItemStack itemStack = this.items.get(i2);
            string = string + bsW + this.m(itemStack);
            if (i2 != 3) continue;
            string = string + bsX;
            break;
        }
        return string;
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        ItemStack[] itemStackArray = kZ2.rd();
        List list = this.items.stream().map(ItemStack::getAmount).collect(Collectors.toList());
        List list2 = this.items.stream().map(itemStack -> 0).collect(Collectors.toList());
        block0: for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            ItemStack itemStack2 = itemStackArray[i2];
            if (itemStack2 == null || itemStack2.getType() == Material.AIR || this.n(itemStack2)) continue;
            for (int i3 = 0; i3 < this.items.size(); ++i3) {
                if (!this.a(this.items.get(i3), itemStack2)) continue;
                list2.set(i3, (Integer)list2.get(i3) + itemStack2.getAmount());
                continue block0;
            }
        }
        return IntStream.range(0, list.size()).map(n2 -> (Integer)list.get(n2) == 0 ? 0 : (Integer)list2.get(n2) / (Integer)list.get(n2)).reduce(Math::min).orElse(0);
    }

    private void a(ItemStack[] itemStackArray, int n2) {
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            List list = this.items.stream().map(ItemStack::clone).collect(Collectors.toList());
            for (n3 = 0; n3 < itemStackArray.length; ++n3) {
                ItemStack itemStack;
                if (list.isEmpty()) {
                    return;
                }
                if (itemStackArray[n3] == null || !itemStackArray[n3].isSimilar(itemStack = (ItemStack)list.get(list.size() - 1)) || itemStackArray[n3].getAmount() >= itemStackArray[n3].getMaxStackSize()) continue;
                int n4 = itemStackArray[n3].getMaxStackSize() - itemStackArray[n3].getAmount();
                if (n4 >= itemStack.getAmount()) {
                    itemStackArray[n3].setAmount(itemStackArray[n3].getAmount() + itemStack.getAmount());
                    list.remove(list.size() - 1);
                    continue;
                }
                itemStackArray[n3].setAmount(itemStackArray[n3].getAmount() + n4);
                itemStack.setAmount(itemStack.getAmount() - n4);
            }
            for (n3 = 0; n3 < itemStackArray.length && !list.isEmpty(); ++n3) {
                if (itemStackArray[n3] != null && itemStackArray[n3].getType() != Material.AIR) continue;
                itemStackArray[n3] = (ItemStack)list.remove(list.size() - 1);
            }
        }
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        return jQ.a(() -> (jj2.rf() || this.a(jj2.rd(), n2, false)) && this.a(kZ2, n2) != false, () -> {
            jj2.e(itemStackArray -> this.a((ItemStack[])itemStackArray, n2, true));
            kZ2.e(itemStackArray -> this.a((ItemStack[])itemStackArray, n2));
        }, () -> {
            jj2.a((ItemStack[] itemStackArray) -> this.a((ItemStack[])itemStackArray, n2), this.items.size() * n2);
            kZ2.e(itemStackArray -> this.a((ItemStack[])itemStackArray, n2, true));
        });
    }

    private boolean a(ItemStack itemStack, ItemStack itemStack2) {
        if (this.metaFilter.size() > 0) {
            itemStack2.setItemMeta(itemStack2.getItemMeta());
        }
        if (Messaging.ow()) {
            Messaging.d(bsY + itemStack + bsZ + itemStack2 + bta + this.metaFilter + btb + itemStack.isSimilar(itemStack2));
        }
        if (itemStack.getType() != itemStack2.getType() || this.metaFilter.size() > 0 && !this.a(itemStack, itemStack2, this.metaFilter)) {
            return false;
        }
        if (this.metaFilter.size() == 0) {
            if (!this.requireUndamaged && itemStack.getItemMeta() instanceof Repairable && itemStack2.getItemMeta() instanceof Repairable) {
                itemStack = itemStack.clone();
                itemStack2 = itemStack2.clone();
                ItemMeta itemMeta = itemStack.getItemMeta();
                ((Repairable)itemMeta).setRepairCost(0);
                itemStack.setItemMeta(itemMeta);
                itemMeta = itemStack2.getItemMeta();
                ((Repairable)itemMeta).setRepairCost(0);
                itemStack2.setItemMeta(itemMeta);
            }
            if (!itemStack.isSimilar(itemStack2)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(ItemStack itemStack, ItemStack itemStack2, List<String> list) {
        Map<String, Object> map = lc.getComponentMap(itemStack);
        Map<String, Object> map2 = lc.getComponentMap(itemStack2);
        for (String string : list) {
            String[] stringArray = string.split(btc);
            Object object = map;
            Object object2 = map2;
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (object == null || object2 == null) {
                    return false;
                }
                if (i2 < stringArray.length - 1 && !(object instanceof Map)) {
                    return false;
                }
                if (i2 < stringArray.length - 1 && !(object2 instanceof Map)) {
                    return false;
                }
                Map<String, Object> map3 = object;
                Map<String, Object> map4 = object2;
                if (!map3.containsKey(stringArray[i2])) {
                    Messaging.g(btd + this.metaFilter + bte + map);
                    return false;
                }
                if (!map4.containsKey(stringArray[i2])) {
                    return false;
                }
                object = map3.get(stringArray[i2]);
                object2 = map4.get(stringArray[i2]);
                if (i2 != stringArray.length - 1 || object.equals(object2)) continue;
                return false;
            }
        }
        return true;
    }

    void m(List<ItemStack> list) {
        this.items = list;
        if (this.metaFilter.size() == 0) {
            return;
        }
        for (ItemStack itemStack : list) {
            this.a(itemStack, itemStack, this.metaFilter);
        }
    }

    private String m(ItemStack itemStack) {
        if (bsU) {
            try {
                return BukkitComponentSerializer.legacy().serialize(Component.text(itemStack.getAmount() + btf).append(Component.translatable().key(itemStack.getTranslationKey())));
            }
            catch (NullPointerException nullPointerException) {
                // empty catch block
            }
        }
        return itemStack.getAmount() + btf + lp.a(itemStack.getType());
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        return jQ.a(() -> (jj2.rf() || jj2.aH(this.items.size() * n2)) && this.a(kZ2.rd(), n2, false), () -> {
            jj2.a((ItemStack[] itemStackArray) -> this.a((ItemStack[])itemStackArray, n2), this.items.size() * n2);
            kZ2.e(itemStackArray -> this.a((ItemStack[])itemStackArray, n2, true));
        }, () -> {
            jj2.e(itemStackArray -> this.a((ItemStack[])itemStackArray, n2, true));
            kZ2.e(itemStackArray -> this.a((ItemStack[])itemStackArray, n2));
        });
    }

    private boolean a(ItemStack[] itemStackArray, int n3, boolean bl2) {
        List list = this.items.stream().map(itemStack -> itemStack.getAmount() * n3).collect(Collectors.toList());
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            ItemStack itemStack2 = itemStackArray[i2];
            if (itemStack2 == null || itemStack2.getType() == Material.AIR || this.n(itemStack2)) continue;
            itemStack2 = itemStack2.clone();
            for (int i3 = 0; i3 < this.items.size() && itemStack2 != null; ++i3) {
                int n4;
                ItemStack itemStack3 = this.items.get(i3);
                if ((Integer)list.get(i3) <= 0 || !this.a(itemStack3, itemStack2)) continue;
                int n5 = (Integer)list.get(i3);
                int n6 = n4 = itemStack2.getAmount() > n5 ? n5 : itemStack2.getAmount();
                if (itemStack2.getAmount() == n4) {
                    itemStack2 = null;
                } else {
                    itemStack2.setAmount(itemStack2.getAmount() - n4);
                }
                if (bl2) {
                    itemStackArray[i2] = itemStack2 == null ? null : itemStack2.clone();
                }
                list.set(i3, n5 - n4);
            }
        }
        return list.stream().collect(Collectors.summingInt(n2 -> n2)) <= 0;
    }

    private boolean n(ItemStack itemStack) {
        if (!this.requireUndamaged) {
            return false;
        }
        if (SpigotUtil.oG()) {
            return itemStack.getItemMeta() instanceof Damageable && ((Damageable)itemStack.getItemMeta()).getDamage() != 0;
        }
        return itemStack.getType().getMaxDurability() != 0 && itemStack.getDurability() != 0;
    }

    static {
        bsV = nL.h("7eYmK3MB", -1707124201);
        bsW = nL.h("Cw==", 1362246791);
        bsX = nL.h("DUkV", 1891063204);
        bsY = nL.h("XQ51APESmzwsBJeYi8+R1XcbLMBQ2sI=", 927881285);
        bsZ = nL.h("Pt0S7w==", -472113101);
        bta = nL.h("CFU=", 2089739654);
        btb = nL.h("EV0=", 1073144291);
        btc = nL.h("WO0=", 223802628);
        btd = nL.h("ZRUZMEE4NF6yrIxGF2mDpeFeTPzN0SPHw/EoaJRWLoFyP2bKPxJB+c6JiSYfvUE1HP7f95R9OGqNRQSNRdWKnJu1ECOpoNw2WHLU", -1063255528);
        bte = nL.h("qsdsSMme5ORH9hDWtzNVQqg=", 2033267060);
        btf = nL.h("KA==", -184507675);
        btg = nL.h("s/fohbw3HwZ8lMo/+YHQ46VYRVLQ68c=", -1687729381);
        bsU = true;
        try {
            Class.forName(btg);
        }
        catch (ClassNotFoundException classNotFoundException) {
            bsU = false;
        }
    }
}

