package com.google.common.collect;

public final class h2 extends h {
    public final x7 d;
    public x7 e;
    public final AsSet f;

    public h2(AsSet immutableRangeSet$AsSet0) {
        this.f = immutableRangeSet$AsSet0;
        super();
        this.d = ImmutableRangeSet.this.ranges.reverse().iterator();
        this.e = O2.e;
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        while(!this.e.hasNext()) {
            x7 x70 = this.d;
            if(x70.hasNext()) {
                Object object0 = x70.next();
                this.e = ContiguousSet.create(((Range)object0), this.f.domain).descendingIterator();
                continue;
            }
            this.b = AbstractIterator.State.DONE;
            return null;
        }
        return this.e.next();
    }
}

