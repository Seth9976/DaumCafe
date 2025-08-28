package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

public final class i6 extends AbstractSet {
    public final ImmutableMap b;

    public i6(Set set0) {
        super();
        j0.checkArgument(set0.size() <= 30, "Too many elements to create power set: %s > 30", set0.size());
        this.b = T4.e(set0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Set ? this.b.keySet().containsAll(((Set)object0)) : false;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof i6 ? this.b.keySet().equals(((i6)object0).b.keySet()) : super.equals(object0);
    }

    @Override
    public int hashCode() {
        return this.b.keySet().hashCode() << this.b.size() - 1;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Iterator iterator() {
        return new Z(this, this.size(), 2);
    }

    @Override
    public int size() {
        return 1 << this.b.size();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.b);
        return a.i(s.length() + 10, "powerSet(", s, ")");
    }
}

