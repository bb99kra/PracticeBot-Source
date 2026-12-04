/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.oA;
import com.sheldera.practicebot.x.os;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.entity.Player;

final class oz {
    private final PracticeBotPlugin cxg;
    private final AtomicBoolean cxh = new AtomicBoolean();
    private volatile oA cxi;
    private volatile boolean cxj;

    oz(PracticeBotPlugin practiceBotPlugin) {
        this.cxg = practiceBotPlugin;
    }

    void a(Player player, String string, os os2, boolean bl2) {
        this.a(player, string, os2, bl2, false);
    }

    void i(Player player, String string) {
        this.a(player, string, null, true, true);
    }

    void b(Player player, String string, os os2, boolean bl2) {
        this.i(player, string);
        this.a(player, string, os2, bl2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(Player player, String string, os os2, boolean bl2, boolean bl3) {
        block8: {
            if (this.cxj || player == null) {
                return;
            }
            try {
                Object object;
                oA oA2 = this.cxi;
                if (oA2 == null) {
                    object = this;
                    synchronized (object) {
                        oA2 = this.cxi;
                        if (oA2 == null) {
                            this.cxi = oA2 = oA.be(player);
                        }
                    }
                }
                object = bl3 ? oA2.dj(string) : oA2.a(string, os2, bl2);
                oA2.sendPacket(player, object);
            }
            catch (ReflectiveOperationException | RuntimeException exception) {
                this.cxj = true;
                if (!this.cxh.compareAndSet(false, true)) break block8;
                this.cxg.getLogger().warning("Folia nameplate packet support is unavailable: " + exception.getClass().getSimpleName() + ": " + exception.getMessage());
            }
        }
    }
}

