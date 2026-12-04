package com.sheldera.nexusnpc.api.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

class Messaging$DebugFormatter extends Formatter {
   private final SimpleDateFormat aKX;

   Messaging$DebugFormatter() {
      this.aKX = new SimpleDateFormat(aKY);
   }

   @Override
   public String format(LogRecord var1) {
      Throwable var2 = var1.getThrown();
      String var3 = this.aKX.format(var1.getMillis());
      var3 = var3 + aKZ + var1.getLevel().getName().toUpperCase(Locale.ROOT) + aLa;
      var3 = var3 + var1.getMessage() + '\n';
      if (var2 != null) {
         StringWriter var4 = new StringWriter();
         var2.printStackTrace(new PrintWriter(var4));
         return var3 + var4;
      } else {
         return var3;
      }
   }
}
