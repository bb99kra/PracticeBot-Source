/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.event.PacketListener
 *  com.github.retrooper.packetevents.event.PacketSendEvent
 *  com.github.retrooper.packetevents.protocol.entity.data.EntityData
 *  com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes
 *  com.github.retrooper.packetevents.protocol.entity.type.EntityTypes
 *  com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  com.github.retrooper.packetevents.protocol.player.ClientVersion
 *  com.github.retrooper.packetevents.protocol.player.GameMode
 *  com.github.retrooper.packetevents.protocol.player.TextureProperty
 *  com.github.retrooper.packetevents.protocol.player.UserProfile
 *  com.github.retrooper.packetevents.protocol.world.Location
 *  com.github.retrooper.packetevents.wrapper.PacketWrapper
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDestroyEntities
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo$Action
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo$PlayerData
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnEntity
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnPlayer
 *  com.google.common.collect.Lists
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.GameMode;
import com.github.retrooper.packetevents.protocol.player.TextureProperty;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.protocol.world.Location;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDestroyEntities;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnEntity;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnPlayer;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.kU;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

class gp
implements PacketListener {
    final /* synthetic */ gn aTO;
    private static final /* synthetic */ String aTP;
    private static final /* synthetic */ String aTQ;
    private static final /* synthetic */ String aTR;

    gp(gn gn2) {
        this.aTO = gn2;
        try {
            Class<?> clazz = Class.forName(aTP.replace(aTQ, aTR));
            this.aTO.aTD = WrapperPlayServerPlayerInfo.PlayerData.class.getConstructor(clazz, UserProfile.class, GameMode.class, Integer.TYPE);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private List<EntityData<?>> a(ClientVersion clientVersion, Entity entity) {
        List<kU> list = lc.getMetadata(entity);
        ArrayList arrayList = Lists.newArrayListWithExpectedSize((int)list.size());
        for (kU kU2 : list) {
            arrayList.add(new EntityData(kU2.aEs, EntityDataTypes.getById((ClientVersion)clientVersion, (int)kU2.bzp), kU2.value));
        }
        return arrayList;
    }

    private WrapperPlayServerPlayerInfo.PlayerData j(Player player, NPC nPC) {
        String string = nPC.mX();
        UserProfile userProfile = new UserProfile(player.getUniqueId(), string);
        ln ln2 = ln.aw(lc.getProfile(player));
        if (ln2 != null) {
            userProfile.setTextureProperties((List)Lists.newArrayList((Object[])new TextureProperty[]{new TextureProperty(ln2.bMz, ln2.bMB, ln2.bMA)}));
        }
        WrapperPlayServerPlayerInfo.PlayerData playerData = null;
        try {
            playerData = this.aTO.aTD.newInstance(this.aTO.aE(nPC.mX()), userProfile, GameMode.valueOf((String)player.getGameMode().name()), 10);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return playerData;
    }

    private void b(PacketSendEvent packetSendEvent) {
        WrapperPlayServerDestroyEntities wrapperPlayServerDestroyEntities = new WrapperPlayServerDestroyEntities(packetSendEvent);
        for (int n2 : wrapperPlayServerDestroyEntities.getEntityIds()) {
            DisguiseTrait disguiseTrait = this.aTO.aTz.get(n2);
            if (disguiseTrait == null || disguiseTrait.getCosmeticEntity() == null || !(disguiseTrait.getCosmeticEntity() instanceof Player)) continue;
            WrapperPlayServerPlayerInfo wrapperPlayServerPlayerInfo = new WrapperPlayServerPlayerInfo(WrapperPlayServerPlayerInfo.Action.REMOVE_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[]{this.j((Player)disguiseTrait.getCosmeticEntity(), disguiseTrait.getNPC())});
            packetSendEvent.getUser().sendPacket((PacketWrapper)wrapperPlayServerPlayerInfo);
        }
    }

    private void c(PacketSendEvent packetSendEvent) {
        WrapperPlayServerEntityMetadata wrapperPlayServerEntityMetadata = new WrapperPlayServerEntityMetadata(packetSendEvent);
        DisguiseTrait disguiseTrait = this.aTO.aTz.get(wrapperPlayServerEntityMetadata.getEntityId());
        if (disguiseTrait == null || disguiseTrait.getCosmeticEntity() == null) {
            return;
        }
        wrapperPlayServerEntityMetadata.setEntityMetadata(this.a(packetSendEvent.getUser().getClientVersion(), disguiseTrait.getCosmeticEntity()));
        wrapperPlayServerEntityMetadata.write();
    }

    private void d(PacketSendEvent packetSendEvent) {
        WrapperPlayServerSpawnEntity wrapperPlayServerSpawnEntity = new WrapperPlayServerSpawnEntity(packetSendEvent);
        DisguiseTrait disguiseTrait = this.aTO.aTz.get(wrapperPlayServerSpawnEntity.getEntityId());
        if (disguiseTrait == null || disguiseTrait.getCosmeticEntity() == null) {
            return;
        }
        if (disguiseTrait.getCosmeticEntity() instanceof Player) {
            packetSendEvent.setCancelled(true);
            Player player = (Player)disguiseTrait.getCosmeticEntity();
            WrapperPlayServerPlayerInfo.PlayerData playerData = this.j(player, disguiseTrait.getNPC());
            packetSendEvent.getUser().sendPacket((PacketWrapper)new WrapperPlayServerPlayerInfo(WrapperPlayServerPlayerInfo.Action.ADD_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[]{playerData}));
            packetSendEvent.getUser().sendPacket((PacketWrapper)new WrapperPlayServerSpawnPlayer(wrapperPlayServerSpawnEntity.getEntityId(), player.getUniqueId(), new Location(wrapperPlayServerSpawnEntity.getPosition(), wrapperPlayServerSpawnEntity.getHeadYaw(), wrapperPlayServerSpawnEntity.getPitch()), clientVersion -> this.a(clientVersion, (Entity)player)));
            WrapperPlayServerPlayerInfo wrapperPlayServerPlayerInfo = new WrapperPlayServerPlayerInfo(WrapperPlayServerPlayerInfo.Action.REMOVE_PLAYER, new WrapperPlayServerPlayerInfo.PlayerData[]{playerData});
            NexusCoreAPI.in().a((Entity)packetSendEvent.getPlayer(), () -> packetSendEvent.getUser().sendPacket((PacketWrapper)wrapperPlayServerPlayerInfo), (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
        } else {
            wrapperPlayServerSpawnEntity.setEntityType(EntityTypes.getByName((String)disguiseTrait.getCosmeticEntity().getType().getKey().toString()));
            wrapperPlayServerSpawnEntity.write();
        }
    }

    private void e(PacketSendEvent packetSendEvent) {
        WrapperPlayServerSpawnPlayer wrapperPlayServerSpawnPlayer = new WrapperPlayServerSpawnPlayer(packetSendEvent);
        DisguiseTrait disguiseTrait = this.aTO.aTz.get(wrapperPlayServerSpawnPlayer.getEntityId());
        if (disguiseTrait == null || disguiseTrait.getCosmeticEntity() instanceof Player) {
            return;
        }
        packetSendEvent.setCancelled(true);
        WrapperPlayServerSpawnEntity wrapperPlayServerSpawnEntity = new WrapperPlayServerSpawnEntity(wrapperPlayServerSpawnPlayer.getEntityId(), Optional.of(wrapperPlayServerSpawnPlayer.getUUID()), EntityTypes.getByName((String)disguiseTrait.getCosmeticEntity().getType().getKey().toString()), wrapperPlayServerSpawnPlayer.getPosition(), wrapperPlayServerSpawnPlayer.getPitch(), wrapperPlayServerSpawnPlayer.getYaw(), wrapperPlayServerSpawnPlayer.getYaw(), 0, Optional.empty());
        packetSendEvent.getUser().sendPacket((PacketWrapper)wrapperPlayServerSpawnEntity);
    }

    public void a(PacketSendEvent packetSendEvent) {
        if (packetSendEvent.getPacketType() == PacketType.Play.Server.SPAWN_ENTITY) {
            this.d(packetSendEvent);
        } else if (packetSendEvent.getPacketType() == PacketType.Play.Server.SPAWN_PLAYER) {
            this.e(packetSendEvent);
        } else if (packetSendEvent.getPacketType() == PacketType.Play.Server.DESTROY_ENTITIES) {
            this.b(packetSendEvent);
        } else if (packetSendEvent.getPacketType() == PacketType.Play.Server.PLAYER_INFO) {
            WrapperPlayServerPlayerInfo wrapperPlayServerPlayerInfo = new WrapperPlayServerPlayerInfo(packetSendEvent);
            Iterator iterator = wrapperPlayServerPlayerInfo.getPlayerDataList().iterator();
            while (iterator.hasNext()) {
                WrapperPlayServerPlayerInfo.PlayerData playerData = (WrapperPlayServerPlayerInfo.PlayerData)iterator.next();
                DisguiseTrait disguiseTrait = this.aTO.aTA.get(playerData.getUserProfile().getUUID());
                if (disguiseTrait == null || disguiseTrait.getCosmeticEntity() == null) {
                    return;
                }
                if (disguiseTrait.getCosmeticEntity() instanceof Player) continue;
                iterator.remove();
            }
            wrapperPlayServerPlayerInfo.write();
        } else if (packetSendEvent.getPacketType() == PacketType.Play.Server.ENTITY_METADATA) {
            this.c(packetSendEvent);
        }
    }

    static {
        aTP = nL.h("Cp1TMimi8XWtdAXk1m5FCub0yYZQLogKEQTkxoGiAkA+n1Vk", 769208752);
        aTQ = nL.h("m/U=", -230696774);
        aTR = nL.h("yw==", -847472429);
    }
}

