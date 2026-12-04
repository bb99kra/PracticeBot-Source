package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.examination.Examinable;

public interface DataComponentValue extends Examinable {
   static DataComponentValue$Removed removed() {
      return RemovedDataComponentValueImpl.REMOVED;
   }
}
