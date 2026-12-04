package com.sheldera.nexusnpc.api.ai.speech;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Entity;

public class SpeechContext implements Iterable<Talkable> {
   private String message;
   private List<Talkable> aqi = Collections.emptyList();
   private Talkable aqj = null;

   public SpeechContext(NPC var1, String var2) {
      if (var1 != null) {
         this.c(var1.jw());
      }

      this.message = var2;
   }

   public SpeechContext(NPC var1, String var2, Entity var3) {
      this(var1, var2);
      if (var3 != null) {
         this.b(var3);
      }
   }

   public SpeechContext(String var1) {
      this.message = var1;
   }

   public SpeechContext(String var1, Entity var2) {
      this.message = var1;
      if (var2 != null) {
         this.b(var2);
      }
   }

   public SpeechContext b(Entity var1) {
      if (this.aqi.isEmpty()) {
         this.aqi = new ArrayList<>();
      }

      this.aqi.add(new TalkableEntity(var1));
      return this;
   }

   public SpeechContext c(List<Talkable> var1) {
      if (this.aqi.isEmpty()) {
         this.aqi = new ArrayList<>();
      }

      this.aqi.addAll(var1);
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
      return this.aqi.iterator();
   }

   public void br(String var1) {
      this.message = var1;
   }

   public void c(Entity var1) {
      this.aqj = new TalkableEntity(var1);
   }

   public int size() {
      return this.aqi.size();
   }
}
