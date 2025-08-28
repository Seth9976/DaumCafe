package com.google.common.cache;

import com.google.common.base.E0;

public final class n0 implements E0 {
    public l0 get() {
        return new LongAddables.PureJavaLongAddable(null);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }
}

