package com.kakao.emoticon.controller;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader", f = "EmoticonResourceLoader.kt", i = {0, 0, 0, 1, 1, 1}, l = {150, 0x9A}, m = "getBitmapFromExternalUrl", n = {"this", "url", "signature", "this", "url", "signature"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001A\u00020\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "url", "Lkotlin/coroutines/d;", "Landroid/graphics/Bitmap;", "continuation", "", "getBitmapFromExternalUrl", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.getBitmapFromExternalUrl.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public EmoticonResourceLoader.getBitmapFromExternalUrl.1(e e0, kotlin.coroutines.d d0) {
        e.this = e0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return e.this.d(null, this);
    }
}

