package androidx.glance.session;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.F1;
import kotlinx.coroutines.V;

@d(c = "androidx.glance.session.InteractiveFrameClock$onNewAwaiters$2", f = "InteractiveFrameClock.kt", i = {}, l = {0x74, 0x77}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class InteractiveFrameClock.onNewAwaiters.2 extends SuspendLambda implements p {
    final Ref.LongRef $minPeriod;
    final long $now;
    final Ref.LongRef $period;
    int label;

    public InteractiveFrameClock.onNewAwaiters.2(Ref.LongRef ref$LongRef0, Ref.LongRef ref$LongRef1, InteractiveFrameClock interactiveFrameClock0, long v, kotlin.coroutines.d d0) {
        this.$period = ref$LongRef0;
        this.$minPeriod = ref$LongRef1;
        InteractiveFrameClock.this = interactiveFrameClock0;
        this.$now = v;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new InteractiveFrameClock.onNewAwaiters.2(this.$period, this.$minPeriod, InteractiveFrameClock.this, this.$now, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((InteractiveFrameClock.onNewAwaiters.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                long v = this.$period.element;
                long v1 = this.$minPeriod.element;
                if(v >= v1) {
                    this.label = 1;
                    if(F1.yield(this) != object1) {
                        InteractiveFrameClock.access$sendFrame(InteractiveFrameClock.this, this.$now);
                        return L.INSTANCE;
                    }
                    return object1;
                }
                this.label = 2;
                if(DelayKt.delay((v1 - v) / 1000000L, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                InteractiveFrameClock.access$sendFrame(InteractiveFrameClock.this, this.$now);
                return L.INSTANCE;
            }
            case 2: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v2 = ((Number)InteractiveFrameClock.access$getNanoTime$p(InteractiveFrameClock.this).invoke()).longValue();
        InteractiveFrameClock.access$sendFrame(InteractiveFrameClock.this, v2);
        return L.INSTANCE;
    }
}

