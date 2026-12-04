package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BossBar extends BukkitFacet$BossBar {
   private static final Class<?> CLASS_CRAFT_BOSS_BAR = MinecraftReflection.findCraftClass("boss.CraftBossBar");
   private static final Class<?> CLASS_BOSS_BAR_ACTION;
   private static final Object BOSS_BAR_ACTION_TITLE;
   private static final MethodHandle CRAFT_BOSS_BAR_HANDLE;
   private static final MethodHandle NMS_BOSS_BATTLE_SET_NAME;
   private static final MethodHandle NMS_BOSS_BATTLE_SEND_UPDATE;

   private CraftBukkitFacet$BossBar(@NotNull Collection<Player> var1) {
      super(var1);
   }

   @Override
   public void bossBarNameChanged(BossBar var1, @NotNull Component var2, @NotNull Component var3) {
      try {
         Object var4 = (Object)CRAFT_BOSS_BAR_HANDLE.invoke((org.bukkit.boss.BossBar)this.bar);
         Object var5 = MinecraftComponentSerializer.get().serialize(var3);
         NMS_BOSS_BATTLE_SET_NAME.invoke((Object)var4, (Object)var5);
         NMS_BOSS_BATTLE_SEND_UPDATE.invoke((Object)var4, (Object)BOSS_BAR_ACTION_TITLE);
      } catch (Throwable var6) {
         Knob.logError(var6, "Failed to set CraftBossBar name: %s %s", this.bar, var3);
         super.bossBarNameChanged(var1, var2, var3);
      }
   }

   static {
      Object var0 = null;
      Object var1 = null;
      var0 = MinecraftReflection.findClass(
         MinecraftReflection.findNmsClassName("PacketPlayOutBoss$Action"),
         MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutBoss$Action"),
         MinecraftReflection.findMcClassName("network.protocol.game.ClientboundBossEventPacket$Operation")
      );
      if (var0 != null && var0.isEnum()) {
         var1 = MinecraftReflection.findEnum((Class<?>)var0, "UPDATE_NAME", 3);
      } else {
         var0 = null;
         Class var2 = MinecraftReflection.findClass(
            MinecraftReflection.findNmsClassName("PacketPlayOutBoss"),
            MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutBoss"),
            MinecraftReflection.findMcClassName("network.protocol.game.ClientboundBossEventPacket")
         );
         Class var3 = MinecraftReflection.findClass(
            MinecraftReflection.findNmsClassName("BossBattle"),
            MinecraftReflection.findMcClassName("world.BossBattle"),
            MinecraftReflection.findMcClassName("world.BossEvent")
         );
         if (var2 != null && var3 != null) {
            try {
               MethodType var4 = MethodType.methodType(var2, var3);

               String var5;
               try {
                  var2.getDeclaredMethod("createUpdateNamePacket", var3);
                  var5 = "createUpdateNamePacket";
               } catch (NoSuchMethodException var11) {
                  var5 = "c";
               }

               MethodHandle var6 = MinecraftReflection.lookup().findStatic(var2, var5, var4);
               var1 = (Object)LambdaMetafactory.metafactory(
                     MinecraftReflection.lookup(), "apply", MethodType.methodType(Function.class), var4.generic(), var6, var4
                  )
                  .getTarget()
                  .invoke();
               var0 = Function.class;
            } catch (Throwable var12) {
               Knob.logError(var12, "Failed to initialize CraftBossBar constructor");
            }
         }
      }

      CLASS_BOSS_BAR_ACTION = (Class<?>)var0;
      BOSS_BAR_ACTION_TITLE = var1;
      MethodHandle var15 = null;
      MethodHandle var16 = null;
      MethodHandle var17 = null;
      if (CLASS_CRAFT_BOSS_BAR != null && CraftBukkitFacet.access$500() != null && BOSS_BAR_ACTION_TITLE != null) {
         try {
            Field var18 = MinecraftReflection.needField(CLASS_CRAFT_BOSS_BAR, "handle");
            var15 = MinecraftReflection.lookup().unreflectGetter(var18);
            Class var19 = var18.getType();

            for (Field var10 : var19.getFields()) {
               if (var10.getType().equals(CraftBukkitFacet.access$500())) {
                  var16 = MinecraftReflection.lookup().unreflectSetter(var10);
                  break;
               }
            }

            var17 = MinecraftReflection.findMethod(var19, new String[]{"sendUpdate", "a", "broadcast"}, void.class, CLASS_BOSS_BAR_ACTION);
         } catch (Throwable var13) {
            Knob.logError(var13, "Failed to initialize CraftBossBar constructor");
         }
      }

      CRAFT_BOSS_BAR_HANDLE = var15;
      NMS_BOSS_BATTLE_SET_NAME = var16;
      NMS_BOSS_BATTLE_SEND_UPDATE = var17;
   }
}
