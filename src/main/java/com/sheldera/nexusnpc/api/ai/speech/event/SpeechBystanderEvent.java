/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.speech.event;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.speech.Talkable;
import com.sheldera.nexusnpc.api.ai.speech.event.SpeechEvent;

public class SpeechBystanderEvent
extends SpeechEvent {
    public SpeechBystanderEvent(Talkable talkable, SpeechContext speechContext, String string) {
        super(talkable, speechContext, string);
    }
}

