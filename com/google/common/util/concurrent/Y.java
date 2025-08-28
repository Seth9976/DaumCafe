package com.google.common.util.concurrent;

import java.util.Set;
import kotlin.jvm.internal.z;

public final class y extends z {
    @Override  // kotlin.jvm.internal.z
    public final void g(w w0, Set set0) {
        __monitor_enter(w0);
        if(w0.i == null) {
            w0.i = set0;
        }
        __monitor_exit(w0);
    }

    @Override  // kotlin.jvm.internal.z
    public final int p(w w0) {
        __monitor_enter(w0);
        int v = w0.j - 1;
        w0.j = v;
        __monitor_exit(w0);
        return v;
    }
}

