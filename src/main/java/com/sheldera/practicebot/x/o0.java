/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.io.BufferedReader;
import java.io.IOException;

public class o0 {
    private final BufferedReader cZ;
    private String da = null;
    private int db = 0;

    public o0(BufferedReader bufferedReader) {
        this.cZ = bufferedReader;
        try {
            this.da = bufferedReader.readLine();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public String H() {
        try {
            String string = this.da.substring(this.db);
            this.da = this.cZ.readLine();
            if (this.da != null) {
                this.da = this.da.trim();
            }
            this.db = 0;
            return string;
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public void close() {
        try {
            this.cZ.close();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public boolean hasNext() {
        return this.da != null;
    }

    public String I() {
        String string;
        int n2;
        while ((n2 = this.da.indexOf(32, this.db)) == this.db) {
            ++this.db;
        }
        if (n2 < 0) {
            string = this.da.substring(this.db);
            this.H();
        } else {
            string = this.da.substring(this.db, n2);
            this.db = n2 + 1;
        }
        return string;
    }
}

