package nexus.libs.megavex.scoreboardlibrary.api.objective;

public class ScoreFormat$Blank implements ScoreFormat {
   private static final ScoreFormat$Blank INSTANCE = new ScoreFormat$Blank();

   private ScoreFormat$Blank() {
   }

   @Override
   public String toString() {
      return "Blank";
   }
}
