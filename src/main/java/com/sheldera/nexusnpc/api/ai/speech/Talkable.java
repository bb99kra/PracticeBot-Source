package com.sheldera.nexusnpc.api.ai.speech;

import org.bukkit.entity.Entity;

public interface Talkable extends Comparable<Object> {
   Entity jw();

   String jx();

   void a(SpeechContext var1, String var2);

   void b(SpeechContext var1, String var2);
}
