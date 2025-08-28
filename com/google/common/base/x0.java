package com.google.common.base;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class x0 {
    public final A0 a;
    public final A0 b;

    public x0(A0 a00, A0 a01) {
        super();
        this.a = a00;
        this.b = (A0)j0.checkNotNull(a01);
    }

    public Map split(CharSequence charSequence0) {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: this.a.split(charSequence0)) {
            Iterator iterator1 = this.b.c.iterator(this.b, ((String)object0));
            j0.checkArgument(iterator1.hasNext(), "Chunk [%s] is not a valid entry", ((String)object0));
            Object object1 = iterator1.next();
            j0.checkArgument(!linkedHashMap0.containsKey(((String)object1)), "Duplicate key [%s] found.", ((String)object1));
            j0.checkArgument(iterator1.hasNext(), "Chunk [%s] is not a valid entry", ((String)object0));
            Object object2 = iterator1.next();
            linkedHashMap0.put(((String)object1), ((String)object2));
            j0.checkArgument(!iterator1.hasNext(), "Chunk [%s] is not a valid entry", ((String)object0));
        }
        return Collections.unmodifiableMap(linkedHashMap0);
    }
}

