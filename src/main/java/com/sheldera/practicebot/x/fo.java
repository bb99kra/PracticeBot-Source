package com.sheldera.practicebot.x;

import java.io.IOException;

final class fo extends RuntimeException {
   private static final long serialVersionUID = 1L;
   final IOException ais;

   fo(IOException var1) {
      super(var1);
      this.ais = var1;
   }
}
