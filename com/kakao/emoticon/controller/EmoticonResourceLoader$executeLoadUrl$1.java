package com.kakao.emoticon.controller;

import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeLoadUrl$1", f = "EmoticonResourceLoader.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeLoadUrl.1 extends SuspendLambda implements l {
    final String $url;
    int label;

    public EmoticonResourceLoader.executeLoadUrl.1(String s, kotlin.coroutines.d d0) {
        this.$url = s;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        return new EmoticonResourceLoader.executeLoadUrl.1(this.$url, d0);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return ((EmoticonResourceLoader.executeLoadUrl.1)this.create(((kotlin.coroutines.d)object0))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = e.INSTANCE.d(this.$url, this);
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

