package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.math.d;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

public final class k0 extends AbstractCollection {
    public final ImmutableList b;

    public k0(ImmutableList immutableList0) {
        super();
        this.b = immutableList0;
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
        return new l0(this.b);
    }

    @Override
    public int size() {
        return d.factorial(this.b.size());
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.b);
        return a.i(s.length() + 14, "permutations(", s, ")");
    }
}

