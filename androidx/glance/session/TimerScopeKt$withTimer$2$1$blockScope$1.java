package androidx.glance.session;

import U7.l;
import U7.p;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.time.DurationUnit;
import kotlin.time.g;
import kotlin.time.i;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class TimerScopeKt.withTimer.2.1.blockScope.1 implements q, V {
    public final V b;
    public final AtomicReference c;
    public final o d;
    public final V e;
    public final p f;
    public final AtomicReference g;

    public TimerScopeKt.withTimer.2.1.blockScope.1(V v0, o o0, V v1, p p0, AtomicReference atomicReference0) {
        super();
        this.d = o0;
        this.e = v1;
        this.f = p0;
        this.g = atomicReference0;
        this.b = v0;
        this.c = new AtomicReference(null);
    }

    @Override  // androidx.glance.session.q
    public void addTime-LRDsOJo(long v) {
        androidx.glance.session.TimerScopeKt.withTimer.2.1.blockScope.1.addTime.1 timerScopeKt$withTimer$2$1$blockScope$1$addTime$10 = new l() {
            final long $time;

            {
                this.$time = v;
                super(1);
            }

            public final Long invoke(Long long0) {
                if(long0 == null) {
                    throw new IllegalStateException("Start the timer with startTimer before calling addTime");
                }
                if(!g.isPositive-impl(this.$time)) {
                    throw new IllegalArgumentException("Cannot call addTime with a negative duration");
                }
                return (long)(g.getInWholeMilliseconds-impl(this.$time) + ((long)long0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Long)object0));
            }
        };
        TimerScopeKt.access$update(this.c, timerScopeKt$withTimer$2$1$blockScope$1$addTime$10);
    }

    @Override  // androidx.glance.session.q, kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override  // androidx.glance.session.q
    public long getTimeLeft-UwyO8pc() {
        Long long0 = (Long)this.c.get();
        if(long0 != null) {
            ((androidx.glance.session.m)this.d).getClass();
            return i.toDuration(((long)long0) - System.currentTimeMillis(), DurationUnit.MILLISECONDS);
        }
        return g.Companion.getINFINITE-UwyO8pc();
    }

    @Override  // androidx.glance.session.q
    public void startTimer-LRDsOJo(long v) {
        if(g.getInWholeMilliseconds-impl(v) <= 0L) {
            TimeoutCancellationException timeoutCancellationException0 = new TimeoutCancellationException("Timed out immediately", this.f.hashCode());
            W.cancel(this.e, timeoutCancellationException0);
            return;
        }
        if(g.compareTo-LRDsOJo(this.getTimeLeft-UwyO8pc(), v) < 0) {
            return;
        }
        ((androidx.glance.session.m)this.d).getClass();
        Long long0 = (long)(g.getInWholeMilliseconds-impl(v) + System.currentTimeMillis());
        this.c.set(long0);
        androidx.glance.session.TimerScopeKt.withTimer.2.1.blockScope.1.startTimer.1 timerScopeKt$withTimer$2$1$blockScope$1$startTimer$10 = new p(this.d, this.e, this.f, null) {
            final p $block;
            final o $timeSource;
            final V $timerScope;
            int label;

            {
                TimerScopeKt.withTimer.2.1.blockScope.1.this = timerScopeKt$withTimer$2$1$blockScope$10;
                this.$timeSource = o0;
                this.$timerScope = v0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.glance.session.TimerScopeKt.withTimer.2.1.blockScope.1.startTimer.1(TimerScopeKt.withTimer.2.1.blockScope.1.this, this.$timeSource, this.$timerScope, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.session.TimerScopeKt.withTimer.2.1.blockScope.1.startTimer.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                if(this.label != 0 && this.label != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                while(true) {
                    Object object2 = TimerScopeKt.withTimer.2.1.blockScope.1.this.c.get();
                    A.checkNotNull(object2);
                    ((androidx.glance.session.m)this.$timeSource).getClass();
                    if(((Number)object2).longValue() <= System.currentTimeMillis()) {
                        break;
                    }
                    long v = TimerScopeKt.withTimer.2.1.blockScope.1.this.getTimeLeft-UwyO8pc();
                    this.label = 1;
                    if(DelayKt.delay-VtjQ1oo(v, this) == object1) {
                        return object1;
                    }
                }
                TimeoutCancellationException timeoutCancellationException0 = new TimeoutCancellationException("Timed out of executing block.", this.$block.hashCode());
                W.cancel(this.$timerScope, timeoutCancellationException0);
                return L.INSTANCE;
            }
        };
        N0 n00 = kotlinx.coroutines.l.launch$default(this.e, null, null, timerScopeKt$withTimer$2$1$blockScope$1$startTimer$10, 3, null);
        N0 n01 = (N0)this.g.getAndSet(n00);
        if(n01 != null) {
            L0.cancel$default(n01, null, 1, null);
        }
    }
}

