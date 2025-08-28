package com.kakao.emoticon.controller;

import O7.d;
import S6.h;
import U7.p;
import android.widget.ImageView;
import com.kakao.emoticon.net.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeLoadUrl$3", f = "EmoticonResourceLoader.kt", i = {0}, l = {80}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/emoticon/net/b;", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeLoadUrl.3 extends SuspendLambda implements p {
    final h $listener;
    final ImageView $view;
    Object L$0;
    int label;
    private b p$0;

    public EmoticonResourceLoader.executeLoadUrl.3(ImageView imageView0, h h0, kotlin.coroutines.d d0) {
        this.$view = imageView0;
        this.$listener = h0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.executeLoadUrl.3(this.$view, this.$listener, d0);
        d1.p$0 = (b)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.executeLoadUrl.3)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                ImageView imageView0 = this.$view;
                int v = B6.d.emoticon_default_bg;
                this.L$0 = this.p$0;
                this.label = 1;
                e.INSTANCE.getClass();
                if(imageView0 == null || v == -1) {
                    object2 = L.INSTANCE;
                }
                else {
                    object2 = j.withContext(j0.getMain(), new EmoticonResourceLoader.drawBackgroundRes.2(imageView0, v, null), this);
                    if(object2 != a.getCOROUTINE_SUSPENDED()) {
                        object2 = L.INSTANCE;
                    }
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                b b0 = (b)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        h h0 = this.$listener;
        if(h0 != null) {
            h0.onLoadFailed();
        }
        return L.INSTANCE;
    }
}

