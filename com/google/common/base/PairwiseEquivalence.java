package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

final class PairwiseEquivalence extends P implements Serializable {
    final P elementEquivalence;
    private static final long serialVersionUID = 1L;

    public PairwiseEquivalence(P p0) {
        super();
        this.elementEquivalence = (P)j0.checkNotNull(p0);
    }

    public boolean doEquivalent(Iterable iterable0, Iterable iterable1) {
        Iterator iterator0 = iterable0.iterator();
        Iterator iterator1 = iterable1.iterator();
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            if(!this.elementEquivalence.equivalent(object0, object1)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return !iterator0.hasNext() && !iterator1.hasNext();
    }

    @Override  // com.google.common.base.P
    public boolean doEquivalent(Object object0, Object object1) {
        return this.doEquivalent(((Iterable)object0), ((Iterable)object1));
    }

    public int doHash(Iterable iterable0) {
        int v = 78721;
        for(Object object0: iterable0) {
            v = v * 0x616F + this.elementEquivalence.hash(object0);
        }
        return v;
    }

    @Override  // com.google.common.base.P
    public int doHash(Object object0) {
        return this.doHash(((Iterable)object0));
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof PairwiseEquivalence ? this.elementEquivalence.equals(((PairwiseEquivalence)object0).elementEquivalence) : false;
    }

    @Override
    public int hashCode() {
        return this.elementEquivalence.hashCode() ^ 0x46A3EB07;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.elementEquivalence);
        return z.k(s.length() + 11, s, ".pairwise()");
    }
}

