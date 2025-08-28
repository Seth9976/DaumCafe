package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.math.d;
import java.util.AbstractCollection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class i0 extends AbstractCollection {
    public final ImmutableList b;
    public final Comparator c;
    public final int d;

    public i0(Iterable iterable0, Comparator comparator0) {
        super();
        int v3;
        ImmutableList immutableList0 = ImmutableList.sortedCopyOf(comparator0, iterable0);
        this.b = immutableList0;
        this.c = comparator0;
        int v = 1;
        int v1 = 1;
        for(int v2 = 1; true; ++v2) {
            if(v >= immutableList0.size()) {
                v3 = d.saturatedMultiply(v1, d.binomial(v, v2));
                break;
            }
            if(comparator0.compare(immutableList0.get(v - 1), immutableList0.get(v)) < 0) {
                v1 = d.saturatedMultiply(v1, d.binomial(v, v2));
                if(v1 == 0x7FFFFFFF) {
                    v3 = 0x7FFFFFFF;
                    break;
                }
                v2 = 0;
            }
            ++v;
        }
        this.d = v3;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean contains(Object object0) {
        return object0 instanceof List ? n0.a(this.b, ((List)object0)) : false;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Iterator iterator() {
        return new j0(this.b, this.c);
    }

    @Override
    public int size() {
        return this.d;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.b);
        return a.i(s.length() + 30, "orderedPermutationCollection(", s, ")");
    }
}

