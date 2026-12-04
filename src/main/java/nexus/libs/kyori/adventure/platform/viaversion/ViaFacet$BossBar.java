/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  com.viaversion.viaversion.api.protocol.packet.PacketWrapper
 *  com.viaversion.viaversion.api.type.Type
 *  org.jetbrains.annotations.NotNull
 */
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
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$1;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ProtocolBased;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public final class ViaFacet$BossBar<V>
extends ViaFacet$ProtocolBased<V>
implements Facet$BossBarPacket<V> {
    private final Set<V> viewers;
    private UUID id;
    private String title;
    private float health;
    private int color;
    private int overlay;
    private byte flags;

    private ViaFacet$BossBar(@NotNull String string, @NotNull String string2, @NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function, Collection<V> collection) {
        super(string, string2, 356, "BOSSBAR", clazz, function);
        this.viewers = new CopyOnWriteArraySet<V>(collection);
    }

    @Override
    public void bossBarInitialized(BossBar bossBar) {
        Facet$BossBarPacket.super.bossBarInitialized(bossBar);
        this.id = UUID.randomUUID();
        this.broadcastPacket(0);
    }

    @Override
    public void bossBarNameChanged(BossBar bossBar, @NotNull Component component, @NotNull Component component2) {
        if (!this.viewers.isEmpty()) {
            this.title = this.createMessage((Object)this.viewers.iterator().next(), component2);
            this.broadcastPacket(3);
        }
    }

    @Override
    public void bossBarProgressChanged(BossBar bossBar, float f2, float f3) {
        this.health = f3;
        this.broadcastPacket(2);
    }

    @Override
    public void bossBarColorChanged(BossBar bossBar, BossBar$Color bossBar$Color, BossBar$Color bossBar$Color2) {
        this.color = this.createColor(bossBar$Color2);
        this.broadcastPacket(4);
    }

    @Override
    public void bossBarOverlayChanged(BossBar bossBar, BossBar$Overlay bossBar$Overlay, BossBar$Overlay bossBar$Overlay2) {
        this.overlay = this.createOverlay(bossBar$Overlay2);
        this.broadcastPacket(4);
    }

    @Override
    public void bossBarFlagsChanged(BossBar bossBar, @NotNull Set<BossBar$Flag> set, @NotNull Set<BossBar$Flag> set2) {
        this.flags = this.createFlag(this.flags, set, set2);
        this.broadcastPacket(5);
    }

    public void sendPacket(@NotNull V v2, int n2) {
        PacketWrapper packetWrapper = this.createPacket(v2);
        packetWrapper.write(Type.UUID, (Object)this.id);
        packetWrapper.write((Type)Type.VAR_INT, (Object)n2);
        if (n2 == 0 || n2 == 3) {
            packetWrapper.write(Type.COMPONENT, (Object)this.parse(this.title));
        }
        if (n2 == 0 || n2 == 2) {
            packetWrapper.write((Type)Type.FLOAT, (Object)Float.valueOf(this.health));
        }
        if (n2 == 0 || n2 == 4) {
            packetWrapper.write((Type)Type.VAR_INT, (Object)this.color);
            packetWrapper.write((Type)Type.VAR_INT, (Object)this.overlay);
        }
        if (n2 == 0 || n2 == 5) {
            packetWrapper.write((Type)Type.BYTE, (Object)this.flags);
        }
        this.sendPacket(packetWrapper);
    }

    public void broadcastPacket(int n2) {
        if (this.isEmpty()) {
            return;
        }
        for (V v2 : this.viewers) {
            this.sendPacket(v2, n2);
        }
    }

    @Override
    public void addViewer(@NotNull V v2) {
        if (this.viewers.add(v2)) {
            this.sendPacket(v2, 0);
        }
    }

    @Override
    public void removeViewer(@NotNull V v2) {
        if (this.viewers.remove(v2)) {
            this.sendPacket(v2, 1);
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

    /* synthetic */ ViaFacet$BossBar(String string, String string2, Class clazz, Function function, Collection collection, ViaFacet$1 viaFacet$1) {
        this(string, string2, clazz, function, collection);
    }
}

