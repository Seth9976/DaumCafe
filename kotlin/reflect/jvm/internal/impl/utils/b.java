package kotlin.reflect.jvm.internal.impl.utils;

import U7.l;

public final class b extends c {
    public final l a;
    public final boolean[] b;

    public b(boolean[] arr_z, l l0) {
        this.a = l0;
        this.b = arr_z;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public boolean beforeChildren(Object object0) {
        boolean z = ((Boolean)this.a.invoke(object0)).booleanValue();
        boolean[] arr_z = this.b;
        if(z) {
            arr_z[0] = true;
        }
        return !arr_z[0];
    }

    public Boolean result() {
        return Boolean.valueOf(this.b[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public Object result() {
        return this.result();
    }
}

