package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;

public abstract class p extends o {
    public volatile C e;

    public p(v v0, a a0) {
        if(v0 != null) {
            if(a0 != null) {
                super(v0, a0);
                this.e = null;
                return;
            }
            p.a(1);
            throw null;
        }
        p.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "computable" : "storageManager";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
        arr_object[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o
    public final void b(Object object0) {
        this.e = new C(object0);
        try {
            this.d(object0);
            this.e = null;
        }
        catch(Throwable throwable0) {
            this.e = null;
            throw throwable0;
        }
    }

    public abstract void d(Object arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o
    public Object invoke() {
        C c0 = this.e;
        return c0 == null || !c0.hasValue() ? super.invoke() : c0.getValue();
    }
}

