package com.google.common.cache;

import com.google.common.base.E0;

public final class m0 implements E0 {
    public l0 get() {
        return new LongAdder();
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }
}

