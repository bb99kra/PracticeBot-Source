package nexus.libs.kyori.adventure.bossbar;

import nexus.libs.kyori.adventure.util.Index;

public enum BossBar$Color {
   PINK("pink"),
   BLUE("blue"),
   RED("red"),
   GREEN("green"),
   YELLOW("yellow"),
   PURPLE("purple"),
   WHITE("white");

   public static final Index<String, BossBar$Color> NAMES = Index.create(BossBar$Color.class, var0 -> var0.name);
   private final String name;

   private BossBar$Color(String var3) {
      this.name = var3;
   }
}
