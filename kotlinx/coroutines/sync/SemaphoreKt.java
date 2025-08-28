package kotlinx.coroutines.sync;

import U7.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.Q;

public abstract class SemaphoreKt {
    public static final int a;
    public static final N b;
    public static final N c;
    public static final N d;
    public static final N e;
    public static final int f;

    static {
        SemaphoreKt.a = Q.systemProp$default("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        SemaphoreKt.b = new N("PERMIT");
        SemaphoreKt.c = new N("TAKEN");
        SemaphoreKt.d = new N("BROKEN");
        SemaphoreKt.e = new N("CANCELLED");
        SemaphoreKt.f = Q.systemProp$default("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
    }

    public static final d Semaphore(int v, int v1) {
        return new SemaphoreImpl(v, v1);
    }

    public static d Semaphore$default(int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return SemaphoreKt.Semaphore(v, v1);
    }

    public static final e access$createSegment(long v, e e0) {
        return new e(v, e0, 0);
    }

    public static final N access$getBROKEN$p() {
        return SemaphoreKt.d;
    }

    public static final int access$getMAX_SPIN_CYCLES$p() {
        return SemaphoreKt.a;
    }

    public static final N access$getPERMIT$p() {
        return SemaphoreKt.b;
    }

    public static final N access$getTAKEN$p() {
        return SemaphoreKt.c;
    }

    public static final Object withPermit(d d0, a a0, kotlin.coroutines.d d1) {
        Object object2;
        d d2;
        kotlinx.coroutines.sync.SemaphoreKt.withPermit.1 semaphoreKt$withPermit$10;
        if(d1 instanceof kotlinx.coroutines.sync.SemaphoreKt.withPermit.1) {
            semaphoreKt$withPermit$10 = (kotlinx.coroutines.sync.SemaphoreKt.withPermit.1)d1;
            int v = semaphoreKt$withPermit$10.label;
            if((v & 0x80000000) == 0) {
                semaphoreKt$withPermit$10 = new ContinuationImpl(d1) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SemaphoreKt.withPermit(null, null, this);
                    }
                };
            }
            else {
                semaphoreKt$withPermit$10.label = v ^ 0x80000000;
            }
        }
        else {
            semaphoreKt$withPermit$10 = new ContinuationImpl(d1) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SemaphoreKt.withPermit(null, null, this);
                }
            };
        }
        Object object0 = semaphoreKt$withPermit$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(semaphoreKt$withPermit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                semaphoreKt$withPermit$10.L$0 = d0;
                semaphoreKt$withPermit$10.L$1 = a0;
                semaphoreKt$withPermit$10.label = 1;
                d2 = (SemaphoreImpl)d0;
                if(((SemaphoreImpl)d2).acquire(semaphoreKt$withPermit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                a0 = (a)semaphoreKt$withPermit$10.L$1;
                d2 = (d)semaphoreKt$withPermit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            object2 = a0.invoke();
        }
        catch(Throwable throwable0) {
            ((SemaphoreImpl)d2).release();
            throw throwable0;
        }
        ((SemaphoreImpl)d2).release();
        return object2;
    }
}

