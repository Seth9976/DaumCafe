package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public final class k5 extends h {
    public final int d;
    public Object e;
    public Object f;
    public final Object g;

    public k5(StandardTable standardTable0) {
        this.d = 3;
        super();
        this.g = (Map)standardTable0.factory.get();
        this.e = standardTable0.backingMap.values().iterator();
        this.f = O2.e;
    }

    public k5(V5 v50) {
        this.d = 2;
        this.g = v50;
        super();
        this.e = v50.b.iterator();
        this.f = v50.c.iterator();
    }

    public k5(u7 u70, Cut cut0, I5 i50, int v) {
        this.d = v;
        this.g = u70;
        this.f = i50;
        super();
        this.e = cut0;
    }

    public k5(x7 x70, Comparator comparator0) {
        this.d = 4;
        this.f = x70;
        this.g = comparator0;
        super();
    }

    public k5(Object object0, Iterator iterator0, Object object1, int v) {
        this.d = v;
        this.g = object0;
        this.e = iterator0;
        this.f = object1;
        super();
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        Range range2;
        switch(this.d) {
            case 0: {
                Iterator iterator1 = (Iterator)this.e;
                boolean z = iterator1.hasNext();
                l5 l50 = (l5)this.g;
                if(z) {
                    Object object1 = iterator1.next();
                    Object object2 = ((i5)object1).getElement();
                    return y5.immutableEntry(object2, Math.max(((i5)object1).getCount(), l50.c.count(object2)));
                }
                while(true) {
                    Iterator iterator2 = (Iterator)this.f;
                    if(!iterator2.hasNext()) {
                        break;
                    }
                    Object object3 = iterator2.next();
                    i5 i50 = (i5)object3;
                    Object object4 = i50.getElement();
                    if(!l50.b.contains(object4)) {
                        return y5.immutableEntry(object4, i50.getCount());
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 1: {
                Iterator iterator3 = (Iterator)this.e;
                boolean z1 = iterator3.hasNext();
                n5 n50 = (n5)this.g;
                if(z1) {
                    Object object5 = iterator3.next();
                    Object object6 = ((i5)object5).getElement();
                    int v = ((i5)object5).getCount();
                    return y5.immutableEntry(object6, n50.c.count(object6) + v);
                }
                while(true) {
                    Iterator iterator4 = (Iterator)this.f;
                    if(!iterator4.hasNext()) {
                        break;
                    }
                    Object object7 = iterator4.next();
                    i5 i51 = (i5)object7;
                    Object object8 = i51.getElement();
                    if(!n50.b.contains(object8)) {
                        return y5.immutableEntry(object8, i51.getCount());
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 2: {
                Iterator iterator5 = (Iterator)this.e;
                if(iterator5.hasNext()) {
                    return iterator5.next();
                }
                while(true) {
                    Iterator iterator6 = (Iterator)this.f;
                    if(!iterator6.hasNext()) {
                        break;
                    }
                    object9 = iterator6.next();
                    if(!((V5)this.g).b.contains(object9)) {
                        return object9;
                    }
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 3: {
                while(true) {
                    if(((Iterator)this.f).hasNext()) {
                        Object object10 = ((Iterator)this.f).next();
                        Map.Entry map$Entry0 = (Map.Entry)object10;
                        Object object11 = map$Entry0.getKey();
                        Map map0 = (Map)this.g;
                        if(map0.containsKey(object11)) {
                            continue;
                        }
                        map0.put(map$Entry0.getKey(), map$Entry0.getValue());
                        return map$Entry0.getKey();
                    }
                    Iterator iterator7 = (Iterator)this.e;
                    if(!iterator7.hasNext()) {
                        break;
                    }
                    Object object12 = iterator7.next();
                    this.f = ((Map)object12).entrySet().iterator();
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 4: {
                while(true) {
                    x7 x70 = (x7)this.f;
                    if(!x70.hasNext()) {
                        break;
                    }
                    Object object13 = x70.next();
                    if(this.e == null || ((Comparator)this.g).compare(object13, this.e) != 0) {
                        this.e = object13;
                        return object13;
                    }
                }
                this.e = null;
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 5: {
                if(!((u7)this.g).d.upperBound.isLessThan(((Cut)this.e)) && ((Cut)this.e) != Cut.aboveAll()) {
                    R2 r20 = (R2)(((I5)this.f));
                    if(r20.hasNext()) {
                        Range range1 = (Range)r20.next();
                        range2 = Range.create(((Cut)this.e), range1.lowerBound);
                        this.e = range1.upperBound;
                        return T4.immutableEntry(range2.lowerBound, range2);
                    }
                    range2 = Range.create(((Cut)this.e), Cut.aboveAll());
                    this.e = Cut.aboveAll();
                    return T4.immutableEntry(range2.lowerBound, range2);
                }
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            case 6: {
                if(((Cut)this.e) == Cut.belowAll()) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                R2 r21 = (R2)this.f;
                boolean z2 = r21.hasNext();
                u7 u70 = (u7)this.g;
                if(z2) {
                    Range range3 = (Range)r21.next();
                    Range range4 = Range.create(range3.upperBound, ((Cut)this.e));
                    this.e = range3.lowerBound;
                    if(u70.d.lowerBound.isLessThan(range4.lowerBound)) {
                        return T4.immutableEntry(range4.lowerBound, range4);
                    }
                }
                else if(u70.d.lowerBound.isLessThan(Cut.belowAll())) {
                    Range range5 = Range.create(Cut.belowAll(), ((Cut)this.e));
                    this.e = Cut.belowAll();
                    return T4.immutableEntry(Cut.belowAll(), range5);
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
                if(((Cut)this.f).isLessThan(((Range)object0).lowerBound)) {
                    this.b = AbstractIterator.State.DONE;
                    return null;
                }
                Range range0 = ((Range)object0).intersection(((w7)this.g).c);
                return T4.immutableEntry(range0.lowerBound, range0);
            }
        }
    }
}

