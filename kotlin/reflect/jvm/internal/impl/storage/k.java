package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;
import java.util.concurrent.ConcurrentHashMap;

public class k extends s implements b {
    public k(v v0, ConcurrentHashMap concurrentHashMap0) {
        if(v0 != null) {
            super(v0, concurrentHashMap0, new j());  // 初始化器: Ljava/lang/Object;-><init>()V
            return;
        }
        k.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.s
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "map";
                break;
            }
            case 2: {
                arr_object[0] = "computation";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
        arr_object[2] = v == 2 ? "computeIfAbsent" : "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public Object computeIfAbsent(Object object0, a a0) {
        if(a0 != null) {
            return this.invoke(new n(object0, a0));
        }
        k.a(2);
        throw null;
    }
}

