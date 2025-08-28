package com.kakao.emoticon.controller;

import O7.d;
import S6.h;
import T6.b;
import U7.p;
import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeLoadResource$2", f = "EmoticonResourceLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/graphics/Bitmap;", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeLoadResource.2 extends SuspendLambda implements p {
    final h $listener;
    final b $loadParam;
    final ImageView $view;
    int label;
    private Bitmap p$0;

    public EmoticonResourceLoader.executeLoadResource.2(ImageView imageView0, b b0, h h0, kotlin.coroutines.d d0) {
        this.$view = imageView0;
        this.$loadParam = b0;
        this.$listener = h0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.executeLoadResource.2(this.$view, this.$loadParam, this.$listener, d0);
        d1.p$0 = (Bitmap)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.executeLoadResource.2)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Bitmap bitmap0 = this.p$0;
        String s = this.$loadParam.getKey();
        if(e.access$isSameKeySet(e.INSTANCE, this.$view, s)) {
            this.$view.setBackgroundResource(0);
            this.$view.setImageBitmap(bitmap0);
        }
        h h0 = this.$listener;
        if(h0 != null) {
            h0.onLoadComplete();
        }
        return L.INSTANCE;
    }
}

