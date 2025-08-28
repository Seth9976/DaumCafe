package me.saket.telephoto.zoomable.coil;

import O7.a;
import O7.d;
import U7.p;
import coil.decode.h;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.c;
import kotlin.r;
import kotlinx.coroutines.V;
import okio.N;
import okio.g0;
import okio.n;

@d(c = "me.saket.telephoto.zoomable.coil.SubSamplingEligibilityKt$isSvg$4", f = "subSamplingEligibility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "", "<anonymous>", "(Lkotlinx/coroutines/V;)Z"}, k = 3, mv = {1, 9, 0})
final class SubSamplingEligibilityKt.isSvg.4 extends SuspendLambda implements p {
    final g0 $source;
    int label;

    public SubSamplingEligibilityKt.isSvg.4(g0 g00, kotlin.coroutines.d d0) {
        this.$source = g00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SubSamplingEligibilityKt.isSvg.4(this.$source, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SubSamplingEligibilityKt.isSvg.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        boolean z;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        g0 g00 = this.$source;
        if(g00 != null) {
            n n0 = N.buffer(g00);
            if(n0 != null) {
                try {
                    z = l.isSvg(h.INSTANCE, n0);
                }
                catch(Throwable throwable0) {
                    c.closeFinally(n0, throwable0);
                    throw throwable0;
                }
                c.closeFinally(n0, null);
                return z ? a.boxBoolean(true) : a.boxBoolean(false);
            }
        }
        return a.boxBoolean(false);
    }
}

