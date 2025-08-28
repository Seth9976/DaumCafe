package com.kakao.emoticon.util;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class g {
    public final LinkedHashMap a;
    public int b;
    public final int c;
    public int d;

    public g(int v) {
        super();
        this.a = new LinkedHashMap(100, 0.75f, true);
        this.d = 0;
        this.c = v;
        this.b = v;
    }

    public final void a(int v) {
        while(this.d > v) {
            Object object0 = this.a.entrySet().iterator().next();
            ((Map.Entry)object0).getValue();
            --this.d;
            Object object1 = ((Map.Entry)object0).getKey();
            this.a.remove(object1);
        }
    }

    public void clearMemory() {
        this.a(0);
    }

    public boolean contains(Object object0) {
        return this.a.containsKey(object0);
    }

    public Object get(Object object0) {
        return this.a.get(object0);
    }

    public int getCurrentSize() {
        return this.d;
    }

    public int getMaxSize() {
        return this.b;
    }

    public Object put(Object object0, Object object1) {
        if(1 >= this.b) {
            return null;
        }
        Object object2 = this.a.put(object0, object1);
        if(object1 != null) {
            ++this.d;
        }
        if(object2 != null) {
            --this.d;
        }
        this.a(this.b);
        return object2;
    }

    public Object remove(Object object0) {
        Object object1 = this.a.remove(object0);
        if(object1 != null) {
            --this.d;
        }
        return object1;
    }

    public void setSizeMultiplier(float f) {
        if(f < 0.0f) {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
        int v = Math.round(((float)this.c) * f);
        this.b = v;
        this.a(v);
    }
}

