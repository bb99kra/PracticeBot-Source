package com.sheldera.nexusnpc.api.event;

import org.bukkit.event.Event;

public abstract class NexusEvent extends Event {
   public NexusEvent() {
   }

   protected NexusEvent(boolean var1) {
      super(var1);
   }
}
