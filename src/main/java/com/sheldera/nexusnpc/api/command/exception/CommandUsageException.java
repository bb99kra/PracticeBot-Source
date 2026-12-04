/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command.exception;

import com.sheldera.nexusnpc.api.command.exception.CommandException;

public class CommandUsageException
extends CommandException {
    private String ayw;
    private static final long serialVersionUID = -6761418114414516542L;

    public CommandUsageException() {
        this((String)null, (String)null);
    }

    public CommandUsageException(String string, String string2) {
        super(string);
        this.ayw = string2;
    }

    public String kT() {
        return this.ayw;
    }

    public void h0(String string) {
        this.ayw = string;
    }
}

