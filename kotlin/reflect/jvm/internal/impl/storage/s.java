package kotlin.reflect.jvm.internal.impl.storage;

import U7.l;
import java.util.concurrent.ConcurrentMap;
import kotlin.reflect.jvm.internal.impl.utils.k;
import kotlin.reflect.jvm.internal.impl.utils.w;

public class s implements x {
    public final v b;
    public final ConcurrentMap c;
    public final l d;

    public s(v v0, ConcurrentMap concurrentMap0, l l0) {
        if(v0 != null) {
            if(concurrentMap0 != null) {
                if(l0 != null) {
                    super();
                    this.b = v0;
                    this.c = concurrentMap0;
                    this.d = l0;
                    return;
                }
                s.a(2);
                throw null;
            }
            s.a(1);
            throw null;
        }
        s.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 3 || v == 4 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "map";
                break;
            }
            case 2: {
                arr_object[0] = "compute";
                break;
            }
            case 3: 
            case 4: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "recursionDetected";
                break;
            }
            case 4: {
                arr_object[1] = "raceCondition";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            }
        }
        if(v != 3 && v != 4) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 3 || v == 4 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 3 || v == 4 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public final AssertionError b(Object object0, Object object1) {
        AssertionError assertionError0 = new AssertionError("Race condition detected on input " + object0 + ". Old value is " + object1 + " under " + this.b);
        v.c(assertionError0);
        return assertionError0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.x
    public Object invoke(Object object0) {
        Object object4;
        Object object3;
        u u1;
        u u0;
        LockBasedStorageManager.NotValue lockBasedStorageManager$NotValue0;
        Object object2;
        AssertionError assertionError0;
        ConcurrentMap concurrentMap0 = this.c;
        Object object1 = concurrentMap0.get(object0);
        if(object1 != null && object1 != LockBasedStorageManager.NotValue.COMPUTING) {
            return w.unescapeExceptionOrNull(object1);
        }
        v v0 = this.b;
        B b0 = v0.a;
        v0.a.lock();
        try {
            assertionError0 = null;
            object2 = concurrentMap0.get(object0);
            lockBasedStorageManager$NotValue0 = LockBasedStorageManager.NotValue.COMPUTING;
            if(object2 == lockBasedStorageManager$NotValue0) {
                object2 = LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED;
                u0 = v0.b(object0, "");
                if(u0 == null) {
                    s.a(3);
                    throw null;
                }
                if(!u0.isFallThrough()) {
                    goto label_17;
                }
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            goto label_49;
        }
    label_17:
        b0.unlock();
        return u0.getValue();
        try {
        label_19:
            if(object2 == LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED) {
                u1 = v0.b(object0, "");
                if(u1 == null) {
                    s.a(3);
                    throw null;
                }
                if(!u1.isFallThrough()) {
                    goto label_25;
                }
            }
            goto label_27;
        }
        catch(Throwable throwable0) {
            goto label_49;
        }
    label_25:
        b0.unlock();
        return u1.getValue();
        try {
        label_27:
            if(object2 != null) {
                object3 = w.unescapeExceptionOrNull(object2);
                goto label_29;
            }
            goto label_31;
        }
        catch(Throwable throwable0) {
            goto label_49;
        }
    label_29:
        b0.unlock();
        return object3;
        try {
        label_31:
            concurrentMap0.put(object0, lockBasedStorageManager$NotValue0);
            object4 = this.d.invoke(object0);
            Object object5 = concurrentMap0.put(object0, w.escapeNull(object4));
            if(object5 != lockBasedStorageManager$NotValue0) {
                assertionError0 = this.b(object0, object5);
                throw assertionError0;
            }
            goto label_51;
        }
        catch(Throwable throwable1) {
            try {
                if(k.isProcessCanceledException(throwable1)) {
                    concurrentMap0.remove(object0);
                    throw (RuntimeException)throwable1;
                }
                m m0 = v0.b;
                if(throwable1 == assertionError0) {
                    throw ((kotlin.reflect.jvm.internal.impl.storage.l)m0).handleException(throwable1);
                }
                Object object6 = concurrentMap0.put(object0, w.escapeThrowable(throwable1));
                if(object6 != LockBasedStorageManager.NotValue.COMPUTING) {
                    throw this.b(object0, object6);
                }
                throw ((kotlin.reflect.jvm.internal.impl.storage.l)m0).handleException(throwable1);
            }
            catch(Throwable throwable0) {
            }
        }
    label_49:
        b0.unlock();
        throw throwable0;
    label_51:
        b0.unlock();
        return object4;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.x
    public boolean isComputed(Object object0) {
        Object object1 = this.c.get(object0);
        return object1 != null && object1 != LockBasedStorageManager.NotValue.COMPUTING;
    }
}

