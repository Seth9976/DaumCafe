package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.util.Map.Entry;

public final class b4 implements Q {
    public final p4 b;

    public b4(p4 p40) {
        super();
        this.b = p40;
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Map.Entry)object0));
    }

    public Map.Entry apply(Map.Entry map$Entry0) {
        j0.checkNotNull(this.b);
        j0.checkNotNull(map$Entry0);
        return new a4(map$Entry0, this.b);
    }
}

