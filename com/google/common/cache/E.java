package com.google.common.cache;

import com.google.common.base.E0;

public final class e implements E0 {
    public b get() {
        return new a();
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }
}

