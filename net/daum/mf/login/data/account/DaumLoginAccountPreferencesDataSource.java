package net.daum.mf.login.data.account;

import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class DaumLoginAccountPreferencesDataSource {
    public static final DaumLoginAccountPreferencesDataSource INSTANCE;
    public static final l a;
    public static final b b;

    static {
        DaumLoginAccountPreferencesDataSource.INSTANCE = new DaumLoginAccountPreferencesDataSource();  // 初始化器: Ljava/lang/Object;-><init>()V
        DaumLoginAccountPreferencesDataSource.a = n.lazy(DaumLoginAccountPreferencesDataSource.preferences.2.INSTANCE);
        DaumLoginAccountPreferencesDataSource.b = MutexKt.Mutex$default(false, 1, null);
        kotlinx.coroutines.l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new DaumLoginAccountPreferencesDataSource.1(null), 3, null);
    }

    public static final b access$getMutex$p() {
        return DaumLoginAccountPreferencesDataSource.b;
    }

    public static final SharedPreferences access$getPreferences(DaumLoginAccountPreferencesDataSource daumLoginAccountPreferencesDataSource0) {
        daumLoginAccountPreferencesDataSource0.getClass();
        return (SharedPreferences)DaumLoginAccountPreferencesDataSource.a.getValue();
    }

    public final Object clearLastLoginAccount(d d0) {
        b b1;
        net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.clearLastLoginAccount.1 daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10;
        if(d0 instanceof net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.clearLastLoginAccount.1) {
            daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10 = (net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.clearLastLoginAccount.1)d0;
            int v = daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginAccountPreferencesDataSource.this = daumLoginAccountPreferencesDataSource0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginAccountPreferencesDataSource.this.clearLastLoginAccount(this);
                    }
                };
            }
            else {
                daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginAccountPreferencesDataSource.this = daumLoginAccountPreferencesDataSource0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginAccountPreferencesDataSource.this.clearLastLoginAccount(this);
                }
            };
        }
        Object object0 = daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = DaumLoginAccountPreferencesDataSource.b;
                daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.L$0 = b0;
                daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.label = 1;
                if(b0.lock(null, daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10) == object1) {
                    return object1;
                }
                b1 = b0;
                break;
            }
            case 1: {
                b1 = (b)daumLoginAccountPreferencesDataSource$clearLastLoginAccount$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            DaumLoginAccountPreferencesDataSource.INSTANCE.getClass();
            SharedPreferences sharedPreferences0 = (SharedPreferences)DaumLoginAccountPreferencesDataSource.a.getValue();
            A.checkNotNullExpressionValue(sharedPreferences0, "<get-preferences>(...)");
            SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
            sharedPreferences$Editor0.remove("last_login_account");
            sharedPreferences$Editor0.apply();
        }
        catch(Throwable throwable0) {
            b1.unlock(null);
            throw throwable0;
        }
        b1.unlock(null);
        return L.INSTANCE;
    }

    public final Object getLastLoginAccount(d d0) {
        Object object3;
        Object object2;
        b b1;
        net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.getLastLoginAccount.1 daumLoginAccountPreferencesDataSource$getLastLoginAccount$10;
        if(d0 instanceof net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.getLastLoginAccount.1) {
            daumLoginAccountPreferencesDataSource$getLastLoginAccount$10 = (net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.getLastLoginAccount.1)d0;
            int v = daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginAccountPreferencesDataSource$getLastLoginAccount$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginAccountPreferencesDataSource.this = daumLoginAccountPreferencesDataSource0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginAccountPreferencesDataSource.this.getLastLoginAccount(this);
                    }
                };
            }
            else {
                daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginAccountPreferencesDataSource$getLastLoginAccount$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginAccountPreferencesDataSource.this = daumLoginAccountPreferencesDataSource0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginAccountPreferencesDataSource.this.getLastLoginAccount(this);
                }
            };
        }
        Object object0 = daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = DaumLoginAccountPreferencesDataSource.b;
                daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.L$0 = b0;
                daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.label = 1;
                if(b0.lock(null, daumLoginAccountPreferencesDataSource$getLastLoginAccount$10) == object1) {
                    return object1;
                }
                b1 = b0;
                break;
            }
            case 1: {
                b1 = (b)daumLoginAccountPreferencesDataSource$getLastLoginAccount$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            DaumLoginAccountPreferencesDataSource.INSTANCE.getClass();
            String s = ((SharedPreferences)DaumLoginAccountPreferencesDataSource.a.getValue()).getString("last_login_account", null);
            if(s == null || T.isBlank(s)) {
                goto label_37;
            }
            else {
                try {
                    object2 = Result.constructor-impl(((net.daum.mf.login.data.account.b)new com.google.gson.d().fromJson(s, net.daum.mf.login.data.account.b.class)));
                }
                catch(Throwable throwable1) {
                    object2 = Result.constructor-impl(r.createFailure(throwable1));
                }
                if(Result.isFailure-impl(object2)) {
                    object2 = null;
                }
                object3 = (net.daum.mf.login.data.account.b)object2;
            }
            goto label_38;
        }
        catch(Throwable throwable0) {
            b1.unlock(null);
            throw throwable0;
        }
    label_37:
        object3 = null;
    label_38:
        b1.unlock(null);
        return object3;
    }

    public final Object setLastLoginAccount(net.daum.mf.login.data.account.b b0, d d0) {
        Object object2;
        b b1;
        net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.setLastLoginAccount.1 daumLoginAccountPreferencesDataSource$setLastLoginAccount$10;
        if(d0 instanceof net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.setLastLoginAccount.1) {
            daumLoginAccountPreferencesDataSource$setLastLoginAccount$10 = (net.daum.mf.login.data.account.DaumLoginAccountPreferencesDataSource.setLastLoginAccount.1)d0;
            int v = daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginAccountPreferencesDataSource$setLastLoginAccount$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        DaumLoginAccountPreferencesDataSource.this = daumLoginAccountPreferencesDataSource0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginAccountPreferencesDataSource.this.setLastLoginAccount(null, this);
                    }
                };
            }
            else {
                daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginAccountPreferencesDataSource$setLastLoginAccount$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    DaumLoginAccountPreferencesDataSource.this = daumLoginAccountPreferencesDataSource0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginAccountPreferencesDataSource.this.setLastLoginAccount(null, this);
                }
            };
        }
        Object object0 = daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.L$0 = b0;
                b1 = DaumLoginAccountPreferencesDataSource.b;
                daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.L$1 = b1;
                daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.label = 1;
                if(b1.lock(null, daumLoginAccountPreferencesDataSource$setLastLoginAccount$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                b b2 = (b)daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.L$1;
                net.daum.mf.login.data.account.b b3 = (net.daum.mf.login.data.account.b)daumLoginAccountPreferencesDataSource$setLastLoginAccount$10.L$0;
                r.throwOnFailure(object0);
                b1 = b2;
                b0 = b3;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            DaumLoginAccountPreferencesDataSource.INSTANCE.getClass();
            SharedPreferences sharedPreferences0 = (SharedPreferences)DaumLoginAccountPreferencesDataSource.a.getValue();
            A.checkNotNullExpressionValue(sharedPreferences0, "<get-preferences>(...)");
            SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
            try {
                object2 = Result.constructor-impl(new com.google.gson.d().toJson(b0));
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
        catch(Throwable throwable0) {
            b1.unlock(null);
            throw throwable0;
        }
        b1.unlock(null);
        return L.INSTANCE;
    }
}

