package com.google.common.collect;

import java.util.Collection;

public final class w4 extends H4 {
    public final x4 c;

    public w4(x4 x40, x4 x41) {
        this.c = x40;
        super(x41);
    }

    @Override  // com.google.common.collect.h6
    public boolean removeAll(Collection collection0) {
        return v4.c(this.c.b, this.c.c, collection0);
    }

    @Override  // com.google.common.collect.h6
    public boolean retainAll(Collection collection0) {
        return v4.d(this.c.b, this.c.c, collection0);
    }
}

