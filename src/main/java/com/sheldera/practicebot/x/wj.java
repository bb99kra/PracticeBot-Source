package com.sheldera.practicebot.x;

import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Objects;

public class wj extends URLClassLoader {
   public wj(URL... var1) {
      super(Objects.requireNonNull(var1, "urls"), ClassLoader.getSystemClassLoader().getParent());
   }

   @Override
   public void addURL(URL var1) {
      super.addURL(var1);
   }

   public void f(Path var1) {
      try {
         this.addURL(Objects.requireNonNull(var1, "path").toUri().toURL());
      } catch (MalformedURLException var3) {
         throw new IllegalArgumentException(var3);
      }
   }

   static {
      ClassLoader.registerAsParallelCapable();
   }
}
