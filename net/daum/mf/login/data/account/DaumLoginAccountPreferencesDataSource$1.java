package net.daum.mf.login.data.account;

import O7.d;
import U7.p;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.sync.b;

@d(c = "net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource$1", f = "DaumLoginAccountPreferencesDataSource.kt", i = {0}, l = {0x40}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginAccountPreferencesDataSource.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public DaumLoginAccountPreferencesDataSource.1(kotlin.coroutines.d d0) {
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DaumLoginAccountPreferencesDataSource.1(d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DaumLoginAccountPreferencesDataSource.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        b b1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = DaumLoginAccountPreferencesDataSource.access$getMutex$p();
                this.L$0 = b0;
                this.label = 1;
                if(b0.lock(null, this) == object1) {
                    return object1;
                }
                b1 = b0;
                break;
            }
            case 1: {
                b1 = (b)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            net.daum.mf.login.data.account.b b2 = net.daum.mf.login.data.account.a.INSTANCE.migrate();
            if(b2 != null) {
                SharedPreferences sharedPreferences0 = DaumLoginAccountPreferencesDataSource.access$getPreferences(DaumLoginAccountPreferencesDataSource.INSTANCE);
                A.checkNotNullExpressionValue(sharedPreferences0, "access$getPreferences(...)");
                SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
                try {
                    object2 = Result.constructor-impl(new com.google.gson.d().toJson(b2));
                }
                catch(Throwable throwable1) {
                    object2 = Result.constructor-impl(r.createFailure(throwable1));
                }
                if(Result.isFailure-impl(object2)) {
                    object2 = null;
                }
                sharedPreferences$Editor0.putString("last_login_account", ((String)object2));
                sharedPreferences$Editor0.apply();
            }
        }
        catch(Throwable throwable0) {
            b1.unlock(null);
            throw throwable0;
        }
        b1.unlock(null);
        return L.INSTANCE;
    }
}

