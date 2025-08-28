package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Collection;

public final class g5 implements Q {
    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Collection)object0));
    }

    public Collection apply(Collection collection0) {
        return h5.a(collection0);
    }
}

