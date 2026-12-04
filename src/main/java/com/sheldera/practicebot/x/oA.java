package com.sheldera.practicebot.x;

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

   private oA(
      Constructor<?> var1,
      Constructor<?> var2,
      Method var3,
      Method var4,
      Method var5,
      Method var6,
      Method var7,
      Method var8,
      Method var9,
      Method var10,
      Object var11,
      Object var12,
      Object var13,
      Object var14,
      Method var15,
      Field var16,
      Method var17
   ) {
      this.cxk = var1;
      this.cxl = var2;
      this.cxm = var3;
      this.cxn = var4;
      this.cxo = var5;
      this.cxp = var6;
      this.cxq = var7;
      this.cxr = var8;
      this.cxs = var9;
      this.cxt = var10;
      this.cxu = var11;
      this.cxv = var12;
      this.cxw = var13;
      this.cxx = var14;
      this.cxy = var15;
      this.cxz = var16;
      this.cxA = var17;
   }

   static oA be(Player var0) {
      Class var1 = Class.forName("net.minecraft.world.scores.Scoreboard");
      Class var2 = Class.forName("net.minecraft.world.scores.PlayerTeam");
      Class var3 = Class.forName("net.minecraft.world.scores.Team$Visibility");
      Class var4 = Class.forName("net.minecraft.world.scores.Team$CollisionRule");
      Class var5 = Class.forName("net.minecraft.network.chat.Component");
      Class var6 = Class.forName("net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket");
      Constructor var7 = var1.getConstructor();
      Constructor var8 = var2.getConstructor(var1, String.class);
      Method var9 = var5.getMethod("literal", String.class);
      Method var10 = var2.getMethod("setPlayerPrefix", var5);
      Method var11 = var2.getMethod("setPlayerSuffix", var5);
      Method var12 = var2.getMethod("setNameTagVisibility", var3);
      Method var13 = var2.getMethod("setCollisionRule", var4);
      Method var14 = var1.getMethod("addPlayerToTeam", String.class, var2);
      Method var15 = var6.getMethod("createAddOrModifyPacket", var2, boolean.class);
      Method var16 = var6.getMethod("createRemovePacket", var2);
      Enum var17 = Enum.valueOf(var3, "ALWAYS");
      Enum var18 = Enum.valueOf(var3, "NEVER");
      Enum var19 = Enum.valueOf(var4, "ALWAYS");
      Enum var20 = Enum.valueOf(var4, "NEVER");
      Method var21 = var0.getClass().getMethod("getHandle");
      Object var22 = var21.invoke(var0);
      Field var23 = var22.getClass().getField("connection");
      Object var24 = var23.get(var22);
      Method var25 = j(var24.getClass(), var6);
      return new oA(var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var23, var25);
   }

   private static Method j(Class<?> var0, Class<?> var1) {
      for (Method var5 : var0.getMethods()) {
         if (var5.getName().equals("send") && var5.getParameterCount() == 1 && var5.getParameterTypes()[0].isAssignableFrom(var1)) {
            return var5;
         }
      }

      throw new NoSuchMethodException(var0.getName() + "#send(Packet)");
   }

   Object a(String var1, os var2, boolean var3) {
      Object var4 = this.cxk.newInstance();
      Object var5 = this.cxl.newInstance(var4, var1);
      this.cxn.invoke(var5, this.cxm.invoke(null, var2.prefix()));
      this.cxo.invoke(var5, this.cxm.invoke(null, var2.suffix()));
      this.cxp.invoke(var5, var2.CZ() ? this.cxv : this.cxu);
      this.cxq.invoke(var5, var3 ? this.cxw : this.cxx);
      this.cxr.invoke(var4, var2.CX(), var5);
      return this.cxs.invoke(null, var5, true);
   }

   Object dj(String var1) {
      Object var2 = this.cxk.newInstance();
      Object var3 = this.cxl.newInstance(var2, var1);
      return this.cxt.invoke(null, var3);
   }

   void sendPacket(Player var1, Object var2) {
      Object var3 = this.cxy.invoke(var1);
      Object var4 = this.cxz.get(var3);
      this.cxA.invoke(var4, var2);
   }
}
