package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.internal.Internals;

abstract class PayloadImpl implements ClickEvent$Payload {
   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
