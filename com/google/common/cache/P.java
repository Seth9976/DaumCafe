package com.google.common.cache;

import com.google.common.base.j0;

public final class p implements q {
    @Override  // com.google.common.cache.q
    public void parse(s s0, String s1, String s2) {
        boolean z = false;
        j0.checkArgument(s2 == null, "recordStats does not take values");
        if(s0.g == null) {
            z = true;
        }
        j0.checkArgument(z, "recordStats already set");
        s0.g = Boolean.TRUE;
    }
}

