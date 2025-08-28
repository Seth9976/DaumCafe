package net.daum.mf.login.api;

import O7.d;
import U7.p;
import android.os.SystemClock;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.V;
import kotlinx.coroutines.r;

@d(c = "net.daum.mf.login.api.DaumLoginWebApi$performSsoLogin$2$1$1$1$performNewKakaoSsoTokenLogin$1", f = "DaumLoginWebApi.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginWebApi.performSsoLogin.2.1.1.1.performNewKakaoSsoTokenLogin.1 extends SuspendLambda implements p {
    final r $continuation;
    final long $start;
    final DaumLoginWebApi $this_runCatching;
    final String $url;
    int label;

    public DaumLoginWebApi.performSsoLogin.2.1.1.1.performNewKakaoSsoTokenLogin.1(DaumLoginWebApi daumLoginWebApi0, String s, long v, r r0, kotlin.coroutines.d d0) {
        this.$this_runCatching = daumLoginWebApi0;
        this.$url = s;
        this.$start = v;
        this.$continuation = r0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DaumLoginWebApi.performSsoLogin.2.1.1.1.performNewKakaoSsoTokenLogin.1(this.$this_runCatching, this.$url, this.$start, this.$continuation, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DaumLoginWebApi.performSsoLogin.2.1.1.1.performNewKakaoSsoTokenLogin.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                long v = SystemClock.elapsedRealtime();
                this.label = 1;
                object2 = DaumLoginWebApi.access$performKakaoSsoTokenLogin-0E7RQCE(this.$this_runCatching, this.$url, 10000L - (v - this.$start), this);
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                object2 = ((Result)object0).unbox-impl();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Result result0 = Result.box-impl(object2);
        result0.unbox-impl();
        if(!this.$continuation.isActive()) {
            result0 = null;
        }
        if(result0 != null) {
            Object object3 = Result.constructor-impl(Result.box-impl(result0.unbox-impl()));
            this.$continuation.resumeWith(object3);
        }
        return L.INSTANCE;
    }
}

