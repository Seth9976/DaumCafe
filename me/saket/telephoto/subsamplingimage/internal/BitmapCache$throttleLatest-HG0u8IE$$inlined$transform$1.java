package me.saket.telephoto.subsamplingimage.internal;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

@d(c = "me.saket.telephoto.subsamplingimage.internal.BitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1", f = "BitmapCache.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {1, 9, 0})
public final class BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1 extends SuspendLambda implements p {
    final long $delay$inlined;
    final h $this_transform;
    private Object L$0;
    int label;

    public BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1(h h0, kotlin.coroutines.d d0, long v) {
        this.$this_transform = h0;
        this.$delay$inlined = v;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1(this.$this_transform, d0, this.$delay$inlined);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1 bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10 = new BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1(((i)this.L$0), this.$delay$inlined);
                this.label = 1;
                return this.$this_transform.collect(bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

