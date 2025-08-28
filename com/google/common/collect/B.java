package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Map.Entry;

public final class b extends s1 {
    public final Map.Entry b;
    public final AbstractBiMap c;

    public b(AbstractBiMap abstractBiMap0, Map.Entry map$Entry0) {
        super();
        this.c = abstractBiMap0;
        this.b = map$Entry0;
    }

    @Override  // com.google.common.collect.s1
    public final Map.Entry a() {
        return this.b;
    }

    @Override  // com.google.common.collect.w1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.s1
    public Object setValue(Object object0) {
        AbstractBiMap abstractBiMap0 = this.c;
        abstractBiMap0.checkValue(object0);
        j0.checkState(abstractBiMap0.entrySet().contains(this), "entry no longer in map");
        if(d0.equal(object0, this.getValue())) {
            return object0;
        }
        j0.checkArgument(!abstractBiMap0.containsValue(object0), "value already present: %s", object0);
        Object object1 = this.b.setValue(object0);
        j0.checkState(d0.equal(object0, abstractBiMap0.get(this.getKey())), "entry no longer in map");
        abstractBiMap0.updateInverseMap(this.getKey(), true, object1, object0);
        return object1;
    }
}

