package com.sheldera.nexusnpc.api.util;

import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

class Translator$SaveResource implements Runnable {
   private final String aNM;
   private final String aNN;
   private final File aNO;

   Translator$SaveResource(File var1, String var2, String var3) {
      this.aNO = var1;
      this.aNM = var2;
      this.aNN = var3;
   }

   @Override
   public void run() {
      File var1 = new File(this.aNO, this.aNM);
      if (!var1.exists()) {
         try {
            this.aNO.mkdirs();
            File var2 = File.createTempFile(this.aNM, null, this.aNO);
            var2.deleteOnExit();

            try (InputStream var3 = nL.a(Translator.class.getResourceAsStream(this.aNN))) {
               Files.copy(var3, var2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            if (!var1.exists()) {
               var2.renameTo(var1);
            }
         } catch (IOException var8) {
            var8.printStackTrace();
         }
      }
   }
}
