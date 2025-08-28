package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import java.util.Collection;
import java.util.Set;

public final class r4 extends v4 implements f0 {
    public final r4 h;

    public r4(f0 f00, k0 k00) {
        super(f00, k00);
        this.h = new r4(f00.inverse(), new q4(k00), this);
    }

    public r4(f0 f00, q4 q40, r4 r40) {
        super(f00, q40);
        this.h = r40;
    }

    @Override  // com.google.common.collect.f0
    public Object forcePut(Object object0, Object object1) {
        j0.checkArgument(this.b(object0, object1));
        return ((f0)this.e).forcePut(object0, object1);
    }

    @Override  // com.google.common.collect.f0
    public f0 inverse() {
        return this.h;
    }

    @Override  // com.google.common.collect.f0, com.google.common.collect.S4
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.f0
    public Set values() {
        return this.h.keySet();
    }
}

