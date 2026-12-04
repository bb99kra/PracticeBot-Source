/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.command.CommandContext;
import java.lang.annotation.Annotation;
import org.bukkit.command.CommandSender;

public interface CommandAnnotationProcessor {
    public Class<? extends Annotation> kx();

    public void a(CommandSender var1, CommandContext var2, Annotation var3, Object[] var4);
}

