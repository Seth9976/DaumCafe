package coil;

import O7.d;
import U7.p;
import android.graphics.Bitmap;
import coil.intercept.RealInterceptorChain;
import coil.request.l;
import coil.size.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "coil.RealImageLoader$executeMain$result$1", f = "RealImageLoader.kt", i = {}, l = {0xBF}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lcoil/request/m;", "<anonymous>", "(Lkotlinx/coroutines/V;)Lcoil/request/m;"}, k = 3, mv = {1, 9, 0})
final class RealImageLoader.executeMain.result.1 extends SuspendLambda implements p {
    final h $eventListener;
    final Bitmap $placeholderBitmap;
    final l $request;
    final j $size;
    int label;

    public RealImageLoader.executeMain.result.1(l l0, RealImageLoader realImageLoader0, j j0, h h0, Bitmap bitmap0, kotlin.coroutines.d d0) {
        this.$request = l0;
        RealImageLoader.this = realImageLoader0;
        this.$size = j0;
        this.$eventListener = h0;
        this.$placeholderBitmap = bitmap0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RealImageLoader.executeMain.result.1(this.$request, RealImageLoader.this, this.$size, this.$eventListener, this.$placeholderBitmap, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RealImageLoader.executeMain.result.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                RealInterceptorChain realInterceptorChain0 = new RealInterceptorChain(this.$request, RealImageLoader.access$getInterceptors$p(RealImageLoader.this), 0, this.$request, this.$size, this.$eventListener, this.$placeholderBitmap != null);
                this.label = 1;
                object0 = realInterceptorChain0.proceed(this.$request, this);
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

