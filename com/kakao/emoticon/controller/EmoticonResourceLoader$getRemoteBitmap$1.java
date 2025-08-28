package com.kakao.emoticon.controller;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader", f = "EmoticonResourceLoader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {0xA5, 0xA8}, m = "getRemoteBitmap", n = {"this", "url", "key", "dirKey", "this", "url", "key", "dirKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00002\u000E\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0082@¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "url", "LG6/c;", "key", "dirKey", "Lkotlin/coroutines/d;", "Landroid/graphics/Bitmap;", "continuation", "", "getRemoteBitmap", "(Ljava/lang/String;LG6/c;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.getRemoteBitmap.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public EmoticonResourceLoader.getRemoteBitmap.1(e e0, kotlin.coroutines.d d0) {
        e.this = e0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return e.this.e(null, null, null, this);
    }
}

