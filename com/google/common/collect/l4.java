package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class L4 extends D4 {
    public final Map b;
    public final p4 c;

    public L4(Map map0, p4 p40) {
        super();
        this.b = (Map)j0.checkNotNull(map0);
        this.c = (p4)j0.checkNotNull(p40);
    }

    @Override  // com.google.common.collect.D4
    public final Iterator a() {
        Iterator iterator0 = this.b.entrySet().iterator();
        j0.checkNotNull(this.c);
        return S2.transform(iterator0, new b4(this.c));
    }

    @Override  // com.google.common.collect.D4
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override
    public Object get(Object object0) {
        Object object1 = this.b.get(object0);
        return object1 != null || this.b.containsKey(object0) ? this.c.transformEntry(object0, object1) : null;
    }

    @Override
    public Set keySet() {
        return this.b.keySet();
    }

    @Override
    public Object remove(Object object0) {
        Map map0 = this.b;
        if(map0.containsKey(object0)) {
            Object object1 = map0.remove(object0);
            return this.c.transformEntry(object0, object1);
        }
        return null;
    }

    @Override  // com.google.common.collect.D4
    public int size() {
        return this.b.size();
    }

    @Override
    public Collection values() {
        return new R4(this);
    }
}

