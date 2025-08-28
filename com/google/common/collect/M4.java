package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

public final class m4 extends o4 {
    public final n4 b;

    public m4(n4 n40) {
        this.b = n40;
        super();
    }

    @Override  // com.google.common.collect.o4
    public final Map a() {
        return this.b;
    }

    @Override
    public Iterator iterator() {
        return ((L)this.b).e.b();
    }
}

