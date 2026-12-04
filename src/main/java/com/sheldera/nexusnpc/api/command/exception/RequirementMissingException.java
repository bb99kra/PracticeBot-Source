/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command.exception;

import com.sheldera.nexusnpc.api.command.exception.CommandException;

public class RequirementMissingException
extends CommandException {
    private static final long serialVersionUID = -4299721983654504028L;

    public RequirementMissingException(String string) {
        super(string);
    }
}

