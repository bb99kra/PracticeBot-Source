/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  com.viaversion.viaversion.api.protocol.packet.PacketWrapper
 *  com.viaversion.viaversion.api.type.Type
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$TitlePacket;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ProtocolBased;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ViaFacet$Title<V>
extends ViaFacet$ProtocolBased<V>
implements Facet$TitlePacket<V, String, List<Consumer<PacketWrapper>>, Consumer<V>> {
    protected ViaFacet$Title(@NotNull String string, @NotNull String string2, int n2, @NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super(string, string2, n2, "TITLE", clazz, function);
    }

    public ViaFacet$Title(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        this("1_16", "1_15_2", 713, clazz, function);
    }

    @Override
    @NotNull
    public List<Consumer<PacketWrapper>> createTitleCollection() {
        return new ArrayList<Consumer<PacketWrapper>>();
    }

    @Override
    public void contributeTitle(@NotNull List<Consumer<PacketWrapper>> list, @NotNull String string) {
        list.add(packetWrapper -> {
            packetWrapper.write((Type)Type.VAR_INT, (Object)0);
            packetWrapper.write(Type.COMPONENT, (Object)this.parse(string));
        });
    }

    @Override
    public void contributeSubtitle(@NotNull List<Consumer<PacketWrapper>> list, @NotNull String string) {
        list.add(packetWrapper -> {
            packetWrapper.write((Type)Type.VAR_INT, (Object)1);
            packetWrapper.write(Type.COMPONENT, (Object)this.parse(string));
        });
    }

    @Override
    public void contributeTimes(@NotNull List<Consumer<PacketWrapper>> list, int n2, int n3, int n4) {
        list.add(packetWrapper -> {
            packetWrapper.write((Type)Type.VAR_INT, (Object)3);
            packetWrapper.write((Type)Type.INT, (Object)n2);
            packetWrapper.write((Type)Type.INT, (Object)n3);
            packetWrapper.write((Type)Type.INT, (Object)n4);
        });
    }

    @Override
    @Nullable
    public Consumer<V> completeTitle(@NotNull List<Consumer<PacketWrapper>> list) {
        return object -> {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                PacketWrapper packetWrapper = this.createPacket(object);
                ((Consumer)list.get(i2)).accept(packetWrapper);
                this.sendPacket(packetWrapper);
            }
        };
    }

    @Override
    public void showTitle(@NotNull V v2, @NotNull Consumer<V> consumer) {
        consumer.accept(v2);
    }

    @Override
    public void clearTitle(@NotNull V v2) {
        PacketWrapper packetWrapper = this.createPacket(v2);
        packetWrapper.write((Type)Type.VAR_INT, (Object)4);
        this.sendPacket(packetWrapper);
    }

    @Override
    public void resetTitle(@NotNull V v2) {
        PacketWrapper packetWrapper = this.createPacket(v2);
        packetWrapper.write((Type)Type.VAR_INT, (Object)5);
        this.sendPacket(packetWrapper);
    }
}

