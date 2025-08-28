package net.daum.mf.login.api;

import O7.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.mf.login.api.DaumLoginWebApi", f = "DaumLoginWebApi.kt", i = {0}, l = {110}, m = "performKakaoSsoTokenLogin-0E7RQCE", n = {"webView"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class DaumLoginWebApi.performKakaoSsoTokenLogin.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public DaumLoginWebApi.performKakaoSsoTokenLogin.1(DaumLoginWebApi daumLoginWebApi0, kotlin.coroutines.d d0) {
        DaumLoginWebApi.this = daumLoginWebApi0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        Object object1 = DaumLoginWebApi.access$performKakaoSsoTokenLogin-0E7RQCE(DaumLoginWebApi.this, null, 0L, this);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
    }
}

