package com.sheldera.nexusnpc.api.ai.speech.event;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.speech.Talkable;

public class SpeechTargetedEvent extends SpeechEvent {
   public SpeechTargetedEvent(Talkable var1, SpeechContext var2, String var3) {
      super(var1, var2, var3);
   }
}
