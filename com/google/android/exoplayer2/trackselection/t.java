package com.google.android.exoplayer2.trackselection;

import java.util.Arrays;

public final class t {
    public final s[] a;
    public int b;
    public final int length;

    public t(s[] arr_s) {
        super();
        this.a = arr_s;
        this.length = arr_s.length;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return t.class == class0 ? Arrays.equals(this.a, ((t)object0).a) : false;
        }
        return false;
    }

    public s get(int v) {
        return this.a[v];
    }

    public s[] getAll() {
        return (s[])this.a.clone();
    }

    @Override
    public int hashCode() {
        if(this.b == 0) {
            this.b = Arrays.hashCode(this.a) + 0x20F;
        }
        return this.b;
    }
}

