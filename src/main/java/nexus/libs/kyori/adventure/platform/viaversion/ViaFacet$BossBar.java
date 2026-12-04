package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.Collection;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBarPacket;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public final class ViaFacet$BossBar<V> extends ViaFacet$ProtocolBased<V> implements Facet$BossBarPacket<V> {
   private final Set<V> viewers;
   private UUID id;
   private String title;
   private float health;
   private int color;
   private int overlay;
   private byte flags;

   private ViaFacet$BossBar(
      @NotNull String var1, @NotNull String var2, @NotNull Class<? extends V> var3, @NotNull Function<V, UserConnection> var4, Collection<V> var5
   ) {
      super(var1, var2, 356, "BOSSBAR", var3, var4);
      this.viewers = new CopyOnWriteArraySet<>(var5);
   }

   @Override
   public void bossBarInitialized(BossBar var1) {
      Facet$BossBarPacket.super.bossBarInitialized(var1);
      this.id = UUID.randomUUID();
      this.broadcastPacket(0);
   }

   @Override
   public void bossBarNameChanged(BossBar var1, @NotNull Component var2, @NotNull Component var3) {
      if (!this.viewers.isEmpty()) {
         this.title = this.createMessage(this.viewers.iterator().next(), var3);
         this.broadcastPacket(3);
      }
   }

   @Override
   public void bossBarProgressChanged(BossBar var1, float var2, float var3) {
      this.health = var3;
      this.broadcastPacket(2);
   }

   @Override
   public void bossBarColorChanged(BossBar var1, BossBar$Color var2, BossBar$Color var3) {
      this.color = this.createColor(var3);
      this.broadcastPacket(4);
   }

   @Override
   public void bossBarOverlayChanged(BossBar var1, BossBar$Overlay var2, BossBar$Overlay var3) {
      this.overlay = this.createOverlay(var3);
      this.broadcastPacket(4);
   }

   @Override
   public void bossBarFlagsChanged(BossBar var1, @NotNull Set<BossBar$Flag> var2, @NotNull Set<BossBar$Flag> var3) {
      this.flags = this.createFlag(this.flags, var2, var3);
      this.broadcastPacket(5);
   }

   public void sendPacket(@NotNull V var1, int var2) {
      PacketWrapper var3 = this.createPacket((V)var1);
      var3.write(Type.UUID, this.id);
      var3.write(Type.VAR_INT, var2);
      if (var2 == 0 || var2 == 3) {
         var3.write(Type.COMPONENT, this.parse(this.title));
      }

      if (var2 == 0 || var2 == 2) {
         var3.write(Type.FLOAT, this.health);
      }

      if (var2 == 0 || var2 == 4) {
         var3.write(Type.VAR_INT, this.color);
         var3.write(Type.VAR_INT, this.overlay);
      }

      if (var2 == 0 || var2 == 5) {
         var3.write(Type.BYTE, this.flags);
      }

      this.sendPacket(var3);
   }

   public void broadcastPacket(int var1) {
      if (!this.isEmpty()) {
         for (Object var3 : this.viewers) {
            this.sendPacket((V)var3, var1);
         }
      }
   }

   @Override
   public void addViewer(@NotNull V var1) {
      if (this.viewers.add((V)var1)) {
         this.sendPacket((V)var1, 0);
      }
   }

   @Override
   public void removeViewer(@NotNull V var1) {
      if (this.viewers.remove(var1)) {
         this.sendPacket((V)var1, 1);
      }
   }

   @Override
   public boolean isEmpty() {
      return this.id == null || this.viewers.isEmpty();
   }

   @Override
   public void close() {
      this.broadcastPacket(1);
      this.viewers.clear();
   }
}
