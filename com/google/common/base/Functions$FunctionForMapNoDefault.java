package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.Map;

class Functions.FunctionForMapNoDefault implements Q, Serializable {
    final Map map;
    private static final long serialVersionUID;

    public Functions.FunctionForMapNoDefault(Map map0) {
        super();
        this.map = (Map)j0.checkNotNull(map0);
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        Object object1 = this.map.get(object0);
        j0.checkArgument(object1 != null || this.map.containsKey(object0), "Key \'%s\' not present in map", object0);
        return object1;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.Q
    public boolean equals(Object object0) {
        return object0 instanceof Functions.FunctionForMapNoDefault ? this.map.equals(((Functions.FunctionForMapNoDefault)object0).map) : false;
    }

    @Override
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.map);
        return a.i(s.length() + 18, "Functions.forMap(", s, ")");
    }
}

