/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.hp;
import com.sheldera.practicebot.x.nL;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;

class ho
implements hp {
    private final CompletableFuture<Path> bid;
    private Path bie;
    private static final /* synthetic */ String bif;

    public ho(CompletableFuture<Path> completableFuture) {
        this.bid = completableFuture;
    }

    @Override
    public void cancel() {
        this.bid.cancel(true);
    }

    @Override
    public Path pJ() {
        return this.bie;
    }

    @Override
    public CancelReason pK() {
        if (this.bid.isDone()) {
            try {
                this.bie = this.bid.join();
            }
            catch (CancellationException cancellationException) {
                Messaging.d(bif);
                return null;
            }
            catch (Exception exception) {
                if (Messaging.ow()) {
                    exception.printStackTrace();
                }
                return CancelReason.STUCK;
            }
        }
        return null;
    }

    static {
        bif = nL.h("DGblzKP1fQWr990VG9niOEhkRcksTOHYudY=", -129793447);
    }
}

