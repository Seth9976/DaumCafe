package com.google.common.cache;

import com.google.common.base.j0;
import java.util.concurrent.TimeUnit;

public final class i extends k {
    public final int a;

    public i(int v) {
        this.a = v;
        super();
    }

    @Override  // com.google.common.cache.k
    public final void a(s s0, long v, TimeUnit timeUnit0) {
        switch(this.a) {
            case 0: {
                j0.checkArgument(s0.k == null, "expireAfterAccess already set");
                s0.j = v;
                s0.k = timeUnit0;
                return;
            }
            case 1: {
                j0.checkArgument(s0.m == null, "refreshAfterWrite already set");
                s0.l = v;
                s0.m = timeUnit0;
                return;
            }
            default: {
                j0.checkArgument(s0.i == null, "expireAfterWrite already set");
                s0.h = v;
                s0.i = timeUnit0;
            }
        }
    }
}

