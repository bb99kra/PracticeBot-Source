package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.io.File;

public class TemplateWorkspace {
   private final File aGB;
   private final File aGC;
   private final File aGD;

   public TemplateWorkspace(File var1) {
      this.aGC = var1;
      this.aGB = NexusCoreAPI.ie();
      this.aGD = new File(this.aGB, aGE);
   }

   public File v0(String var1) {
      File var2 = new File(this.aGC, var1);
      return var2.exists() && var2.getParentFile().equals(this.aGC) ? var2 : null;
   }
}
