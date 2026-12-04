/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.constant.Constable;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$BossBar;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$1;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BossBar
extends BukkitFacet$BossBar {
    private static final Class<?> CLASS_CRAFT_BOSS_BAR;
    private static final Class<?> CLASS_BOSS_BAR_ACTION;
    private static final Object BOSS_BAR_ACTION_TITLE;
    private static final MethodHandle CRAFT_BOSS_BAR_HANDLE;
    private static final MethodHandle NMS_BOSS_BATTLE_SET_NAME;
    private static final MethodHandle NMS_BOSS_BATTLE_SEND_UPDATE;

    private CraftBukkitFacet$BossBar(@NotNull Collection<Player> collection) {
        super(collection);
    }

    @Override
    public void bossBarNameChanged(BossBar bossBar, @NotNull Component component, @NotNull Component component2) {
        try {
            Object object = CRAFT_BOSS_BAR_HANDLE.invoke(this.bar);
            Object object2 = MinecraftComponentSerializer.get().serialize(component2);
            NMS_BOSS_BATTLE_SET_NAME.invoke(object, object2);
            NMS_BOSS_BATTLE_SEND_UPDATE.invoke(object, BOSS_BAR_ACTION_TITLE);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to set CraftBossBar name: %s %s", this.bar, component2);
            super.bossBarNameChanged(bossBar, component, component2);
        }
    }

    static /* synthetic */ Class access$1800() {
        return CLASS_CRAFT_BOSS_BAR;
    }

    static /* synthetic */ MethodHandle access$1900() {
        return CRAFT_BOSS_BAR_HANDLE;
    }

    static /* synthetic */ MethodHandle access$2000() {
        return NMS_BOSS_BATTLE_SET_NAME;
    }

    static /* synthetic */ MethodHandle access$2100() {
        return NMS_BOSS_BATTLE_SEND_UPDATE;
    }

    /* synthetic */ CraftBukkitFacet$BossBar(Collection collection, CraftBukkitFacet$1 craftBukkitFacet$1) {
        this(collection);
    }

    static {
        Constable constable;
        Object object;
        Constable constable2;
        Constable constable3;
        Constable constable4;
        CLASS_CRAFT_BOSS_BAR = MinecraftReflection.findCraftClass("boss.CraftBossBar");
        Class<Object> clazz = null;
        Object object2 = null;
        clazz = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutBoss$Action"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutBoss$Action"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundBossEventPacket$Operation"));
        if (clazz == null || !clazz.isEnum()) {
            clazz = null;
            constable4 = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutBoss"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutBoss"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundBossEventPacket"));
            constable3 = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("BossBattle"), MinecraftReflection.findMcClassName("world.BossBattle"), MinecraftReflection.findMcClassName("world.BossEvent"));
            if (constable4 != null && constable3 != null) {
                try {
                    constable2 = MethodType.methodType(constable4, constable3);
                    try {
                        ((Class)constable4).getDeclaredMethod("createUpdateNamePacket", new Class[]{constable3});
                        object = "createUpdateNamePacket";
                    }
                    catch (NoSuchMethodException noSuchMethodException) {
                        object = "c";
                    }
                    constable = MinecraftReflection.lookup().findStatic((Class<?>)constable4, (String)object, (MethodType)constable2);
                    object2 = LambdaMetafactory.metafactory(MinecraftReflection.lookup(), "apply", MethodType.methodType(Function.class), constable2.generic(), constable, constable2).getTarget().invoke();
                    clazz = Function.class;
                }
                catch (Throwable throwable) {
                    Knob.logError(throwable, "Failed to initialize CraftBossBar constructor", new Object[0]);
                }
            }
        } else {
            object2 = MinecraftReflection.findEnum(clazz, "UPDATE_NAME", 3);
        }
        CLASS_BOSS_BAR_ACTION = clazz;
        BOSS_BAR_ACTION_TITLE = object2;
        constable4 = null;
        constable3 = null;
        constable2 = null;
        if (CLASS_CRAFT_BOSS_BAR != null && CraftBukkitFacet.access$500() != null && BOSS_BAR_ACTION_TITLE != null) {
            try {
                object = MinecraftReflection.needField(CLASS_CRAFT_BOSS_BAR, "handle");
                constable4 = MinecraftReflection.lookup().unreflectGetter((Field)object);
                constable = ((Field)object).getType();
                for (Field field : constable.getFields()) {
                    if (!field.getType().equals(CraftBukkitFacet.access$500())) continue;
                    constable3 = MinecraftReflection.lookup().unreflectSetter(field);
                    break;
                }
                constable2 = MinecraftReflection.findMethod(constable, new String[]{"sendUpdate", "a", "broadcast"}, Void.TYPE, new Class[]{CLASS_BOSS_BAR_ACTION});
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to initialize CraftBossBar constructor", new Object[0]);
            }
        }
        CRAFT_BOSS_BAR_HANDLE = constable4;
        NMS_BOSS_BATTLE_SET_NAME = constable3;
        NMS_BOSS_BATTLE_SEND_UPDATE = constable2;
    }
}

