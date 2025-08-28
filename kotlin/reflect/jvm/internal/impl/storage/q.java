package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;

public class q extends o implements y {
    public q(v v0, a a0) {
        if(v0 != null) {
            if(a0 != null) {
                super(v0, a0);
                return;
            }
            q.a(1);
            throw null;
        }
        q.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "computable";
                break;
            }
            case 2: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        arr_object[1] = v == 2 ? "invoke" : "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
        if(v != 2) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 2 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o, kotlin.reflect.jvm.internal.impl.storage.y
    public Object invoke() {
        Object object0 = super.invoke();
        if(object0 != null) {
            return object0;
        }
        q.a(2);
        throw null;
    }
}

