package com.google.common.cache;

import com.google.common.base.j0;

public final class o extends n {
    public final int a;

    public o(int v) {
        this.a = v;
        super();
    }

    @Override  // com.google.common.cache.n
    public final void a(s s0, long v) {
        if(this.a != 0) {
            boolean z = false;
            j0.checkArgument(s0.c == null, "maximum weight was already set to ", s0.c);
            Long long0 = s0.b;
            if(long0 == null) {
                z = true;
            }
            j0.checkArgument(z, "maximum size was already set to ", long0);
            s0.c = v;
            return;
        }
        boolean z1 = false;
        j0.checkArgument(s0.b == null, "maximum size was already set to ", s0.b);
        Long long1 = s0.c;
        if(long1 == null) {
            z1 = true;
        }
        j0.checkArgument(z1, "maximum weight was already set to ", long1);
        s0.b = v;
    }
}

