package com.google.common.collect;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class N6 extends P6 {
    public final O6 c;

    public N6(O6 o60) {
        this.c = o60;
        super(o60.e);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Map.Entry && ((Map.Entry)object0).getKey() != null && ((Map.Entry)object0).getValue() instanceof Map && n0.c(((Map.Entry)object0), this.c.e.backingMap.entrySet());
    }

    @Override
    public Iterator iterator() {
        Set set0 = this.c.e.backingMap.keySet();
        M6 m60 = new M6(this);
        return new K2(set0.iterator(), m60, 1);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean remove(Object object0) {
        return object0 instanceof Map.Entry && ((Map.Entry)object0).getKey() != null && ((Map.Entry)object0).getValue() instanceof Map && this.c.e.backingMap.entrySet().remove(((Map.Entry)object0));
    }

    @Override
    public int size() {
        return this.c.e.backingMap.size();
    }
}

