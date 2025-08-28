package com.airbnb.lottie.compose;

import O7.d;
import U7.p;
import android.content.Context;
import com.airbnb.lottie.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import q2.c;

@d(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class RememberLottieCompositionKt.loadFontsFromAssets.2 extends SuspendLambda implements p {
    final j $composition;
    final Context $context;
    final String $fontAssetsFolder;
    final String $fontFileExtension;
    int label;

    public RememberLottieCompositionKt.loadFontsFromAssets.2(j j0, Context context0, String s, String s1, kotlin.coroutines.d d0) {
        this.$composition = j0;
        this.$context = context0;
        this.$fontAssetsFolder = s;
        this.$fontFileExtension = s1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RememberLottieCompositionKt.loadFontsFromAssets.2(this.$composition, this.$context, this.$fontAssetsFolder, this.$fontFileExtension, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RememberLottieCompositionKt.loadFontsFromAssets.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        for(Object object1: this.$composition.getFonts().values()) {
            A.checkNotNull(((c)object1));
            RememberLottieCompositionKt.access$maybeLoadTypefaceFromAssets(this.$context, ((c)object1), this.$fontAssetsFolder, this.$fontFileExtension);
        }
        return L.INSTANCE;
    }
}

