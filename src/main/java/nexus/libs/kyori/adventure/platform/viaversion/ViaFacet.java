package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ViaFacet<V> extends FacetBase<V> implements Facet$Message<V, String> {
   private static final String PACKAGE = "com.viaversion.viaversion";
   private static final int SUPPORTED_VIA_MAJOR_VERSION = 4;
   private static final boolean SUPPORTED;
   private final Function<V, UserConnection> connectionFunction;
   private final int minProtocol;

   public ViaFacet(@NotNull Class<? extends V> var1, @NotNull Function<V, UserConnection> var2, int var3) {
      super(var1);
      this.connectionFunction = var2;
      this.minProtocol = var3;
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED && this.connectionFunction != null && this.minProtocol >= 0;
   }

   @Override
   public boolean isApplicable(@NotNull V var1) {
      return super.isApplicable((V)var1)
         && this.minProtocol > Via.getAPI().getServerVersion().lowestSupportedVersion()
         && this.findProtocol((V)var1) >= this.minProtocol;
   }

   @Nullable
   public UserConnection findConnection(@NotNull V var1) {
      return this.connectionFunction.apply((V)var1);
   }

   public int findProtocol(@NotNull V var1) {
      UserConnection var2 = this.findConnection((V)var1);
      return var2 != null ? var2.getProtocolInfo().getProtocolVersion() : -1;
   }

   @NotNull
   public String createMessage(@NotNull V var1, @NotNull Component var2) {
      int var3 = this.findProtocol((V)var1);
      return var3 >= 713 ? GsonComponentSerializer.gson().serialize(var2) : GsonComponentSerializer.colorDownsamplingGson().serialize(var2);
   }

   static {
      boolean var0 = false;

      try {
         Class.forName("com.viaversion.viaversion.api.ViaAPI").getDeclaredMethod("majorVersion");
         var0 = Via.getAPI().majorVersion() == 4;
      } catch (Throwable var2) {
      }

      SUPPORTED = var0 && Knob.isEnabled("viaversion", true);
   }
}
