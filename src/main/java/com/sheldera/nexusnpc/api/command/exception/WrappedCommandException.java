/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command.exception;

import com.sheldera.nexusnpc.api.command.exception.CommandException;

public class WrappedCommandException
extends CommandException {
    private static final long serialVersionUID = -4075721444847778918L;

    public WrappedCommandException(Throwable throwable) {
        super(throwable);
    }
}

