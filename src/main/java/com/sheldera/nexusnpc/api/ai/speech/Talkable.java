/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.api.ai.speech;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import org.bukkit.entity.Entity;

public interface Talkable
extends Comparable<Object> {
    public Entity jw();

    public String jx();

    public void a(SpeechContext var1, String var2);

    public void b(SpeechContext var1, String var2);
}

