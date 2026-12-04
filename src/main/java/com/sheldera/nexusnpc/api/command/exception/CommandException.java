/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command.exception;

import com.sheldera.nexusnpc.api.util.Messaging;

public class CommandException
extends Exception {
    private static final long serialVersionUID = 870638193072101739L;

    public CommandException() {
    }

    public CommandException(String string) {
        super(Messaging.ab(string));
    }

    public CommandException(String string, Object ... objectArray) {
        super(Messaging.c(string, objectArray));
    }

    public CommandException(Throwable throwable) {
        super(throwable);
    }

    @Override
    public Throwable fillInStackTrace() {
        return this;
    }
}

