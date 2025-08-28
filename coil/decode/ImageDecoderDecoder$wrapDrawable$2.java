package coil.decode;

import O7.d;
import U7.a;
import U7.p;
import android.graphics.drawable.Animatable2.AnimationCallback;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import coil.util.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "coil.decode.ImageDecoderDecoder$wrapDrawable$2", f = "ImageDecoderDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class ImageDecoderDecoder.wrapDrawable.2 extends SuspendLambda implements p {
    final Drawable $baseDrawable;
    final a $onEnd;
    final a $onStart;
    int label;

    public ImageDecoderDecoder.wrapDrawable.2(Drawable drawable0, a a0, a a1, kotlin.coroutines.d d0) {
        this.$baseDrawable = drawable0;
        this.$onStart = a0;
        this.$onEnd = a1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ImageDecoderDecoder.wrapDrawable.2(this.$baseDrawable, this.$onStart, this.$onEnd, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ImageDecoderDecoder.wrapDrawable.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Animatable2.AnimationCallback animatable2$AnimationCallback0 = j.animatable2CallbackOf(this.$onStart, this.$onEnd);
        ((AnimatedImageDrawable)this.$baseDrawable).registerAnimationCallback(animatable2$AnimationCallback0);
        return L.INSTANCE;
    }
}

