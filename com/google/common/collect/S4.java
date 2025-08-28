package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Map.Entry;

public final class s4 extends s1 {
    public final Map.Entry b;
    public final S6 c;

    public s4(S6 s60, Map.Entry map$Entry0) {
        super();
        this.c = s60;
        this.b = map$Entry0;
    }

    @Override  // com.google.common.collect.s1
    public final Map.Entry a() {
        return this.b;
    }

    @Override  // com.google.common.collect.w1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.s1
    public Object setValue(Object object0) {
        Object object1 = this.getKey();
        j0.checkArgument(((t4)this.c.d).b.b(object1, object0));
        return super.setValue(object0);
    }
}

