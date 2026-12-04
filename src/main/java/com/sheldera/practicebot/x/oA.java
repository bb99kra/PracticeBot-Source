/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.os;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;

final class oA {
    private final Constructor<?> cxk;
    private final Constructor<?> cxl;
    private final Method cxm;
    private final Method cxn;
    private final Method cxo;
    private final Method cxp;
    private final Method cxq;
    private final Method cxr;
    private final Method cxs;
    private final Method cxt;
    private final Object cxu;
    private final Object cxv;
    private final Object cxw;
    private final Object cxx;
    private final Method cxy;
    private final Field cxz;
    private final Method cxA;

    private oA(Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Object object, Object object2, Object object3, Object object4, Method method9, Field field, Method method10) {
        this.cxk = constructor;
        this.cxl = constructor2;
        this.cxm = method;
        this.cxn = method2;
        this.cxo = method3;
        this.cxp = method4;
        this.cxq = method5;
        this.cxr = method6;
        this.cxs = method7;
        this.cxt = method8;
        this.cxu = object;
        this.cxv = object2;
        this.cxw = object3;
        this.cxx = object4;
        this.cxy = method9;
        this.cxz = field;
        this.cxA = method10;
    }

    static oA be(Player player) {
        Class<?> clazz = Class.forName("net.minecraft.world.scores.Scoreboard");
        Class<?> clazz2 = Class.forName("net.minecraft.world.scores.PlayerTeam");
        Class<?> clazz3 = Class.forName("net.minecraft.world.scores.Team$Visibility");
        Class<?> clazz4 = Class.forName("net.minecraft.world.scores.Team$CollisionRule");
        Class<?> clazz5 = Class.forName("net.minecraft.network.chat.Component");
        Class<?> clazz6 = Class.forName("net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket");
        Constructor<?> constructor = clazz.getConstructor(new Class[0]);
        Constructor<?> constructor2 = clazz2.getConstructor(clazz, String.class);
        Method method = clazz5.getMethod("literal", String.class);
        Method method2 = clazz2.getMethod("setPlayerPrefix", clazz5);
        Method method3 = clazz2.getMethod("setPlayerSuffix", clazz5);
        Method method4 = clazz2.getMethod("setNameTagVisibility", clazz3);
        Method method5 = clazz2.getMethod("setCollisionRule", clazz4);
        Method method6 = clazz.getMethod("addPlayerToTeam", String.class, clazz2);
        Method method7 = clazz6.getMethod("createAddOrModifyPacket", clazz2, Boolean.TYPE);
        Method method8 = clazz6.getMethod("createRemovePacket", clazz2);
        Object obj = Enum.valueOf(clazz3, "ALWAYS");
        Object obj2 = Enum.valueOf(clazz3, "NEVER");
        Object obj3 = Enum.valueOf(clazz4, "ALWAYS");
        Object obj4 = Enum.valueOf(clazz4, "NEVER");
        Method method9 = player.getClass().getMethod("getHandle", new Class[0]);
        Object object = method9.invoke((Object)player, new Object[0]);
        Field field = object.getClass().getField("connection");
        Object object2 = field.get(object);
        Method method10 = oA.j(object2.getClass(), clazz6);
        return new oA(constructor, constructor2, method, method2, method3, method4, method5, method6, method7, method8, obj, obj2, obj3, obj4, method9, field, method10);
    }

    private static Method j(Class<?> clazz, Class<?> clazz2) {
        for (Method method : clazz.getMethods()) {
            if (!method.getName().equals("send") || method.getParameterCount() != 1 || !method.getParameterTypes()[0].isAssignableFrom(clazz2)) continue;
            return method;
        }
        throw new NoSuchMethodException(clazz.getName() + "#send(Packet)");
    }

    Object a(String string, os os2, boolean bl2) {
        Object obj = this.cxk.newInstance(new Object[0]);
        Object obj2 = this.cxl.newInstance(obj, string);
        this.cxn.invoke(obj2, this.cxm.invoke(null, os2.prefix()));
        this.cxo.invoke(obj2, this.cxm.invoke(null, os2.suffix()));
        this.cxp.invoke(obj2, os2.CZ() ? this.cxv : this.cxu);
        this.cxq.invoke(obj2, bl2 ? this.cxw : this.cxx);
        this.cxr.invoke(obj, os2.CX(), obj2);
        return this.cxs.invoke(null, obj2, true);
    }

    Object dj(String string) {
        Object obj = this.cxk.newInstance(new Object[0]);
        Object obj2 = this.cxl.newInstance(obj, string);
        return this.cxt.invoke(null, obj2);
    }

    void sendPacket(Player player, Object object) {
        Object object2 = this.cxy.invoke((Object)player, new Object[0]);
        Object object3 = this.cxz.get(object2);
        this.cxA.invoke(object3, object);
    }
}

