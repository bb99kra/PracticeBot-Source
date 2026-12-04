package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

public final class SidebarTask$UpdateLine extends SidebarTask {
   private final int line;
   private final boolean updateValue;
   private final boolean updateScore;

   public SidebarTask$UpdateLine(int var1, boolean var2, boolean var3) {
      this.line = var1;
      this.updateValue = var2;
      this.updateScore = var3;
   }

   public int line() {
      return this.line;
   }

   public boolean updateValue() {
      return this.updateValue;
   }

   public boolean updateScore() {
      return this.updateScore;
   }
}
