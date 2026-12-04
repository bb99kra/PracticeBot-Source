/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.EntityEquipment
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  team.unnamed.mocha.MochaEngine
 *  team.unnamed.mocha.runtime.value.Function
 *  team.unnamed.mocha.runtime.value.MutableObjectBinding
 *  team.unnamed.mocha.runtime.value.NumberValue
 *  team.unnamed.mocha.runtime.value.ObjectValue
 *  team.unnamed.mocha.runtime.value.StringValue
 *  team.unnamed.mocha.runtime.value.Value
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.hI;
import com.sheldera.practicebot.x.hK;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import team.unnamed.mocha.MochaEngine;
import team.unnamed.mocha.runtime.value.Function;
import team.unnamed.mocha.runtime.value.MutableObjectBinding;
import team.unnamed.mocha.runtime.value.NumberValue;
import team.unnamed.mocha.runtime.value.ObjectValue;
import team.unnamed.mocha.runtime.value.StringValue;
import team.unnamed.mocha.runtime.value.Value;

public class hH
implements ExpressionEngine {
    private final MochaEngine<?> bjX = MochaEngine.createStandard();
    private static final /* synthetic */ String bjY;
    private static final /* synthetic */ String bjZ;
    private static final /* synthetic */ String bka;
    private static final /* synthetic */ String bkb;
    private static final /* synthetic */ String bkc;
    private static final /* synthetic */ String bkd;
    private static final /* synthetic */ String bke;
    private static final /* synthetic */ String bkf;
    private static final /* synthetic */ String bkg;
    private static final /* synthetic */ String bkh;
    private static final /* synthetic */ String bki;
    private static final /* synthetic */ String bkj;
    private static final /* synthetic */ String bkk;
    private static final /* synthetic */ String bkl;
    private static final /* synthetic */ String bkm;
    private static final /* synthetic */ String bkn;
    private static final /* synthetic */ String bko;

    @Override
    public CompiledExpression i1(String string) {
        try {
            return new hK(this.bjX.prepareEval(string), this.bjX);
        }
        catch (Exception exception) {
            throw new ExpressionEngine$ExpressionCompileException(bjY + string, exception);
        }
    }

    @Override
    public String jx() {
        return bjZ;
    }

    static ObjectValue au(NPC nPC) {
        MutableObjectBinding mutableObjectBinding = new MutableObjectBinding();
        mutableObjectBinding.set(bka, (Value)((Function)(executionContext, arguments) -> {
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            ItemStack itemStack = hH.a(arguments.next().eval(), 1);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            Inventory inventory = nPC.l(Inventory.class);
            for (ItemStack itemStack2 : inventory.getContents()) {
                if (itemStack2 == null || itemStack2.getType() != itemStack.getType()) continue;
                return NumberValue.of((double)1.0);
            }
            return NumberValue.zero();
        }));
        mutableObjectBinding.set(bkb, (Value)((Function)(executionContext, arguments) -> {
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            ItemStack itemStack = hH.a(arguments.next().eval(), 1);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            int n2 = 0;
            Inventory inventory = nPC.l(Inventory.class);
            for (ItemStack itemStack2 : inventory.getContents()) {
                if (itemStack2 == null || itemStack2.getType() != itemStack.getType()) continue;
                n2 += itemStack2.getAmount();
            }
            return NumberValue.of((double)n2);
        }));
        mutableObjectBinding.set(bkc, (Value)((Function)(executionContext, arguments) -> {
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            int n2 = arguments.length() > 1 ? (int)arguments.next().eval().getAsNumber() : 1;
            ItemStack itemStack = hH.a(arguments.next().eval(), n2);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            Inventory inventory = nPC.l(Inventory.class);
            ItemStack[] itemStackArray = inventory.getContents();
            for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
                if (itemStackArray[i2] != null && itemStackArray[i2].getType() != Material.AIR) continue;
                itemStackArray[i2] = itemStack;
                inventory.setContents(itemStackArray);
                return NumberValue.of((double)1.0);
            }
            return NumberValue.zero();
        }));
        mutableObjectBinding.set(bkd, (Value)((Function)(executionContext, arguments) -> {
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            int n2 = arguments.length() > 1 ? (int)arguments.next().eval().getAsNumber() : 1;
            ItemStack itemStack = hH.a(arguments.next().eval(), n2);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            int n3 = n2;
            Inventory inventory = nPC.l(Inventory.class);
            ItemStack[] itemStackArray = inventory.getContents();
            for (int i2 = 0; i2 < itemStackArray.length && n3 > 0; ++i2) {
                if (itemStackArray[i2] == null || itemStackArray[i2].getType() != itemStack.getType()) continue;
                int n4 = itemStackArray[i2].getAmount();
                if (n4 <= n3) {
                    itemStackArray[i2] = null;
                    n3 -= n4;
                    continue;
                }
                itemStackArray[i2].setAmount(n4 - n3);
                n3 = 0;
            }
            inventory.setContents(itemStackArray);
            return n3 == 0 ? NumberValue.of((double)1.0) : NumberValue.zero();
        }));
        mutableObjectBinding.set(bke, (Value)((Function)(executionContext, arguments) -> {
            if (nPC == null || !nPC.nv()) {
                return NumberValue.zero();
            }
            Inventory inventory = nPC.l(Inventory.class);
            inventory.setContents(new ItemStack[inventory.getContents().length]);
            return NumberValue.of((double)1.0);
        }));
        mutableObjectBinding.set(bkf, (Value)((Function)(executionContext, arguments) -> {
            EntityEquipment entityEquipment;
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            ItemStack itemStack = hH.a(arguments.next().eval(), 1);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            if (nPC.jw() instanceof Player) {
                ((Player)nPC.jw()).getInventory().setItemInMainHand(itemStack);
                return NumberValue.of((double)1.0);
            }
            EntityEquipment entityEquipment2 = entityEquipment = nPC.jw() instanceof LivingEntity ? ((LivingEntity)nPC.jw()).getEquipment() : null;
            if (entityEquipment != null) {
                entityEquipment.setItemInMainHand(itemStack);
                return NumberValue.of((double)1.0);
            }
            return NumberValue.zero();
        }));
        mutableObjectBinding.set(bkg, (Value)((Function)(executionContext, arguments) -> {
            EntityEquipment entityEquipment;
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            ItemStack itemStack = hH.a(arguments.next().eval(), 1);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            if (nPC.jw() instanceof Player) {
                ((Player)nPC.jw()).getInventory().setItemInOffHand(itemStack);
                return NumberValue.of((double)1.0);
            }
            EntityEquipment entityEquipment2 = entityEquipment = nPC.jw() instanceof LivingEntity ? ((LivingEntity)nPC.jw()).getEquipment() : null;
            if (entityEquipment != null) {
                entityEquipment.setItemInOffHand(itemStack);
                return NumberValue.of((double)1.0);
            }
            return NumberValue.zero();
        }));
        mutableObjectBinding.set(bkh, (Value)((Function)(executionContext, arguments) -> {
            EntityEquipment entityEquipment;
            if (nPC == null || !nPC.nv() || arguments.length() < 1) {
                return NumberValue.zero();
            }
            ItemStack itemStack = hH.a(arguments.next().eval(), 1);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            EntityEquipment entityEquipment2 = entityEquipment = nPC.jw() instanceof LivingEntity ? ((LivingEntity)nPC.jw()).getEquipment() : null;
            if (entityEquipment != null) {
                ItemStack itemStack2 = entityEquipment.getItemInMainHand();
                return itemStack2 != null && itemStack2.getType() == itemStack.getType() ? NumberValue.of((double)1.0) : NumberValue.zero();
            }
            return NumberValue.zero();
        }));
        mutableObjectBinding.set(bki, (Value)((Function)(executionContext, arguments) -> {
            EntityEquipment entityEquipment;
            if (nPC == null || !nPC.nv() || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            ItemStack itemStack = hH.a(arguments.next().eval(), 1);
            if (itemStack == null) {
                return NumberValue.zero();
            }
            EntityEquipment entityEquipment2 = entityEquipment = nPC.jw() instanceof LivingEntity ? ((LivingEntity)nPC.jw()).getEquipment() : null;
            if (entityEquipment == null) {
                return NumberValue.zero();
            }
            try {
                EquipmentSlot equipmentSlot = EquipmentSlot.valueOf((String)string.toUpperCase());
                entityEquipment.setItem(equipmentSlot, itemStack);
                return NumberValue.of((double)1.0);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return NumberValue.zero();
            }
        }));
        return mutableObjectBinding;
    }

    static ObjectValue pX() {
        MutableObjectBinding mutableObjectBinding = new MutableObjectBinding();
        mutableObjectBinding.set(bkj, (Value)((Function)(executionContext, arguments) -> {
            if (arguments.length() < 1) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            int n2 = arguments.length() > 1 ? (int)arguments.next().eval().getAsNumber() : 1;
            ItemStack itemStack = SpigotUtil.b(null, string);
            if (n2 > 1) {
                itemStack.setAmount(n2);
            }
            return new hI(itemStack);
        }));
        return mutableObjectBinding;
    }

    static ObjectValue b(Memory memory) {
        MutableObjectBinding mutableObjectBinding = new MutableObjectBinding();
        mutableObjectBinding.set(bkc, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            double d2 = arguments.next().eval().getAsNumber();
            memory.c(string, (Object)d2);
            return NumberValue.of((double)1.0);
        }));
        mutableObjectBinding.set(bkd, (Value)((Function)(executionContext, arguments) -> {
            double d2;
            if (memory == null || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            return memory.e(string, d2 = arguments.next().eval().getAsNumber()) ? NumberValue.of((double)1.0) : NumberValue.zero();
        }));
        mutableObjectBinding.set(bkk, (Value)((Function)(executionContext, arguments) -> {
            int n2;
            if (memory == null || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            return memory.e(string, n2 = (int)arguments.next().eval().getAsNumber()) != null ? NumberValue.of((double)1.0) : NumberValue.zero();
        }));
        mutableObjectBinding.set(bke, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 1) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            memory.p1(string);
            return NumberValue.of((double)1.0);
        }));
        mutableObjectBinding.set(bkl, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 1) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            return NumberValue.of((double)memory.q0(string));
        }));
        mutableObjectBinding.set(bkm, (Value)((Function)(executionContext, arguments) -> {
            int n2;
            if (memory == null || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            Object object = memory.d(string, n2 = (int)arguments.next().eval().getAsNumber());
            if (object instanceof Number) {
                return NumberValue.of((double)((Number)object).doubleValue());
            }
            return NumberValue.zero();
        }));
        mutableObjectBinding.set(bkn, (Value)((Function)(executionContext, arguments) -> {
            double d2;
            if (memory == null || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            return memory.d(string, d2 = arguments.next().eval().getAsNumber()) ? NumberValue.of((double)1.0) : NumberValue.zero();
        }));
        return mutableObjectBinding;
    }

    static ObjectValue c(Memory memory) {
        MutableObjectBinding mutableObjectBinding = new MutableObjectBinding();
        mutableObjectBinding.set(bko, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 2) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            double d2 = arguments.next().eval().getAsNumber();
            memory.a(string, d2);
            return NumberValue.of((double)d2);
        }));
        mutableObjectBinding.set(bkm, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 1) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            double d2 = arguments.length() > 1 ? arguments.next().eval().getAsNumber() : 0.0;
            return NumberValue.of((double)memory.c(string, d2));
        }));
        mutableObjectBinding.set(bka, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 1) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            return memory.has(string) ? NumberValue.of((double)1.0) : NumberValue.zero();
        }));
        mutableObjectBinding.set(bkd, (Value)((Function)(executionContext, arguments) -> {
            if (memory == null || arguments.length() < 1) {
                return NumberValue.zero();
            }
            String string = arguments.next().eval().getAsString();
            memory.n0(string);
            return NumberValue.of((double)1.0);
        }));
        return mutableObjectBinding;
    }

    private static ItemStack a(Value value, int n2) {
        Material material;
        if (value instanceof hI) {
            ItemStack itemStack = ((hI)value).getItemStack();
            if (n2 != itemStack.getAmount()) {
                itemStack = itemStack.clone();
                itemStack.setAmount(n2);
            }
            return itemStack;
        }
        String string = value.getAsString();
        if (string != null && !string.isEmpty() && (material = Material.matchMaterial((String)string)) != null) {
            return new ItemStack(material, n2);
        }
        return null;
    }

    static Value am(Object object) {
        if (object == null) {
            return NumberValue.zero();
        }
        if (object instanceof Value) {
            return (Value)object;
        }
        if (object instanceof Number) {
            return NumberValue.of((double)((Number)object).doubleValue());
        }
        if (object instanceof Boolean) {
            return NumberValue.of((double)((Boolean)object != false ? 1.0 : 0.0));
        }
        if (object instanceof String) {
            return StringValue.of((String)object.toString());
        }
        if (object instanceof ItemStack) {
            return new hI((ItemStack)object);
        }
        return NumberValue.zero();
    }

    static {
        bjY = nL.h("vfd1r5eUU+Uc+JjLOIFrSygY3TXR2l3fVH3ugs17pvPLQWY=", 815728652);
        bjZ = nL.h("BclLMQ5g", -2048437944);
        bka = nL.h("lKkg", -1067960015);
        bkb = nL.h("a9lWqcs=", 1001350603);
        bkc = nL.h("VgaI", -1228202463);
        bkd = nL.h("8ZKCTdqN", 2121398239);
        bke = nL.h("sKQ0NC0=", -1858028274);
        bkf = nL.h("cRPY405NPTg=", 388602695);
        bkg = nL.h("xzTd2XoX4ji2fco=", -1405196991);
        bkh = nL.h("HCzMaU9WAA==", -413671809);
        bki = nL.h("Gy86v6A=", -2060742167);
        bkj = nL.h("2cmf0bE2qMzMVNVFcpI=", 1276756757);
        bkk = nL.h("YGtwexShEB9i", 856133261);
        bkl = nL.h("cPkR2g==", 1380838210);
        bkm = nL.h("pygG", -1026788337);
        bkn = nL.h("nfStBJmo0x8=", 1317778491);
        bko = nL.h("HQaG", -1491997394);
    }
}

