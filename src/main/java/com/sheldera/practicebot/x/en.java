/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ej;
import com.sheldera.practicebot.x.em;
import com.sheldera.practicebot.x.es;

class en {
    private final ej<T>[] pE = E.a(ej.class, 64);
    private int size = 0;
    final /* synthetic */ em pF;

    public en(em em2) {
        this.pF = em2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean d(ec<T> ec2) {
        ej ej2;
        if (!es.a(ec2, em.a(this.pF), em.b(this.pF), em.c(this.pF))) {
            return false;
        }
        if (em.d(this.pF) != null) {
            long l2 = -1L << ec2.bM() + 1;
            int n2 = 0;
            while (n2 < em.a(this.pF).length) {
                long[] lArray = em.a(this.pF);
                int n3 = n2++;
                lArray[n3] = lArray[n3] & l2;
            }
            if (ec2.bM() < 63 && !em.d(this.pF).a(ec2.bM() + 1, em.a(this.pF))) {
                return false;
            }
        }
        if ((ej2 = this.pE[this.size++]) == null) {
            ej2 = new ej(em.e(this.pF), em.a(this.pF));
            this.pE[this.size - 1] = ej2;
        }
        ej2.a(em.b(this.pF), em.c(this.pF), em.a(this.pF), ec2, em.d(this.pF));
        return true;
    }

    public ej<T> fD() {
        return this.pE[this.size - 1];
    }

    public ej<T> fE() {
        return this.pE[--this.size];
    }

    static /* synthetic */ int a(en en2, int n2) {
        en2.size = n2;
        return en2.size;
    }
}

