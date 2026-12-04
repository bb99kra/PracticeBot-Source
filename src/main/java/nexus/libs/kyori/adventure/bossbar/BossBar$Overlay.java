package nexus.libs.kyori.adventure.bossbar;

import nexus.libs.kyori.adventure.util.Index;

public enum BossBar$Overlay {
   PROGRESS("progress"),
   NOTCHED_6("notched_6"),
   NOTCHED_10("notched_10"),
   NOTCHED_12("notched_12"),
   NOTCHED_20("notched_20");

   public static final Index<String, BossBar$Overlay> NAMES = Index.create(BossBar$Overlay.class, var0 -> var0.name);
   private final String name;

   private BossBar$Overlay(String var3) {
      this.name = var3;
   }
}
