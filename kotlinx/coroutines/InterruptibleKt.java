package kotlinx.coroutines;

import U7.a;
import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.r;

public abstract class InterruptibleKt {
    public static final Object access$runInterruptibleInExpectedContext(m m0, a a0) {
        Object object0;
        x1 x10;
        try {
            x10 = new x1(Q0.getJob(m0));
            x10.setup();
        }
        catch(InterruptedException interruptedException0) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(interruptedException0);
        }
        try {
            object0 = a0.invoke();
            goto label_7;
        }
        catch(Throwable throwable0) {
            try {
                x10.clearInterrupt();
                throw throwable0;
            label_7:
                x10.clearInterrupt();
                return object0;
            }
            catch(InterruptedException interruptedException0) {
            }
        }
        throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(interruptedException0);
    }

    public static final Object runInterruptible(m m0, a a0, d d0) {
        return j.withContext(m0, new p(a0, null) {
            final a $block;
            private Object L$0;
            int label;

            {
                this.$block = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.InterruptibleKt.runInterruptible.2(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.InterruptibleKt.runInterruptible.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return InterruptibleKt.access$runInterruptibleInExpectedContext(((V)this.L$0).getCoroutineContext(), this.$block);
            }
        }, d0);
    }

    public static Object runInterruptible$default(m m0, a a0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return InterruptibleKt.runInterruptible(m0, a0, d0);
    }
}

