package com.sheldera.practicebot.x;

import java.lang.management.GarbageCollectorMXBean;
import javax.management.Notification;
import javax.management.NotificationListener;

final class p0 implements NotificationListener {
   @Override
   public void handleNotification(Notification var1, Object var2) {
      GarbageCollectorMXBean var3 = (GarbageCollectorMXBean)var2;
      o1.b(var3.getObjectName());
   }
}
