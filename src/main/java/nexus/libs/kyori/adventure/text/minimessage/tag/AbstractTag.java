package nexus.libs.kyori.adventure.text.minimessage.tag;

import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.examination.Examinable;

abstract class AbstractTag implements Tag, Examinable {
   @Override
   public final String toString() {
      return Internals.toString(this);
   }
}
