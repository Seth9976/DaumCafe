package com.google.common.collect;

public final class g2 extends h {
    public final x7 d;
    public x7 e;
    public final AsSet f;

    public g2(AsSet immutableRangeSet$AsSet0) {
        this.f = immutableRangeSet$AsSet0;
        super();
        this.d = ImmutableRangeSet.this.ranges.iterator();
        this.e = O2.e;
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        while(!this.e.hasNext()) {
            x7 x70 = this.d;
            if(x70.hasNext()) {
                Object object0 = x70.next();
                this.e = ContiguousSet.create(((Range)object0), this.f.domain).iterator();
                continue;
            }
            this.b = AbstractIterator.State.DONE;
            return null;
        }
        return this.e.next();
    }
}

