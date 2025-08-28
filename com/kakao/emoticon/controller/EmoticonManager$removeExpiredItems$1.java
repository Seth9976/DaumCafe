package com.kakao.emoticon.controller;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.kakao.emoticon.controller.EmoticonManager", f = "EmoticonManager.kt", i = {0}, l = {204}, m = "removeExpiredItems", n = {"this"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0082@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/coroutines/d;", "Lkotlin/L;", "continuation", "", "removeExpiredItems", "(Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonManager.removeExpiredItems.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public EmoticonManager.removeExpiredItems.1(EmoticonManager emoticonManager0, kotlin.coroutines.d d0) {
        EmoticonManager.this = emoticonManager0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return EmoticonManager.this.a(this);
    }
}

