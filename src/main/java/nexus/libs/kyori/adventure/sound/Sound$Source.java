package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.util.Index;

public enum Sound$Source {
   MASTER("master"),
   MUSIC("music"),
   RECORD("record"),
   WEATHER("weather"),
   BLOCK("block"),
   HOSTILE("hostile"),
   NEUTRAL("neutral"),
   PLAYER("player"),
   AMBIENT("ambient"),
   VOICE("voice"),
   UI("ui");

   public static final Index<String, Sound$Source> NAMES = Index.create(Sound$Source.class, var0 -> var0.name);
   private final String name;

   private Sound$Source(String var3) {
      this.name = var3;
   }
}
