/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.Via
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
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

public class ViaFacet<V>
extends FacetBase<V>
implements Facet$Message<V, String> {
    private static final String PACKAGE = "com.viaversion.viaversion";
    private static final int SUPPORTED_VIA_MAJOR_VERSION = 4;
    private static final boolean SUPPORTED;
    private final Function<V, UserConnection> connectionFunction;
    private final int minProtocol;

    public ViaFacet(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function, int n2) {
        super(clazz);
        this.connectionFunction = function;
        this.minProtocol = n2;
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED && this.connectionFunction != null && this.minProtocol >= 0;
    }

    @Override
    public boolean isApplicable(@NotNull V v2) {
        return super.isApplicable(v2) && this.minProtocol > Via.getAPI().getServerVersion().lowestSupportedVersion() && this.findProtocol(v2) >= this.minProtocol;
    }

    @Nullable
    public UserConnection findConnection(@NotNull V v2) {
        return this.connectionFunction.apply(v2);
    }

    public int findProtocol(@NotNull V v2) {
        UserConnection userConnection = this.findConnection(v2);
        if (userConnection != null) {
            return userConnection.getProtocolInfo().getProtocolVersion();
        }
        return -1;
    }

    @Override
    @NotNull
    public String createMessage(@NotNull V v2, @NotNull Component component) {
        int n2 = this.findProtocol(v2);
        if (n2 >= 713) {
            return (String)GsonComponentSerializer.gson().serialize(component);
        }
        return (String)GsonComponentSerializer.colorDownsamplingGson().serialize(component);
    }

    static {
        boolean bl2 = false;
        try {
            Class.forName("com.viaversion.viaversion.api.ViaAPI").getDeclaredMethod("majorVersion", new Class[0]);
            bl2 = Via.getAPI().majorVersion() == 4;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        SUPPORTED = bl2 && Knob.isEnabled("viaversion", true);
    }
}

