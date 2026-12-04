/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.api.ai.speech;

import com.sheldera.nexusnpc.api.ai.speech.Talkable;
import com.sheldera.nexusnpc.api.ai.speech.TalkableEntity;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Entity;

public class SpeechContext
implements Iterable<Talkable> {
    private String message;
    private List<Talkable> aqi = Collections.emptyList();
    private Talkable aqj = null;

    public SpeechContext(NPC nPC, String string) {
        if (nPC != null) {
            this.c(nPC.jw());
        }
        this.message = string;
    }

    public SpeechContext(NPC nPC, String string, Entity entity) {
        this(nPC, string);
        if (entity != null) {
            this.b(entity);
        }
    }

    public SpeechContext(String string) {
        this.message = string;
    }

    public SpeechContext(String string, Entity entity) {
        this.message = string;
        if (entity != null) {
            this.b(entity);
        }
    }

    public SpeechContext b(Entity entity) {
        if (this.aqi.isEmpty()) {
            this.aqi = new ArrayList<Talkable>();
        }
        this.aqi.add(new TalkableEntity(entity));
        return this;
    }

    public SpeechContext c(List<Talkable> list) {
        if (this.aqi.isEmpty()) {
            this.aqi = new ArrayList<Talkable>();
        }
        this.aqi.addAll(list);
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public Talkable ju() {
        return this.aqj;
    }

    public boolean jv() {
        return !this.aqi.isEmpty();
    }

    @Override
    public Iterator<Talkable> iterator() {
        Iterator<Talkable> iterator = this.aqi.iterator();
        return iterator;
    }

    public void br(String string) {
        this.message = string;
    }

    public void c(Entity entity) {
        this.aqj = new TalkableEntity(entity);
    }

    public int size() {
        return this.aqi.size();
    }
}

