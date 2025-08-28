package com.google.common.cache;

import androidx.compose.ui.contentcapture.a;
import java.util.Map.Entry;

public final class j0 implements Map.Entry {
    public final Object b;
    public Object c;
    public final k0 d;

    public j0(k0 k00, Object object0, Object object1) {
        super();
        this.d = k00;
        this.b = object0;
        this.c = object1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof Map.Entry) {
            Object object1 = ((Map.Entry)object0).getKey();
            return this.b.equals(object1) && this.c.equals(((Map.Entry)object0).getValue());
        }
        return false;
    }

    @Override
    public Object getKey() {
        return this.b;
    }

    @Override
    public Object getValue() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() ^ this.c.hashCode();
    }

    @Override
    public Object setValue(Object object0) {
        Object object1 = this.d.put(this.b, object0);
        this.c = object0;
        return object1;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.getKey());
        String s1 = String.valueOf(this.getValue());
        return a.i(s1.length() + (s.length() + 1), s, "=", s1);
    }
}

