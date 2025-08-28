package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionConfig.Builder;
import android.adservices.adselection.AdSelectionConfig;
import android.adservices.adselection.AdSelectionManager;
import android.adservices.adselection.AdSelectionOutcome;
import android.adservices.adselection.ReportImpressionRequest;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;
import u1.c;

public final class AdSelectionManager.Api33Ext4Impl extends d {
    public final AdSelectionManager a;

    public AdSelectionManager.Api33Ext4Impl(AdSelectionManager adSelectionManager0) {
        A.checkNotNullParameter(adSelectionManager0, "mAdSelectionManager");
        super();
        this.a = adSelectionManager0;
    }

    public AdSelectionManager.Api33Ext4Impl(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(AdSelectionManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…:class.java\n            )");
        this(((AdSelectionManager)object0));
    }

    public static AdSelectionConfig a(a a0) {
        AdSelectionSignals adSelectionSignals1;
        AdSelectionConfig.Builder adSelectionConfig$Builder0 = b.c();
        AdSelectionSignals adSelectionSignals0 = b.m(a0.getAdSelectionSignals().getSignals());
        A.checkNotNullExpressionValue(adSelectionSignals0, "fromString(request.signals)");
        AdSelectionConfig.Builder adSelectionConfig$Builder1 = b.d(adSelectionConfig$Builder0, adSelectionSignals0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: a0.getCustomAudienceBuyers()) {
            AdTechIdentifier adTechIdentifier0 = b.n(((c)object0).getIdentifier());
            A.checkNotNullExpressionValue(adTechIdentifier0, "fromString(buyer.identifier)");
            arrayList0.add(adTechIdentifier0);
        }
        AdSelectionConfig.Builder adSelectionConfig$Builder2 = b.e(b.f(b.g(adSelectionConfig$Builder1, arrayList0), a0.getDecisionLogicUri()), b.n(a0.getSeller().getIdentifier()));
        Map map0 = a0.getPerBuyerSignals();
        HashMap hashMap0 = new HashMap();
        for(Object object1: map0.keySet()) {
            c c0 = (c)object1;
            AdTechIdentifier adTechIdentifier1 = b.n(c0.getIdentifier());
            A.checkNotNullExpressionValue(adTechIdentifier1, "fromString(key.identifier)");
            if(map0.get(c0) == null) {
                adSelectionSignals1 = null;
            }
            else {
                Object object2 = map0.get(c0);
                A.checkNotNull(object2);
                adSelectionSignals1 = b.m(((u1.b)object2).getSignals());
                A.checkNotNullExpressionValue(adSelectionSignals1, "fromString(request.signals)");
            }
            hashMap0.put(adTechIdentifier1, adSelectionSignals1);
        }
        AdSelectionConfig.Builder adSelectionConfig$Builder3 = adSelectionConfig$Builder2.setPerBuyerSignals(hashMap0);
        AdSelectionSignals adSelectionSignals2 = b.m(a0.getSellerSignals().getSignals());
        A.checkNotNullExpressionValue(adSelectionSignals2, "fromString(request.signals)");
        AdSelectionConfig adSelectionConfig0 = adSelectionConfig$Builder3.setSellerSignals(adSelectionSignals2).setTrustedScoringSignalsUri(a0.getTrustedScoringSignalsUri()).build();
        A.checkNotNullExpressionValue(adSelectionConfig0, "Builder()\n              …\n                .build()");
        return adSelectionConfig0;
    }

    public static final ReportImpressionRequest access$convertReportImpressionRequest(AdSelectionManager.Api33Ext4Impl adSelectionManager$Api33Ext4Impl0, f f0) {
        adSelectionManager$Api33Ext4Impl0.getClass();
        b.y();
        return b.j(f0.getAdSelectionId(), AdSelectionManager.Api33Ext4Impl.a(f0.getAdSelectionConfig()));
    }

    public static final Object access$selectAdsInternal(AdSelectionManager.Api33Ext4Impl adSelectionManager$Api33Ext4Impl0, AdSelectionConfig adSelectionConfig0, kotlin.coroutines.d d0) {
        return adSelectionManager$Api33Ext4Impl0.b(adSelectionConfig0, d0);
    }

    public final Object b(AdSelectionConfig adSelectionConfig0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        b.z(this.a, adSelectionConfig0, new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.adselection.d
    public Object reportImpression(f f0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        b.A(this.a, AdSelectionManager.Api33Ext4Impl.access$convertReportImpressionRequest(this, f0), new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.privacysandbox.ads.adservices.adselection.d
    public Object selectAds(a a0, kotlin.coroutines.d d0) {
        AdSelectionManager.Api33Ext4Impl adSelectionManager$Api33Ext4Impl0;
        androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager.Api33Ext4Impl.selectAds.1 adSelectionManager$Api33Ext4Impl$selectAds$10;
        if(d0 instanceof androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager.Api33Ext4Impl.selectAds.1) {
            adSelectionManager$Api33Ext4Impl$selectAds$10 = (androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager.Api33Ext4Impl.selectAds.1)d0;
            int v = adSelectionManager$Api33Ext4Impl$selectAds$10.label;
            if((v & 0x80000000) == 0) {
                adSelectionManager$Api33Ext4Impl$selectAds$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AdSelectionManager.Api33Ext4Impl.this = adSelectionManager$Api33Ext4Impl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AdSelectionManager.Api33Ext4Impl.this.selectAds(null, this);
                    }
                };
            }
            else {
                adSelectionManager$Api33Ext4Impl$selectAds$10.label = v ^ 0x80000000;
            }
        }
        else {
            adSelectionManager$Api33Ext4Impl$selectAds$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AdSelectionManager.Api33Ext4Impl.this = adSelectionManager$Api33Ext4Impl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AdSelectionManager.Api33Ext4Impl.this.selectAds(null, this);
                }
            };
        }
        Object object0 = adSelectionManager$Api33Ext4Impl$selectAds$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(adSelectionManager$Api33Ext4Impl$selectAds$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                AdSelectionConfig adSelectionConfig0 = AdSelectionManager.Api33Ext4Impl.a(a0);
                adSelectionManager$Api33Ext4Impl$selectAds$10.L$0 = this;
                adSelectionManager$Api33Ext4Impl$selectAds$10.label = 1;
                object0 = this.b(adSelectionConfig0, adSelectionManager$Api33Ext4Impl$selectAds$10);
                if(object0 == object1) {
                    return object1;
                }
                adSelectionManager$Api33Ext4Impl0 = this;
                break;
            }
            case 1: {
                adSelectionManager$Api33Ext4Impl0 = (AdSelectionManager.Api33Ext4Impl)adSelectionManager$Api33Ext4Impl$selectAds$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        adSelectionManager$Api33Ext4Impl0.getClass();
        long v1 = ((AdSelectionOutcome)object0).getAdSelectionId();
        Uri uri0 = ((AdSelectionOutcome)object0).getRenderUri();
        A.checkNotNullExpressionValue(uri0, "response.renderUri");
        return new e(v1, uri0);
    }
}

