package nexus.libs.kyori.adventure.bossbar;

import nexus.libs.kyori.adventure.util.Index;

public enum BossBar$Flag {
   DARKEN_SCREEN("darken_screen"),
   PLAY_BOSS_MUSIC("play_boss_music"),
   CREATE_WORLD_FOG("create_world_fog");

   public static final Index<String, BossBar$Flag> NAMES = Index.create(BossBar$Flag.class, var0 -> var0.name);
   private final String name;

   private BossBar$Flag(String var3) {
      this.name = var3;
   }
}
