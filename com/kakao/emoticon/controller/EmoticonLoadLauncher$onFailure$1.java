package com.kakao.emoticon.controller;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.kakao.emoticon.controller.EmoticonLoadLauncher", f = "EmoticonLoadLauncher.kt", i = {0, 0, 0, 0}, l = {74}, m = "onFailure", n = {"this", "failBlock", "e", "apiError"}, s = {"L$0", "L$1", "L$2", "L$3"})
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\n\u001A\u0004\u0018\u00010\u00042&\b\u0002\u0010\u0005\u001A \b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00002\n\u0010\b\u001A\u00060\u0006j\u0002`\u00072\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082@¢\u0006\u0004\b\n\u0010\u000B"}, d2 = {"Lkotlin/Function2;", "Lcom/kakao/emoticon/net/b;", "Lkotlin/coroutines/d;", "Lkotlin/L;", "", "failBlock", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "continuation", "onFailure", "(LU7/p;Ljava/lang/Exception;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonLoadLauncher.onFailure.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public EmoticonLoadLauncher.onFailure.1(EmoticonLoadLauncher emoticonLoadLauncher0, kotlin.coroutines.d d0) {
        EmoticonLoadLauncher.this = emoticonLoadLauncher0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return EmoticonLoadLauncher.this.a(null, null, this);
    }
}

