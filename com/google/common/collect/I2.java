package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collections;

public final class i2 {
    public final ArrayList a;

    public i2() {
        super();
        this.a = p3.newArrayList();
    }

    public i2 add(Range range0) {
        j0.checkArgument(!range0.isEmpty(), "range must not be empty, but was %s", range0);
        this.a.add(range0);
        return this;
    }

    public i2 addAll(N5 n50) {
        return this.addAll(n50.asRanges());
    }

    public i2 addAll(Iterable iterable0) {
        for(Object object0: iterable0) {
            this.add(((Range)object0));
        }
        return this;
    }

    public ImmutableRangeSet build() {
        R1 r10 = new R1(this.a.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        Collections.sort(this.a, Range.rangeLexOrdering());
        I5 i50 = S2.peekingIterator(this.a.iterator());
        while(((R2)i50).hasNext()) {
            Range range0;
            for(range0 = (Range)((R2)i50).next(); ((R2)i50).hasNext(); range0 = range0.span(((Range)((R2)i50).next()))) {
                Range range1 = (Range)((R2)i50).peek();
                if(!range0.isConnected(range1)) {
                    break;
                }
                j0.checkArgument(range0.intersection(range1).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", range0, range1);
            }
            r10.add(range0);
        }
        ImmutableList immutableList0 = r10.build();
        if(immutableList0.isEmpty()) {
            return ImmutableRangeSet.of();
        }
        return immutableList0.size() != 1 || !((Range)D2.getOnlyElement(immutableList0)).equals(Range.all()) ? new ImmutableRangeSet(immutableList0) : ImmutableRangeSet.all();
    }
}

