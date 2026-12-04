/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.o1;
import java.lang.management.GarbageCollectorMXBean;
import javax.management.Notification;
import javax.management.NotificationListener;

final class p0
implements NotificationListener {
    p0() {
    }

    @Override
    public void handleNotification(Notification notification, Object object) {
        GarbageCollectorMXBean garbageCollectorMXBean = (GarbageCollectorMXBean)object;
        o1.b(garbageCollectorMXBean.getObjectName());
    }
}

