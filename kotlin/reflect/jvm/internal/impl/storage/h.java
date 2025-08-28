package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;
import U7.l;

public final class h extends r {
    public final l f;
    public final l g;

    public h(v v0, a a0, l l0, l l1) {
        this.f = l0;
        this.g = l1;
        super(v0, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.r
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 ? 3 : 2)];
        arr_object[0] = v == 2 ? "value" : "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        arr_object[1] = v == 2 ? "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5" : "recursionDetected";
        if(v == 2) {
            arr_object[2] = "doPostCompute";
        }
        String s = String.format((v == 2 ? "Argument for @NotNull parameter \'%s\' of %s.%s must not be null" : "@NotNull method %s.%s must not return null"), arr_object);
        IllegalStateException illegalStateException0 = v == 2 ? new IllegalArgumentException(s) : new IllegalStateException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o
    public final u c(boolean z) {
        l l0 = this.f;
        if(l0 == null) {
            return super.c(z);
        }
        u u0 = u.value(l0.invoke(Boolean.valueOf(z)));
        if(u0 != null) {
            return u0;
        }
        h.a(1);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.p
    public final void d(Object object0) {
        if(object0 != null) {
            this.g.invoke(object0);
            return;
        }
        h.a(2);
        throw null;
    }
}

