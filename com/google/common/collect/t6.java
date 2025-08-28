package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Map;

public final class T6 implements Q {
    public final Synchronized.SynchronizedTable b;

    public T6(Synchronized.SynchronizedTable synchronized$SynchronizedTable0) {
        super();
        this.b = synchronized$SynchronizedTable0;
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Map)object0));
    }

    public Map apply(Map map0) {
        return new Synchronized.SynchronizedMap(map0, this.b.mutex);
    }
}

