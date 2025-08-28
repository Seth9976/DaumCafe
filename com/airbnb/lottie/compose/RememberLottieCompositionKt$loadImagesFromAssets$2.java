package com.airbnb.lottie.compose;

import O7.d;
import U7.p;
import android.content.Context;
import com.airbnb.lottie.E;
import com.airbnb.lottie.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class RememberLottieCompositionKt.loadImagesFromAssets.2 extends SuspendLambda implements p {
    final j $composition;
    final Context $context;
    final String $imageAssetsFolder;
    int label;

    public RememberLottieCompositionKt.loadImagesFromAssets.2(j j0, Context context0, String s, kotlin.coroutines.d d0) {
        this.$composition = j0;
        this.$context = context0;
        this.$imageAssetsFolder = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RememberLottieCompositionKt.loadImagesFromAssets.2(this.$composition, this.$context, this.$imageAssetsFolder, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RememberLottieCompositionKt.loadImagesFromAssets.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        for(Object object1: this.$composition.getImages().values()) {
            A.checkNotNull(((E)object1));
            RememberLottieCompositionKt.access$maybeDecodeBase64Image(((E)object1));
            RememberLottieCompositionKt.access$maybeLoadImageFromAsset(this.$context, ((E)object1), this.$imageAssetsFolder);
        }
        return L.INSTANCE;
    }
}

