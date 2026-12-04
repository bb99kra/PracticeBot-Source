package com.sheldera.nexusnpc.api.command.exception;

import com.sheldera.nexusnpc.api.util.Messaging;

public class CommandException extends Exception {
   private static final long serialVersionUID = 870638193072101739L;

   public CommandException() {
   }

   public CommandException(String var1) {
      super(Messaging.ab(var1));
   }

   public CommandException(String var1, Object... var2) {
      super(Messaging.c(var1, var2));
   }

   public CommandException(Throwable var1) {
      super(var1);
   }

   @Override
   public Throwable fillInStackTrace() {
      return this;
   }
}
