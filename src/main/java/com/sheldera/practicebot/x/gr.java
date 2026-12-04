/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.retrooper.packetevents.event.PacketListener
 *  com.github.retrooper.packetevents.event.PacketSendEvent
 *  com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  com.github.retrooper.packetevents.protocol.player.UserProfile
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo$Action
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo$PlayerData
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate$Action
 *  com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate$PlayerInfo
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.lp;
import org.bukkit.entity.Player;

class gr
implements PacketListener {
    final /* synthetic */ gn aTU;

    gr(gn gn2) {
        this.aTU = gn2;
    }

    public void a(PacketSendEvent packetSendEvent) {
        if (packetSendEvent.getPacketType() == PacketType.Play.Server.PLAYER_INFO) {
            WrapperPlayServerPlayerInfo wrapperPlayServerPlayerInfo = new WrapperPlayServerPlayerInfo(packetSendEvent);
            if (wrapperPlayServerPlayerInfo.getAction() != WrapperPlayServerPlayerInfo.Action.ADD_PLAYER) {
                return;
            }
            boolean bl2 = false;
            UserProfile userProfile = packetSendEvent.getUser().getProfile();
            String string = lp.c(((Player)packetSendEvent.getPlayer()).getDisplayName(), userProfile.getUUID());
            for (WrapperPlayServerPlayerInfo.PlayerData playerData : wrapperPlayServerPlayerInfo.getPlayerDataList()) {
                MirrorTrait mirrorTrait = this.aTU.aTC.get(playerData.getUserProfile().getUUID());
                if (mirrorTrait == null || !mirrorTrait.isMirroring((Player)packetSendEvent.getPlayer())) continue;
                if (mirrorTrait.mirrorName()) {
                    playerData.getUserProfile().setName(string);
                    playerData.getUserProfile().setUUID(userProfile.getUUID());
                }
                playerData.getUserProfile().setTextureProperties(userProfile.getTextureProperties());
                bl2 = true;
            }
            if (bl2) {
                wrapperPlayServerPlayerInfo.write();
            }
        } else if (packetSendEvent.getPacketType() == PacketType.Play.Server.PLAYER_INFO_UPDATE) {
            WrapperPlayServerPlayerInfoUpdate wrapperPlayServerPlayerInfoUpdate = new WrapperPlayServerPlayerInfoUpdate(packetSendEvent);
            if (!wrapperPlayServerPlayerInfoUpdate.getActions().contains(WrapperPlayServerPlayerInfoUpdate.Action.ADD_PLAYER)) {
                return;
            }
            boolean bl3 = false;
            UserProfile userProfile = packetSendEvent.getUser().getProfile();
            String string = lp.c(((Player)packetSendEvent.getPlayer()).getDisplayName(), userProfile.getUUID());
            for (WrapperPlayServerPlayerInfoUpdate.PlayerInfo playerInfo : wrapperPlayServerPlayerInfoUpdate.getEntries()) {
                MirrorTrait mirrorTrait = this.aTU.aTC.get(playerInfo.getGameProfile().getUUID());
                if (mirrorTrait == null || !mirrorTrait.isMirroring((Player)packetSendEvent.getPlayer())) continue;
                if (mirrorTrait.mirrorName()) {
                    playerInfo.getGameProfile().setName(string);
                    playerInfo.getGameProfile().setUUID(userProfile.getUUID());
                }
                playerInfo.setListed(mirrorTrait.getNPC().nx());
                playerInfo.getGameProfile().setTextureProperties(userProfile.getTextureProperties());
                bl3 = true;
            }
            if (bl3) {
                wrapperPlayServerPlayerInfoUpdate.write();
            }
        }
    }
}

