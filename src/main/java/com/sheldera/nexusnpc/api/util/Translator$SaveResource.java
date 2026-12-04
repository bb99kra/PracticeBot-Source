/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.Translator;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

class Translator$SaveResource
implements Runnable {
    private final String aNM;
    private final String aNN;
    private final File aNO;

    Translator$SaveResource(File file, String string, String string2) {
        this.aNO = file;
        this.aNM = string;
        this.aNN = string2;
    }

    @Override
    public void run() {
        File file = new File(this.aNO, this.aNM);
        if (file.exists()) {
            return;
        }
        try {
            this.aNO.mkdirs();
            File file2 = File.createTempFile(this.aNM, null, this.aNO);
            file2.deleteOnExit();
            try (InputStream inputStream = nL.a(Translator.class.getResourceAsStream(this.aNN));){
                Files.copy(inputStream, file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            if (!file.exists()) {
                file2.renameTo(file);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }
}

