package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Map;

public final class b7 implements Q {
    public final d7 b;

    public b7(d7 d70) {
        super();
        this.b = d70;
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Map)object0));
    }

    public Map apply(Map map0) {
        return T4.transformValues(map0, this.b.c);
    }
}

