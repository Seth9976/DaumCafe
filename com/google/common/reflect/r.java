package com.google.common.reflect;

import java.lang.reflect.Type;

public final class r {
    public final Type[] a;
    public final boolean b;

    public r(Type[] arr_type, boolean z) {
        super();
        this.a = arr_type;
        this.b = z;
    }

    public final boolean a(Type type0) {
        boolean z;
        Type[] arr_type = this.a;
        for(int v = 0; true; ++v) {
            z = this.b;
            if(v >= arr_type.length) {
                break;
            }
            if(TypeToken.of(arr_type[v]).isSubtypeOf(type0) == z) {
                return z;
            }
        }
        return !z;
    }
}

