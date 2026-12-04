package com.sheldera.nexusnpc.api.command.exception;

public class CommandUsageException extends CommandException {
   private String ayw;
   private static final long serialVersionUID = -6761418114414516542L;

   public CommandUsageException() {
      this(null, null);
   }

   public CommandUsageException(String var1, String var2) {
      super(var1);
      this.ayw = var2;
   }

   public String kT() {
      return this.ayw;
   }

   public void h0(String var1) {
      this.ayw = var1;
   }
}
