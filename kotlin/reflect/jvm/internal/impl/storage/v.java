package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;
import U7.l;
import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.text.T;

public class v implements E {
    public static final E NO_LOCKS;
    public final B a;
    public final m b;
    public final String c;
    public static final String d;

    static {
        v.d = T.substringBeforeLast(v.class.getCanonicalName(), ".", "");
        v.NO_LOCKS = new f("NO_LOCKS", m.THROW, e.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/storage/v;-><init>(Ljava/lang/String;Lkotlin/reflect/jvm/internal/impl/storage/m;Lkotlin/reflect/jvm/internal/impl/storage/B;)V
    }

    public v(String s) {
        this(s, null, null);
    }

    public v(String s, Runnable runnable0, l l0) {
        d d0 = B.Companion.simpleLock(runnable0, l0);
        this(s, m.THROW, d0);
    }

    public v(String s, m m0, B b0) {
        if(s != null) {
            if(m0 != null) {
                if(b0 != null) {
                    super();
                    this.a = b0;
                    this.b = m0;
                    this.c = s;
                    return;
                }
                v.a(6);
                throw null;
            }
            v.a(5);
            throw null;
        }
        v.a(4);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 10 || v == 13 || v == 20 || v == 37 ? 2 : 3)];
        if(v == 1 || v == 3) {
            arr_object[0] = "exceptionHandlingStrategy";
        }
        else {
            switch(v) {
                case 6: {
                    arr_object[0] = "lock";
                    break;
                }
                case 5: 
                case 8: {
                    arr_object[0] = "exceptionHandlingStrategy";
                    break;
                }
                case 9: 
                case 11: 
                case 14: 
                case 16: 
                case 19: 
                case 21: {
                    arr_object[0] = "compute";
                    break;
                }
                case 15: 
                case 18: 
                case 22: {
                    arr_object[0] = "map";
                    break;
                }
                case 12: 
                case 17: 
                case 25: 
                case 27: {
                    arr_object[0] = "onRecursiveCall";
                    break;
                }
                case 29: 
                case 33: {
                    arr_object[0] = "postCompute";
                    break;
                }
                case 23: 
                case 24: 
                case 26: 
                case 28: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 34: {
                    arr_object[0] = "computable";
                    break;
                }
                case 35: {
                    arr_object[0] = "source";
                    break;
                }
                case 36: {
                    arr_object[0] = "throwable";
                    break;
                }
                case 10: 
                case 13: 
                case 20: 
                case 37: {
                    arr_object[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                }
                default: {
                    arr_object[0] = "debugText";
                }
            }
        }
        switch(v) {
            case 10: 
            case 13: {
                arr_object[1] = "createMemoizedFunction";
                break;
            }
            case 20: {
                arr_object[1] = "createMemoizedFunctionWithNullableValues";
                break;
            }
            case 37: {
                arr_object[1] = "sanitizeStackTrace";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: {
                arr_object[2] = "<init>";
                break;
            }
            case 7: 
            case 8: {
                arr_object[2] = "replaceExceptionHandling";
                break;
            }
            case 9: 
            case 11: 
            case 12: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: {
                arr_object[2] = "createMemoizedFunction";
                break;
            }
            case 19: 
            case 21: 
            case 22: {
                arr_object[2] = "createMemoizedFunctionWithNullableValues";
                break;
            }
            case 23: 
            case 24: 
            case 25: {
                arr_object[2] = "createLazyValue";
                break;
            }
            case 26: 
            case 27: {
                arr_object[2] = "createRecursionTolerantLazyValue";
                break;
            }
            case 28: 
            case 29: {
                arr_object[2] = "createLazyValueWithPostCompute";
                break;
            }
            case 30: {
                arr_object[2] = "createNullableLazyValue";
                break;
            }
            case 0x1F: {
                arr_object[2] = "createRecursionTolerantNullableLazyValue";
                break;
            }
            case 0x20: 
            case 33: {
                arr_object[2] = "createNullableLazyValueWithPostCompute";
                break;
            }
            case 34: {
                arr_object[2] = "compute";
                break;
            }
            case 35: {
                arr_object[2] = "recursionDetectedDefault";
                break;
            }
            case 36: {
                arr_object[2] = "sanitizeStackTrace";
                break;
            }
            case 10: 
            case 13: 
            case 20: 
            case 37: {
                break;
            }
            default: {
                arr_object[2] = "createWithExceptionHandling";
            }
        }
        String s = String.format((v == 10 || v == 13 || v == 20 || v == 37 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 10 || v == 13 || v == 20 || v == 37 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public u b(Object object0, String s) {
        AssertionError assertionError0 = new AssertionError("Recursion detected " + s + (object0 == null ? "" : "on input: " + object0) + " under " + this);
        v.c(assertionError0);
        throw assertionError0;
    }

    public static void c(AssertionError assertionError0) {
        StackTraceElement[] arr_stackTraceElement = assertionError0.getStackTrace();
        int v;
        for(v = 0; true; ++v) {
            if(v >= arr_stackTraceElement.length) {
                v = -1;
                break;
            }
            if(!arr_stackTraceElement[v].getClassName().startsWith(v.d)) {
                break;
            }
        }
        List list0 = Arrays.asList(arr_stackTraceElement).subList(v, arr_stackTraceElement.length);
        assertionError0.setStackTrace(((StackTraceElement[])list0.toArray(new StackTraceElement[list0.size()])));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public Object compute(a a0) {
        Object object0;
        if(a0 != null) {
            B b0 = this.a;
            b0.lock();
            try {
                object0 = a0.invoke();
            }
            catch(Throwable throwable0) {
                try {
                    throw ((kotlin.reflect.jvm.internal.impl.storage.l)this.b).handleException(throwable0);
                }
                catch(Throwable throwable1) {
                    b0.unlock();
                    throw throwable1;
                }
            }
            b0.unlock();
            return object0;
        }
        v.a(34);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public kotlin.reflect.jvm.internal.impl.storage.a createCacheWithNotNullValues() {
        return new i(this, new ConcurrentHashMap(3, 1.0f, 2));  // 初始化器: Lkotlin/reflect/jvm/internal/impl/storage/k;-><init>(Lkotlin/reflect/jvm/internal/impl/storage/v;Ljava/util/concurrent/ConcurrentHashMap;)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public b createCacheWithNullableValues() {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public y createLazyValue(a a0) {
        if(a0 != null) {
            return new q(this, a0);
        }
        v.a(23);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public y createLazyValueWithPostCompute(a a0, l l0, l l1) {
        if(a0 != null) {
            if(l1 != null) {
                return new h(this, a0, l0, l1);
            }
            v.a(29);
            throw null;
        }
        v.a(28);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public w createMemoizedFunction(l l0) {
        if(l0 != null) {
            w w0 = this.createMemoizedFunction(l0, new ConcurrentHashMap(3, 1.0f, 2));
            if(w0 != null) {
                return w0;
            }
            v.a(10);
            throw null;
        }
        v.a(9);
        throw null;
    }

    public w createMemoizedFunction(l l0, ConcurrentMap concurrentMap0) {
        if(l0 != null) {
            if(concurrentMap0 != null) {
                return new t(this, concurrentMap0, l0);
            }
            v.a(15);
            throw null;
        }
        v.a(14);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public x createMemoizedFunctionWithNullableValues(l l0) {
        if(l0 != null) {
            x x0 = this.createMemoizedFunctionWithNullableValues(l0, new ConcurrentHashMap(3, 1.0f, 2));
            if(x0 != null) {
                return x0;
            }
            v.a(20);
            throw null;
        }
        v.a(19);
        throw null;
    }

    public x createMemoizedFunctionWithNullableValues(l l0, ConcurrentMap concurrentMap0) {
        if(l0 != null) {
            if(concurrentMap0 != null) {
                return new s(this, concurrentMap0, l0);
            }
            v.a(22);
            throw null;
        }
        v.a(21);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public z createNullableLazyValue(a a0) {
        if(a0 != null) {
            return new o(this, a0);
        }
        v.a(30);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.E
    public y createRecursionTolerantLazyValue(a a0, Object object0) {
        if(a0 != null) {
            if(object0 != null) {
                return new g(this, a0, object0);
            }
            v.a(27);
            throw null;
        }
        v.a(26);
        throw null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.getClass().getSimpleName());
        stringBuilder0.append("@");
        stringBuilder0.append(Integer.toHexString(this.hashCode()));
        stringBuilder0.append(" (");
        return j0.r(stringBuilder0, this.c, ")");
    }
}

