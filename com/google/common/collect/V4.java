package com.google.common.collect;

import com.google.common.base.k0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public class v4 extends j4 {
    public final Set g;

    public v4(Map map0, k0 k00) {
        super(map0, k00);
        this.g = m6.filter(map0.entrySet(), this.f);
    }

    public static boolean c(Map map0, k0 k00, Collection collection0) {
        boolean z = false;
        Iterator iterator0 = map0.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(k00.apply(((Map.Entry)object0)) && collection0.contains(((Map.Entry)object0).getKey())) {
                iterator0.remove();
                z = true;
            }
        }
        return z;
    }

    @Override  // com.google.common.collect.S4
    public final Set createEntrySet() {
        return new t4(this);
    }

    @Override  // com.google.common.collect.S4
    public Set createKeySet() {
        return new u4(this);
    }

    public static boolean d(Map map0, k0 k00, Collection collection0) {
        boolean z = false;
        Iterator iterator0 = map0.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(k00.apply(((Map.Entry)object0)) && !collection0.contains(((Map.Entry)object0).getKey())) {
                iterator0.remove();
                z = true;
            }
        }
        return z;
    }
}

