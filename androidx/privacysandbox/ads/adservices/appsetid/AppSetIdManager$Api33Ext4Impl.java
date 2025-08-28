package androidx.privacysandbox.ads.adservices.appsetid;

import O7.f;
import android.adservices.appsetid.AppSetId;
import android.adservices.appsetid.AppSetIdManager;
import android.content.Context;
import androidx.privacysandbox.ads.adservices.adid.b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public final class AppSetIdManager.Api33Ext4Impl extends d {
    public final AppSetIdManager a;

    public AppSetIdManager.Api33Ext4Impl(AppSetIdManager appSetIdManager0) {
        A.checkNotNullParameter(appSetIdManager0, "mAppSetIdManager");
        super();
        this.a = appSetIdManager0;
    }

    public AppSetIdManager.Api33Ext4Impl(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(AppSetIdManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…:class.java\n            )");
        this(((AppSetIdManager)object0));
    }

    public final Object a(kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.getAppSetId(new b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object access$getAppSetIdAsyncInternal(AppSetIdManager.Api33Ext4Impl appSetIdManager$Api33Ext4Impl0, kotlin.coroutines.d d0) {
        return appSetIdManager$Api33Ext4Impl0.a(d0);
    }

    @Override  // androidx.privacysandbox.ads.adservices.appsetid.d
    public Object getAppSetId(kotlin.coroutines.d d0) {
        AppSetIdManager.Api33Ext4Impl appSetIdManager$Api33Ext4Impl0;
        androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager.Api33Ext4Impl.getAppSetId.1 appSetIdManager$Api33Ext4Impl$getAppSetId$10;
        if(d0 instanceof androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager.Api33Ext4Impl.getAppSetId.1) {
            appSetIdManager$Api33Ext4Impl$getAppSetId$10 = (androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager.Api33Ext4Impl.getAppSetId.1)d0;
            int v = appSetIdManager$Api33Ext4Impl$getAppSetId$10.label;
            if((v & 0x80000000) == 0) {
                appSetIdManager$Api33Ext4Impl$getAppSetId$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AppSetIdManager.Api33Ext4Impl.this = appSetIdManager$Api33Ext4Impl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppSetIdManager.Api33Ext4Impl.this.getAppSetId(this);
                    }
                };
            }
            else {
                appSetIdManager$Api33Ext4Impl$getAppSetId$10.label = v ^ 0x80000000;
            }
        }
        else {
            appSetIdManager$Api33Ext4Impl$getAppSetId$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AppSetIdManager.Api33Ext4Impl.this = appSetIdManager$Api33Ext4Impl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppSetIdManager.Api33Ext4Impl.this.getAppSetId(this);
                }
            };
        }
        Object object0 = appSetIdManager$Api33Ext4Impl$getAppSetId$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appSetIdManager$Api33Ext4Impl$getAppSetId$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appSetIdManager$Api33Ext4Impl$getAppSetId$10.L$0 = this;
                appSetIdManager$Api33Ext4Impl$getAppSetId$10.label = 1;
                object0 = this.a(appSetIdManager$Api33Ext4Impl$getAppSetId$10);
                if(object0 == object1) {
                    return object1;
                }
                appSetIdManager$Api33Ext4Impl0 = this;
                break;
            }
            case 1: {
                appSetIdManager$Api33Ext4Impl0 = (AppSetIdManager.Api33Ext4Impl)appSetIdManager$Api33Ext4Impl$getAppSetId$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        appSetIdManager$Api33Ext4Impl0.getClass();
        if(((AppSetId)object0).getScope() == 1) {
            String s = ((AppSetId)object0).getId();
            A.checkNotNullExpressionValue(s, "response.id");
            return new androidx.privacysandbox.ads.adservices.appsetid.b(s, 1);
        }
        String s1 = ((AppSetId)object0).getId();
        A.checkNotNullExpressionValue(s1, "response.id");
        return new androidx.privacysandbox.ads.adservices.appsetid.b(s1, 2);
    }
}

