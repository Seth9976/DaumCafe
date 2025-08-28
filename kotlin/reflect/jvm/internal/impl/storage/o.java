package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;
import kotlin.reflect.jvm.internal.impl.utils.k;
import kotlin.reflect.jvm.internal.impl.utils.w;

public class o implements z {
    public final v b;
    public final a c;
    public volatile Object d;

    public o(v v0, a a0) {
        if(v0 != null) {
            if(a0 != null) {
                super();
                this.d = LockBasedStorageManager.NotValue.NOT_COMPUTED;
                this.b = v0;
                this.c = a0;
                return;
            }
            o.a(1);
            throw null;
        }
        o.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 || v == 3 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "computable";
                break;
            }
            case 2: 
            case 3: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 2: {
                arr_object[1] = "recursionDetected";
                break;
            }
            case 3: {
                arr_object[1] = "renderDebugInformation";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            }
        }
        if(v != 2 && v != 3) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 2 || v == 3 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 2 || v == 3 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public void b(Object object0) {
    }

    public u c(boolean z) {
        u u0 = this.b.b(null, "in a lazy value");
        if(u0 != null) {
            return u0;
        }
        o.a(2);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.z
    public Object invoke() {
        Object object2;
        Object object0 = this.d;
        if(!(object0 instanceof LockBasedStorageManager.NotValue)) {
            return w.unescapeThrowable(object0);
        }
        this.b.a.lock();
        try {
            Object object1 = this.d;
            if(object1 instanceof LockBasedStorageManager.NotValue) {
                LockBasedStorageManager.NotValue lockBasedStorageManager$NotValue0 = LockBasedStorageManager.NotValue.COMPUTING;
                if(object1 == lockBasedStorageManager$NotValue0) {
                    this.d = LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED;
                    u u0 = this.c(true);
                    if(!u0.isFallThrough()) {
                        object2 = u0.getValue();
                        goto label_37;
                    }
                    goto label_13;
                }
                else {
                label_13:
                    if(object1 == LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED) {
                        u u1 = this.c(false);
                        if(u1.isFallThrough()) {
                            this.d = lockBasedStorageManager$NotValue0;
                            goto label_21;
                        }
                        else {
                            object2 = u1.getValue();
                        }
                    }
                    else {
                        this.d = lockBasedStorageManager$NotValue0;
                        try {
                        label_21:
                            object2 = this.c.invoke();
                            this.b(object2);
                            this.d = object2;
                        }
                        catch(Throwable throwable1) {
                            if(!k.isProcessCanceledException(throwable1)) {
                                if(this.d == LockBasedStorageManager.NotValue.COMPUTING) {
                                    this.d = w.escapeThrowable(throwable1);
                                }
                                throw ((l)this.b.b).handleException(throwable1);
                            }
                            this.d = LockBasedStorageManager.NotValue.NOT_COMPUTED;
                            throw (RuntimeException)throwable1;
                        }
                    }
                }
            }
            else {
                object2 = w.unescapeThrowable(object1);
            }
        }
        catch(Throwable throwable0) {
            this.b.a.unlock();
            throw throwable0;
        }
    label_37:
        this.b.a.unlock();
        return object2;
    }

    public boolean isComputed() {
        return this.d != LockBasedStorageManager.NotValue.NOT_COMPUTED && this.d != LockBasedStorageManager.NotValue.COMPUTING;
    }
}

