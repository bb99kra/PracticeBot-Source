package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$TitlePacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ViaFacet$Title<V> extends ViaFacet$ProtocolBased<V> implements Facet$TitlePacket<V, String, List<Consumer<PacketWrapper>>, Consumer<V>> {
   protected ViaFacet$Title(@NotNull String var1, @NotNull String var2, int var3, @NotNull Class<? extends V> var4, @NotNull Function<V, UserConnection> var5) {
      super(var1, var2, var3, "TITLE", var4, var5);
   }

   public ViaFacet$Title(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2) {
      this("1_16", "1_15_2", 713, var1, var2);
   }

   @NotNull
   public List<Consumer<PacketWrapper>> createTitleCollection() {
      return new ArrayList<>();
   }

   public void contributeTitle(@NotNull List<Consumer<PacketWrapper>> var1, @NotNull String var2) {
      var1.add(var2x -> {
         var2x.write(Type.VAR_INT, 0);
         var2x.write(Type.COMPONENT, this.parse(var2));
      });
   }

   public void contributeSubtitle(@NotNull List<Consumer<PacketWrapper>> var1, @NotNull String var2) {
      var1.add(var2x -> {
         var2x.write(Type.VAR_INT, 1);
         var2x.write(Type.COMPONENT, this.parse(var2));
      });
   }

   public void contributeTimes(@NotNull List<Consumer<PacketWrapper>> var1, int var2, int var3, int var4) {
      var1.add(var3x -> {
         var3x.write(Type.VAR_INT, 3);
         var3x.write(Type.INT, var2);
         var3x.write(Type.INT, var3);
         var3x.write(Type.INT, var4);
      });
   }

   @Nullable
   public Consumer<V> completeTitle(@NotNull List<Consumer<PacketWrapper>> var1) {
      return var2 -> {
         int var3 = 0;

         for (int var4 = var1.size(); var3 < var4; var3++) {
            PacketWrapper var5 = this.createPacket(var2);
            ((Consumer)var1.get(var3)).accept(var5);
            this.sendPacket(var5);
         }
      };
   }

   public void showTitle(@NotNull V var1, @NotNull Consumer<V> var2) {
      var2.accept(var1);
   }

   @Override
   public void clearTitle(@NotNull V var1) {
      PacketWrapper var2 = this.createPacket((V)var1);
      var2.write(Type.VAR_INT, 4);
      this.sendPacket(var2);
   }

   @Override
   public void resetTitle(@NotNull V var1) {
      PacketWrapper var2 = this.createPacket((V)var1);
      var2.write(Type.VAR_INT, 5);
      this.sendPacket(var2);
   }
}
