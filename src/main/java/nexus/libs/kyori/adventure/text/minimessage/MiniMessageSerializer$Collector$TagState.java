package nexus.libs.kyori.adventure.text.minimessage;

enum MiniMessageSerializer$Collector$TagState {
   TEXT(false),
   MID(true),
   MID_SELF_CLOSING(true);

   final boolean isTag;

   private MiniMessageSerializer$Collector$TagState(boolean var3) {
      this.isTag = var3;
   }
}
