package nexus.libs.megavex.scoreboardlibrary.api.objective;

public class ObjectiveDisplaySlot$PlayerList implements ObjectiveDisplaySlot {
   private static final ObjectiveDisplaySlot$PlayerList INSTANCE = new ObjectiveDisplaySlot$PlayerList();

   private ObjectiveDisplaySlot$PlayerList() {
   }

   @Override
   public String toString() {
      return "PlayerList";
   }
}
