package com.sheldera.practicebot.x;

import java.util.Locale;

public enum il {
   CYCLE,
   LINEAR,
   RANDOM,
   SEQUENTIAL;

   @Override
   public String toString() {
      return this.name().charAt(0) + this.name().substring(1).toLowerCase(Locale.ROOT);
   }
}
