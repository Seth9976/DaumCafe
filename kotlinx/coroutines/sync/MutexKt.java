package kotlinx.coroutines.sync;

import U7.a;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.internal.N;

public abstract class MutexKt {
    public static final N a;
    public static final N b;

    static {
        MutexKt.a = new N("NO_OWNER");
        MutexKt.b = new N("ALREADY_LOCKED_BY_OWNER");
    }

    public static final b Mutex(boolean z) {
        return new MutexImpl(z);
    }

    public static b Mutex$default(boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return MutexKt.Mutex(z);
    }

    public static final N access$getNO_OWNER$p() {
        return MutexKt.a;
    }

    public static final N access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p() {
        return MutexKt.b;
    }

    public static final Object withLock(b b0, Object object0, a a0, d d0) {
        Object object3;
        kotlinx.coroutines.sync.MutexKt.withLock.1 mutexKt$withLock$10;
        if(d0 instanceof kotlinx.coroutines.sync.MutexKt.withLock.1) {
            mutexKt$withLock$10 = (kotlinx.coroutines.sync.MutexKt.withLock.1)d0;
            int v = mutexKt$withLock$10.label;
            if((v & 0x80000000) == 0) {
                mutexKt$withLock$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MutexKt.withLock(null, null, null, this);
                    }
                };
            }
            else {
                mutexKt$withLock$10.label = v ^ 0x80000000;
            }
        }
        else {
            mutexKt$withLock$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MutexKt.withLock(null, null, null, this);
                }
            };
        }
        Object object1 = mutexKt$withLock$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(mutexKt$withLock$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                mutexKt$withLock$10.L$0 = b0;
                mutexKt$withLock$10.L$1 = object0;
                mutexKt$withLock$10.L$2 = a0;
                mutexKt$withLock$10.label = 1;
                if(b0.lock(object0, mutexKt$withLock$10) == object2) {
                    return object2;
                }
                break;
            }
            case 1: {
                a0 = (a)mutexKt$withLock$10.L$2;
                object0 = mutexKt$withLock$10.L$1;
                b0 = (b)mutexKt$withLock$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            object3 = a0.invoke();
        }
        catch(Throwable throwable0) {
            b0.unlock(object0);
            throw throwable0;
        }
        b0.unlock(object0);
        return object3;
    }

    public static Object withLock$default(b b0, Object object0, a a0, d d0, int v, Object object1) {
        Object object2;
        if((v & 1) != 0) {
            object0 = null;
        }
        b0.lock(object0, d0);
        try {
            object2 = a0.invoke();
        }
        catch(Throwable throwable0) {
            b0.unlock(object0);
            throw throwable0;
        }
        b0.unlock(object0);
        return object2;
    }
}

