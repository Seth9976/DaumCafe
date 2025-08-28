package androidx.privacysandbox.ads.adservices.adid;

import O7.f;
import android.adservices.adid.AdId;
import android.adservices.adid.AdIdManager;
import android.content.Context;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public final class AdIdManager.Api33Ext4Impl extends d {
    public final AdIdManager a;

    public AdIdManager.Api33Ext4Impl(AdIdManager adIdManager0) {
        A.checkNotNullParameter(adIdManager0, "mAdIdManager");
        super();
        this.a = adIdManager0;
    }

    public AdIdManager.Api33Ext4Impl(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(AdIdManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…:class.java\n            )");
        this(((AdIdManager)object0));
    }

    public final Object a(kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.getAdId(new b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object access$getAdIdAsyncInternal(AdIdManager.Api33Ext4Impl adIdManager$Api33Ext4Impl0, kotlin.coroutines.d d0) {
        return adIdManager$Api33Ext4Impl0.a(d0);
    }

    @Override  // androidx.privacysandbox.ads.adservices.adid.d
    public Object getAdId(kotlin.coroutines.d d0) {
        AdIdManager.Api33Ext4Impl adIdManager$Api33Ext4Impl0;
        androidx.privacysandbox.ads.adservices.adid.AdIdManager.Api33Ext4Impl.getAdId.1 adIdManager$Api33Ext4Impl$getAdId$10;
        if(d0 instanceof androidx.privacysandbox.ads.adservices.adid.AdIdManager.Api33Ext4Impl.getAdId.1) {
            adIdManager$Api33Ext4Impl$getAdId$10 = (androidx.privacysandbox.ads.adservices.adid.AdIdManager.Api33Ext4Impl.getAdId.1)d0;
            int v = adIdManager$Api33Ext4Impl$getAdId$10.label;
            if((v & 0x80000000) == 0) {
                adIdManager$Api33Ext4Impl$getAdId$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AdIdManager.Api33Ext4Impl.this = adIdManager$Api33Ext4Impl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AdIdManager.Api33Ext4Impl.this.getAdId(this);
                    }
                };
            }
            else {
                adIdManager$Api33Ext4Impl$getAdId$10.label = v ^ 0x80000000;
            }
        }
        else {
            adIdManager$Api33Ext4Impl$getAdId$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AdIdManager.Api33Ext4Impl.this = adIdManager$Api33Ext4Impl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AdIdManager.Api33Ext4Impl.this.getAdId(this);
                }
            };
        }
        Object object0 = adIdManager$Api33Ext4Impl$getAdId$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(adIdManager$Api33Ext4Impl$getAdId$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                adIdManager$Api33Ext4Impl$getAdId$10.L$0 = this;
                adIdManager$Api33Ext4Impl$getAdId$10.label = 1;
                object0 = this.a(adIdManager$Api33Ext4Impl$getAdId$10);
                if(object0 == object1) {
                    return object1;
                }
                adIdManager$Api33Ext4Impl0 = this;
                break;
            }
            case 1: {
                adIdManager$Api33Ext4Impl0 = (AdIdManager.Api33Ext4Impl)adIdManager$Api33Ext4Impl$getAdId$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        adIdManager$Api33Ext4Impl0.getClass();
        String s = ((AdId)object0).getAdId();
        A.checkNotNullExpressionValue(s, "response.adId");
        return new androidx.privacysandbox.ads.adservices.adid.a(s, ((AdId)object0).isLimitAdTrackingEnabled());
    }
}

