package com.google.common.collect;

import com.google.common.base.k0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

public final class j0 extends h {
    public final int d;
    public Object e;
    public final Object f;

    public j0(D6 d60) {
        this.d = 7;
        this.f = d60;
        super();
        this.e = d60.f.backingMap.entrySet().iterator();
    }

    public j0(O0 o00) {
        this.d = 1;
        this.f = o00;
        super();
        this.e = o00.b.e.b.asMap().entrySet().iterator();
    }

    public j0(W5 w50) {
        this.d = 4;
        this.f = w50;
        super();
        this.e = w50.b.iterator();
    }

    public j0(X5 x50) {
        this.d = 5;
        this.f = x50;
        super();
        this.e = x50.b.iterator();
    }

    public j0(c6 c60) {
        this.d = 6;
        this.f = c60;
        super();
        this.e = new BitSet(c60.c.size());
    }

    public j0(Iterator iterator0, int v, Object object0) {
        this.d = v;
        this.f = object0;
        this.e = iterator0;
        super();
    }

    public j0(Iterator iterator0, k0 k00) {
        this.d = 2;
        this.e = iterator0;
        this.f = k00;
        super();
    }

    public j0(List list0, Comparator comparator0) {
        this.d = 0;
        super();
        this.e = p3.newArrayList(list0);
        this.f = comparator0;
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        switch(this.d) {
            case 0: {
                ArrayList arrayList0 = (ArrayList)this.e;
                if(arrayList0 == null) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                ImmutableList immutableList0 = ImmutableList.copyOf(arrayList0);
                Objects.requireNonNull(((ArrayList)this.e));
                int v;
                for(v = ((ArrayList)this.e).size() - 2; true; --v) {
                    Comparator comparator0 = (Comparator)this.f;
                    if(v < 0) {
                        v = -1;
                        break;
                    }
                    if(comparator0.compare(((ArrayList)this.e).get(v), ((ArrayList)this.e).get(v + 1)) < 0) {
                        break;
                    }
                }
                if(v == -1) {
                    this.e = null;
                    return immutableList0;
                }
                Objects.requireNonNull(((ArrayList)this.e));
                Objects.requireNonNull(((ArrayList)this.e));
                Object object1 = ((ArrayList)this.e).get(v);
                for(int v1 = ((ArrayList)this.e).size() - 1; v1 > v; --v1) {
                    if(comparator0.compare(object1, ((ArrayList)this.e).get(v1)) < 0) {
                        Collections.swap(((ArrayList)this.e), v, v1);
                        Collections.reverse(((ArrayList)this.e).subList(v + 1, ((ArrayList)this.e).size()));
                        return immutableList0;
                    }
                }
                throw new AssertionError("this statement should be unreachable");
            }
            case 1: {
                while(true) {
                    Iterator iterator1 = (Iterator)this.e;
                    if(!iterator1.hasNext()) {
                        break;
                    }
                    Object object2 = iterator1.next();
                    Object object3 = ((Map.Entry)object2).getKey();
                    Collection collection0 = W0.a(((Collection)((Map.Entry)object2).getValue()), new V0(((O0)this.f).b.e, object3));
                    if(!collection0.isEmpty()) {
                        return T4.immutableEntry(object3, collection0);
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 2: {
                while(true) {
                    Iterator iterator2 = (Iterator)this.e;
                    if(!iterator2.hasNext()) {
                        break;
                    }
                    Object object4 = iterator2.next();
                    if(((k0)this.f).apply(object4)) {
                        return object4;
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 3: {
                while(true) {
                    Iterator iterator3 = (Iterator)this.e;
                    if(!iterator3.hasNext()) {
                        break;
                    }
                    Object object5 = iterator3.next();
                    Object object6 = ((i5)object5).getElement();
                    int v2 = Math.min(((i5)object5).getCount(), ((m5)this.f).c.count(object6));
                    if(v2 > 0) {
                        return y5.immutableEntry(object6, v2);
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 4: {
                while(true) {
                    Iterator iterator4 = (Iterator)this.e;
                    if(!iterator4.hasNext()) {
                        break;
                    }
                    Object object7 = iterator4.next();
                    if(((W5)this.f).c.contains(object7)) {
                        return object7;
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 5: {
                while(true) {
                    Iterator iterator5 = (Iterator)this.e;
                    if(!iterator5.hasNext()) {
                        break;
                    }
                    Object object8 = iterator5.next();
                    if(!((X5)this.f).c.contains(object8)) {
                        return object8;
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 6: {
                BitSet bitSet0 = (BitSet)this.e;
                c6 c60 = (c6)this.f;
                if(bitSet0.isEmpty()) {
                    bitSet0.set(0, c60.b);
                    return new b6(this, ((BitSet)bitSet0.clone()));
                }
                int v3 = bitSet0.nextSetBit(0);
                int v4 = bitSet0.nextClearBit(v3);
                if(v4 == c60.c.size()) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                int v5 = v4 - v3 - 1;
                bitSet0.set(0, v5);
                bitSet0.clear(v5, v4);
                bitSet0.set(v4);
                return new b6(this, ((BitSet)bitSet0.clone()));
            }
            case 7: {
                while(true) {
                    Iterator iterator6 = (Iterator)this.e;
                    if(!iterator6.hasNext()) {
                        break;
                    }
                    Object object9 = iterator6.next();
                    Map.Entry map$Entry0 = (Map.Entry)object9;
                    if(((Map)map$Entry0.getValue()).containsKey(((D6)this.f).e)) {
                        return new A6(this, map$Entry0);
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 8: {
                Iterator iterator7 = (Iterator)this.e;
                if(!iterator7.hasNext()) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                Object object10 = iterator7.next();
                if(((v7)this.f).c.upperBound.isLessThan(((Range)object10).upperBound)) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                return T4.immutableEntry(((Range)object10).upperBound, ((Range)object10));
            }
            case 9: {
                R2 r20 = (R2)this.e;
                if(!r20.hasNext()) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                Range range1 = (Range)r20.next();
                if(((v7)this.f).c.lowerBound.isLessThan(range1.upperBound)) {
                    return T4.immutableEntry(range1.upperBound, range1);
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            default: {
                Iterator iterator0 = (Iterator)this.e;
                if(!iterator0.hasNext()) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                Object object0 = iterator0.next();
                w7 w70 = (w7)this.f;
                if(w70.c.lowerBound.compareTo(((Range)object0).upperBound) >= 0) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                Range range0 = ((Range)object0).intersection(w70.c);
                if(w70.b.contains(range0.lowerBound)) {
                    return T4.immutableEntry(range0.lowerBound, range0);
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
        }
    }
}

