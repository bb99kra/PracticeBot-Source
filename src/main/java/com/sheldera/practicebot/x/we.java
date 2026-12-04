package com.sheldera.practicebot.x;

import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Objects;
import org.bukkit.plugin.Plugin;

public class we extends wi {
   private final wk dJU;

   public we(Plugin var1) {
      this(var1, "lib");
   }

   public we(Plugin var1, String var2) {
      super(new wn(Objects.requireNonNull(var1, "plugin").getLogger()), var1.getDataFolder().toPath(), var2);
      this.dJU = new wk((URLClassLoader)var1.getClass().getClassLoader(), this);
   }

   @Override
   protected void e(Path var1) {
      this.dJU.e(var1);
   }
}
