package androidx.compose.runtime;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public final class SdkStubsFallbackFrameClock implements u0 {
    public static final SdkStubsFallbackFrameClock INSTANCE;

    static {
        SdkStubsFallbackFrameClock.INSTANCE = new SdkStubsFallbackFrameClock();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public k get(l l0) {
        return s0.get(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public l getKey() {
        return u0.super.getKey();
    }

    @Override  // androidx.compose.runtime.u0
    public m minusKey(l l0) {
        return s0.minusKey(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public m plus(m m0) {
        return s0.plus(this, m0);
    }

    @Override  // androidx.compose.runtime.u0
    public Object withFrameNanos(U7.l l0, d d0) {
        return j.withContext(j0.getMain(), new p(null) {
            final U7.l $onFrame;
            int label;

            {
                this.$onFrame = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.runtime.SdkStubsFallbackFrameClock.withFrameNanos.2(this.$onFrame, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.runtime.SdkStubsFallbackFrameClock.withFrameNanos.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DelayKt.delay(16L, this) == object1 ? object1 : this.$onFrame.invoke(O7.a.boxLong(System.nanoTime()));
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return this.$onFrame.invoke(O7.a.boxLong(System.nanoTime()));
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
    }
}

