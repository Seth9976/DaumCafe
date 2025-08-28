package com.google.common.cache;

import com.google.common.base.j0;

public final class j extends l {
    public final int a;

    public j(int v) {
        this.a = v;
        super();
    }

    @Override  // com.google.common.cache.l
    public final void a(s s0, int v) {
        if(this.a != 0) {
            j0.checkArgument(s0.a == null, "initial capacity was already set to ", s0.a);
            s0.a = v;
            return;
        }
        j0.checkArgument(s0.d == null, "concurrency level was already set to ", s0.d);
        s0.d = v;
    }
}

