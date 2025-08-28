package com.google.common.util.concurrent;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;

public final class v0 {
    public final ImmutableList a;
    public volatile boolean b;

    public v0(ImmutableList immutableList0) {
        super();
        this.a = (ImmutableList)j0.checkNotNull(immutableList0);
    }

    public final Object getDone(x0 x00) {
        j0.checkState(this.b);
        j0.checkArgument(this.a.contains(x00));
        return b1.getDone(x00.c);
    }
}

