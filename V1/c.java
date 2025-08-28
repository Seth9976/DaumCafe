package v1;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience.Builder;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest.Builder;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.LeaveCustomAudienceRequest.Builder;
import android.adservices.customaudience.LeaveCustomAudienceRequest;
import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.h;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;
import u1.b;

public final class c extends e {
    public final CustomAudienceManager a;

    public c(CustomAudienceManager customAudienceManager0) {
        A.checkNotNullParameter(customAudienceManager0, "customAudienceManager");
        super();
        this.a = customAudienceManager0;
    }

    public c(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(CustomAudienceManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…:class.java\n            )");
        this(((CustomAudienceManager)object0));
    }

    public static final JoinCustomAudienceRequest access$convertJoinRequest(c c0, f f0) {
        c0.getClass();
        JoinCustomAudienceRequest.Builder joinCustomAudienceRequest$Builder0 = h.m();
        a a0 = f0.getCustomAudience();
        CustomAudience.Builder customAudience$Builder0 = h.d().setActivationTime(a0.getActivationTime());
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: a0.getAds()) {
            AdData adData0 = h.c().setMetadata(((u1.a)object0).getMetadata()).setRenderUri(((u1.a)object0).getRenderUri()).build();
            A.checkNotNullExpressionValue(adData0, "Builder()\n              …                 .build()");
            arrayList0.add(adData0);
        }
        CustomAudience.Builder customAudience$Builder1 = customAudience$Builder0.setAds(arrayList0).setBiddingLogicUri(a0.getBiddingLogicUri());
        AdTechIdentifier adTechIdentifier0 = AdTechIdentifier.fromString(a0.getBuyer().getIdentifier());
        A.checkNotNullExpressionValue(adTechIdentifier0, "fromString(input.identifier)");
        v1.h h0 = a0.getTrustedBiddingSignals();
        AdSelectionSignals adSelectionSignals0 = null;
        CustomAudience.Builder customAudience$Builder2 = customAudience$Builder1.setBuyer(adTechIdentifier0).setDailyUpdateUri(a0.getDailyUpdateUri()).setExpirationTime(a0.getExpirationTime()).setName(a0.getName()).setTrustedBiddingData((h0 == null ? null : h.o().setTrustedBiddingKeys(h0.getTrustedBiddingKeys()).setTrustedBiddingUri(h0.getTrustedBiddingUri()).build()));
        b b0 = a0.getUserBiddingSignals();
        if(b0 != null) {
            adSelectionSignals0 = AdSelectionSignals.fromString(b0.getSignals());
        }
        CustomAudience customAudience0 = customAudience$Builder2.setUserBiddingSignals(adSelectionSignals0).build();
        A.checkNotNullExpressionValue(customAudience0, "Builder()\n              …\n                .build()");
        JoinCustomAudienceRequest joinCustomAudienceRequest0 = joinCustomAudienceRequest$Builder0.setCustomAudience(customAudience0).build();
        A.checkNotNullExpressionValue(joinCustomAudienceRequest0, "Builder()\n              …\n                .build()");
        return joinCustomAudienceRequest0;
    }

    public static final LeaveCustomAudienceRequest access$convertLeaveRequest(c c0, g g0) {
        c0.getClass();
        LeaveCustomAudienceRequest.Builder leaveCustomAudienceRequest$Builder0 = h.n();
        AdTechIdentifier adTechIdentifier0 = AdTechIdentifier.fromString(g0.getBuyer().getIdentifier());
        A.checkNotNullExpressionValue(adTechIdentifier0, "fromString(input.identifier)");
        LeaveCustomAudienceRequest leaveCustomAudienceRequest0 = leaveCustomAudienceRequest$Builder0.setBuyer(adTechIdentifier0).setName(g0.getName()).build();
        A.checkNotNullExpressionValue(leaveCustomAudienceRequest0, "Builder()\n              …\n                .build()");
        return leaveCustomAudienceRequest0;
    }

    @Override  // v1.e
    public Object joinCustomAudience(f f0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.joinCustomAudience(c.access$convertJoinRequest(this, f0), new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // v1.e
    public Object leaveCustomAudience(g g0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.leaveCustomAudience(c.access$convertLeaveRequest(this, g0), new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

