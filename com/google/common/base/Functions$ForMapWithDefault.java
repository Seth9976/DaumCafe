package com.google.common.base;

import java.io.Serializable;
import java.util.Map;

class Functions.ForMapWithDefault implements Q, Serializable {
    final Object defaultValue;
    final Map map;
    private static final long serialVersionUID;

    public Functions.ForMapWithDefault(Map map0, Object object0) {
        super();
        this.map = (Map)j0.checkNotNull(map0);
        this.defaultValue = object0;
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        Object object1 = this.map.get(object0);
        return object1 != null || this.map.containsKey(object0) ? object1 : this.defaultValue;
    }

    // 去混淆评级： 低(30)
    @Override  // com.google.common.base.Q
    public boolean equals(Object object0) {
        return object0 instanceof Functions.ForMapWithDefault && this.map.equals(((Functions.ForMapWithDefault)object0).map) && d0.equal(this.defaultValue, ((Functions.ForMapWithDefault)object0).defaultValue);
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.map, this.defaultValue});
    }

    @Override
    public String toString() {
        return "Functions.forMap(" + this.map + ", defaultValue=" + this.defaultValue + ")";
    }
}

