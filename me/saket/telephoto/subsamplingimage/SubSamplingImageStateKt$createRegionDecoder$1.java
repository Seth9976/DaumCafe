package me.saket.telephoto.subsamplingimage;

import O7.d;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.a2;
import java.io.IOException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import me.saket.telephoto.subsamplingimage.internal.q;

@d(c = "me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt$createRegionDecoder$1", f = "SubSamplingImageState.kt", i = {}, l = {0xE4, 0xE5}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class SubSamplingImageStateKt.createRegionDecoder.1 extends SuspendLambda implements p {
    final Context $context;
    final D0 $decoder;
    final a2 $errorReporter$delegate;
    final q $factory;
    final e $imageOptions;
    final m $imageSource;
    Object L$0;
    int label;

    public SubSamplingImageStateKt.createRegionDecoder.1(Context context0, m m0, D0 d00, q q0, e e0, a2 a20, kotlin.coroutines.d d0) {
        this.$context = context0;
        this.$imageSource = m0;
        this.$decoder = d00;
        this.$factory = q0;
        this.$imageOptions = e0;
        this.$errorReporter$delegate = a20;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SubSamplingImageStateKt.createRegionDecoder.1(this.$context, this.$imageSource, this.$decoder, this.$factory, this.$imageOptions, this.$errorReporter$delegate, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SubSamplingImageStateKt.createRegionDecoder.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        D0 d01;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    this.label = 1;
                    object0 = me.saket.telephoto.subsamplingimage.internal.p.Companion.read(this.$context, this.$imageSource, this);
                    if(object0 == object1) {
                        return object1;
                    label_8:
                        r.throwOnFailure(object0);
                    }
                    D0 d00 = this.$decoder;
                    me.saket.telephoto.subsamplingimage.internal.r r0 = new me.saket.telephoto.subsamplingimage.internal.r(this.$context, this.$imageSource, this.$imageOptions, ((me.saket.telephoto.subsamplingimage.internal.p)object0));
                    this.L$0 = d00;
                    this.label = 2;
                    object0 = this.$factory.create(r0, this);
                    if(object0 == object1) {
                        return object1;
                    }
                    d01 = d00;
                    goto label_20;
                }
                catch(IOException iOException0) {
                    break;
                }
            }
            case 1: {
                goto label_8;
            }
            case 2: {
                d01 = (D0)this.L$0;
                try {
                    r.throwOnFailure(object0);
                label_20:
                    d01.setValue(object0);
                    return L.INSTANCE;
                }
                catch(IOException iOException0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ((i)SubSamplingImageStateKt.access$createRegionDecoder$lambda$9(this.$errorReporter$delegate)).onImageLoadingFailed(iOException0, this.$imageSource);
        return L.INSTANCE;
    }
}

