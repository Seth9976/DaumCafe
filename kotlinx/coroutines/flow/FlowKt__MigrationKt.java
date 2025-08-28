package kotlinx.coroutines.flow;

import U7.l;
import U7.p;
import U7.q;
import U7.r;
import U7.s;
import U7.t;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.DelayKt;

public abstract class FlowKt__MigrationKt {
    @f
    public static final h cache(h h0) {
        throw z.s();
    }

    @f
    public static final h combineLatest(h h0, h h1, q q0) {
        return j.combine(h0, h1, q0);
    }

    @f
    public static final h combineLatest(h h0, h h1, h h2, r r0) {
        return j.combine(h0, h1, h2, r0);
    }

    @f
    public static final h combineLatest(h h0, h h1, h h2, h h3, s s0) {
        return j.combine(h0, h1, h2, h3, s0);
    }

    @f
    public static final h combineLatest(h h0, h h1, h h2, h h3, h h4, t t0) {
        return j.combine(h0, h1, h2, h3, h4, t0);
    }

    @f
    public static final h compose(h h0, l l0) {
        throw z.s();
    }

    @f
    public static final h concatMap(h h0, l l0) {
        throw z.s();
    }

    @f
    public static final h concatWith(h h0, Object object0) {
        throw z.s();
    }

    @f
    public static final h concatWith(h h0, h h1) {
        throw z.s();
    }

    @f
    public static final h delayEach(h h0, long v) {
        return j.onEach(h0, new p(v, null) {
            final long $timeMillis;
            int label;

            {
                this.$timeMillis = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.flow.FlowKt__MigrationKt.delayEach.1(this.$timeMillis, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__MigrationKt.delayEach.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return DelayKt.delay(this.$timeMillis, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    @f
    public static final h delayFlow(h h0, long v) {
        return j.onStart(h0, new p(v, null) {
            final long $timeMillis;
            int label;

            {
                this.$timeMillis = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.flow.FlowKt__MigrationKt.delayFlow.1(this.$timeMillis, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__MigrationKt.delayFlow.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return DelayKt.delay(this.$timeMillis, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    @f
    public static final h flatMap(h h0, p p0) {
        throw z.s();
    }

    @f
    public static final h flatten(h h0) {
        throw z.s();
    }

    @f
    public static final void forEach(h h0, p p0) {
        throw z.s();
    }

    @f
    public static final h merge(h h0) {
        throw z.s();
    }

    public static final Void noImpl() {
        throw new UnsupportedOperationException("Not implemented, should not be called");
    }

    @f
    public static final h observeOn(h h0, m m0) {
        throw z.s();
    }

    @f
    public static final h onErrorResume(h h0, h h1) {
        throw z.s();
    }

    @f
    public static final h onErrorResumeNext(h h0, h h1) {
        throw z.s();
    }

    @f
    public static final h onErrorReturn(h h0, Object object0) {
        throw z.s();
    }

    @f
    public static final h onErrorReturn(h h0, Object object0, l l0) {
        return j.catch(h0, new q(l0, object0, null) {
            final Object $fallback;
            final l $predicate;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$predicate = l0;
                this.$fallback = object0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.2 flowKt__MigrationKt$onErrorReturn$20 = new kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.2(this.$predicate, this.$fallback, d0);
                flowKt__MigrationKt$onErrorReturn$20.L$0 = i0;
                flowKt__MigrationKt$onErrorReturn$20.L$1 = throwable0;
                return flowKt__MigrationKt$onErrorReturn$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        Throwable throwable0 = (Throwable)this.L$1;
                        if(!((Boolean)this.$predicate.invoke(throwable0)).booleanValue()) {
                            throw throwable0;
                        }
                        this.L$0 = null;
                        this.label = 1;
                        return i0.emit(this.$fallback, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public static h onErrorReturn$default(h h0, Object object0, l l0, int v, Object object1) {
        if((v & 2) != 0) {
            l0 = kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.1.INSTANCE;
        }
        return j.onErrorReturn(h0, object0, l0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.1 extends Lambda implements l {
            public static final kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.1 INSTANCE;

            static {
                kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.1.INSTANCE = new kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.1();
            }

            public kotlinx.coroutines.flow.FlowKt__MigrationKt.onErrorReturn.1() {
                super(1);
            }

            public final Boolean invoke(Throwable throwable0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Throwable)object0));
            }
        }

    }

    @f
    public static final h publish(h h0) {
        throw z.s();
    }

    @f
    public static final h publish(h h0, int v) {
        throw z.s();
    }

    @f
    public static final h publishOn(h h0, m m0) {
        throw z.s();
    }

    @f
    public static final h replay(h h0) {
        throw z.s();
    }

    @f
    public static final h replay(h h0, int v) {
        throw z.s();
    }

    @f
    public static final h scanFold(h h0, Object object0, q q0) {
        throw z.s();
    }

    @f
    public static final h scanReduce(h h0, q q0) {
        return j.runningReduce(h0, q0);
    }

    @f
    public static final h skip(h h0, int v) {
        throw z.s();
    }

    @f
    public static final h startWith(h h0, Object object0) {
        throw z.s();
    }

    @f
    public static final h startWith(h h0, h h1) {
        throw z.s();
    }

    @f
    public static final void subscribe(h h0) {
        throw z.s();
    }

    @f
    public static final void subscribe(h h0, p p0) {
        throw z.s();
    }

    @f
    public static final void subscribe(h h0, p p0, p p1) {
        throw z.s();
    }

    @f
    public static final h subscribeOn(h h0, m m0) {
        throw z.s();
    }

    @f
    public static final h switchMap(h h0, p p0) {
        return j.transformLatest(h0, new q(p0, null) {
            final p $transform;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$transform = p0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), object1, ((d)object2));
            }

            public final Object invoke(i i0, Object object0, d d0) {
                kotlinx.coroutines.flow.FlowKt__MigrationKt.switchMap..inlined.flatMapLatest.1 flowKt__MigrationKt$switchMap$$inlined$flatMapLatest$10 = new kotlinx.coroutines.flow.FlowKt__MigrationKt.switchMap..inlined.flatMapLatest.1(this.$transform, d0);
                flowKt__MigrationKt$switchMap$$inlined$flatMapLatest$10.L$0 = i0;
                flowKt__MigrationKt$switchMap$$inlined$flatMapLatest$10.L$1 = object0;
                return flowKt__MigrationKt$switchMap$$inlined$flatMapLatest$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform.invoke(this.L$1, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        i0 = (i)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 2;
                return j.emitAll(i0, ((h)object0), this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }
}

