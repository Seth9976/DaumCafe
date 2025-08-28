package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Map.Entry;

public final class a3 extends j7 {
    public final f3 c;

    public a3(f3 f30, f3 f31) {
        this.c = f31;
        super(f30);
    }

    @Override  // com.google.common.collect.i7
    public final Object a(Object object0) {
        return ((Map.Entry)object0).getValue();
    }

    @Override  // com.google.common.collect.j7
    public void set(Object object0) {
        j0.checkState(this.c.d != null);
        this.c.d.c = object0;
    }
}

