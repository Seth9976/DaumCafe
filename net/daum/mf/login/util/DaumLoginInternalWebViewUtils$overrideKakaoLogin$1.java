package net.daum.mf.login.util;

import O7.d;
import U7.a;
import U7.p;
import android.net.Uri;
import android.os.SystemClock;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.G0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.V;
import net.daum.mf.login.data.login.DaumLoginRepository;
import net.daum.mf.login.model.DaumLoginWebCallback;

@d(c = "net.daum.mf.login.util.DaumLoginInternalWebViewUtils$overrideKakaoLogin$1", f = "DaumLoginInternalWebViewUtils.kt", i = {}, l = {0x72}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInternalWebViewUtils.overrideKakaoLogin.1 extends SuspendLambda implements p {
    final DaumLoginWebCallback $callback;
    final q $result;
    final a $uiLogin;
    final String $url;
    int label;

    public DaumLoginInternalWebViewUtils.overrideKakaoLogin.1(String s, DaumLoginWebCallback daumLoginWebCallback0, q q0, a a0, kotlin.coroutines.d d0) {
        this.$url = s;
        this.$callback = daumLoginWebCallback0;
        this.$result = q0;
        this.$uiLogin = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DaumLoginInternalWebViewUtils.overrideKakaoLogin.1(this.$url, this.$callback, this.$result, this.$uiLogin, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DaumLoginInternalWebViewUtils.overrideKakaoLogin.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object2 = DaumLoginRepository.INSTANCE.backgroundLogin-IoAF18A(this);
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                object2 = ((Result)object0).unbox-impl();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(Result.isSuccess-impl(object2)) {
            Long long0 = O7.a.boxLong(SystemClock.elapsedRealtime());
            f.access$getKakaoLoginSuccessMap$p().put(this.$url, long0);
            Uri uri0 = Uri.parse(this.$url);
            Map map0 = G0.mutableMapOf(new Pair[]{t.to("Referer", uri0.getScheme() + "://" + uri0.getHost())});
            this.$callback.onLoginSuccess(this.$result.getRedirectUrl(), map0);
            return L.INSTANCE;
        }
        this.$uiLogin.invoke();
        return L.INSTANCE;
    }
}

