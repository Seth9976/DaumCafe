package com.google.common.collect;

public final class a2 extends x7 {
    public final x7 b;
    public x7 c;

    public a2(ImmutableMultimap immutableMultimap0) {
        super();
        this.b = immutableMultimap0.map.values().iterator();
        this.c = O2.e;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.c.hasNext() || this.b.hasNext();
    }

    @Override
    public Object next() {
        if(!this.c.hasNext()) {
            Object object0 = this.b.next();
            this.c = ((ImmutableCollection)object0).iterator();
        }
        return this.c.next();
    }
}

