package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

public final class t3 implements V3 {
    @Override  // com.google.common.collect.V3
    public void clear() {
    }

    @Override  // com.google.common.collect.V3
    public V3 copyFor(ReferenceQueue referenceQueue0, A3 a30) {
        if(a30 != null) {
            throw new ClassCastException();
        }
        return this;
    }

    public V3 copyFor(ReferenceQueue referenceQueue0, w3 w30) [...] // Inlined contents

    @Override  // com.google.common.collect.V3
    public Object get() {
        return null;
    }

    @Override  // com.google.common.collect.V3
    public A3 getEntry() {
        return null;
    }

    public w3 getEntry() [...] // Inlined contents
}

