package com.sheldera.nexusnpc.api.command;

import java.lang.annotation.Annotation;
import org.bukkit.command.CommandSender;

public interface CommandAnnotationProcessor {
   Class<? extends Annotation> kx();

   void a(CommandSender var1, CommandContext var2, Annotation var3, Object[] var4);
}
