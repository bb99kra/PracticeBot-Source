/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.nL;
import java.io.File;

public class TemplateWorkspace {
    private final File aGB;
    private final File aGC;
    private final File aGD;
    private static final /* synthetic */ String aGE;

    public TemplateWorkspace(File file) {
        this.aGC = file;
        this.aGB = NexusCoreAPI.ie();
        this.aGD = new File(this.aGB, aGE);
    }

    public File v0(String string) {
        File file = new File(this.aGC, string);
        return file.exists() && file.getParentFile().equals(this.aGC) ? file : null;
    }

    static {
        aGE = nL.h("moX9cALCdt4E", -2081871554);
    }
}

