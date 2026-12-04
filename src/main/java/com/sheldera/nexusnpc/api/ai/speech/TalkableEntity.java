/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 */
package com.sheldera.nexusnpc.api.ai.speech;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.speech.Talkable;
import com.sheldera.nexusnpc.api.ai.speech.event.SpeechBystanderEvent;
import com.sheldera.nexusnpc.api.ai.speech.event.SpeechTargetedEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class TalkableEntity
implements Talkable {
    private final Entity entity;
    private static final /* synthetic */ String aqk;
    private static final /* synthetic */ String aql;

    public TalkableEntity(Entity entity) {
        this.entity = entity;
    }

    public TalkableEntity(NPC nPC) {
        this.entity = nPC.jw();
    }

    @Override
    public int compareTo(Object object) {
        if (!(object instanceof Entity)) {
            return -1;
        }
        if (NexusCoreAPI.il().f((Entity)object) && NexusCoreAPI.il().f(this.entity) && NexusCoreAPI.il().e((Entity)object).iE().equals(NexusCoreAPI.il().e(this.entity).iE()) || this.entity.equals(object)) {
            return 0;
        }
        return 1;
    }

    @Override
    public Entity jw() {
        return this.entity;
    }

    @Override
    public String jx() {
        if (NexusCoreAPI.il().f(this.entity)) {
            return NexusCoreAPI.il().e(this.entity).mX();
        }
        if (this.entity instanceof Player) {
            return ((Player)this.entity).getName();
        }
        return this.entity.getType().name().replace(aqk, aql);
    }

    private void i(NPC nPC, String string) {
        if (!NexusCoreAPI.il().f(this.entity)) {
            Messaging.b((CommandSender)this.entity, (Object)string, nPC);
        }
    }

    @Override
    public void a(SpeechContext speechContext, String string) {
        SpeechBystanderEvent speechBystanderEvent = new SpeechBystanderEvent(this, speechContext, string);
        Bukkit.getServer().getPluginManager().callEvent((Event)speechBystanderEvent);
        if (speechBystanderEvent.isCancelled()) {
            return;
        }
        NPC nPC = NexusCoreAPI.il().e(speechBystanderEvent.jy().ju().jw());
        this.i(nPC, speechBystanderEvent.getMessage());
    }

    @Override
    public void b(SpeechContext speechContext, String string) {
        SpeechTargetedEvent speechTargetedEvent = new SpeechTargetedEvent(this, speechContext, string);
        Bukkit.getServer().getPluginManager().callEvent((Event)speechTargetedEvent);
        if (speechTargetedEvent.isCancelled()) {
            return;
        }
        NPC nPC = NexusCoreAPI.il().e(speechTargetedEvent.jy().ju().jw());
        this.i(nPC, speechTargetedEvent.getMessage());
    }

    static {
        aqk = nL.h("Pw==", -1666283569);
        aql = nL.h("dQ==", -1751790518);
    }
}

