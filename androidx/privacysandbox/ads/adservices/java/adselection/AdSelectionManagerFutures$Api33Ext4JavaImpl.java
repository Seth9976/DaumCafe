package androidx.privacysandbox.ads.adservices.java.adselection;

import U7.p;
import androidx.privacysandbox.ads.adservices.adselection.d;
import androidx.privacysandbox.ads.adservices.adselection.f;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import com.google.common.util.concurrent.l1;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public final class AdSelectionManagerFutures.Api33Ext4JavaImpl extends b {
    public final d a;

    public AdSelectionManagerFutures.Api33Ext4JavaImpl(d d0) {
        super();
        this.a = d0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.adselection.b
    public l1 reportImpressionAsync(f f0) {
        A.checkNotNullParameter(f0, "reportImpressionRequest");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(f0, null) {
            final f $reportImpressionRequest;
            int label;

            {
                AdSelectionManagerFutures.Api33Ext4JavaImpl.this = adSelectionManagerFutures$Api33Ext4JavaImpl0;
                this.$reportImpressionRequest = f0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures.Api33Ext4JavaImpl.reportImpressionAsync.1(AdSelectionManagerFutures.Api33Ext4JavaImpl.this, this.$reportImpressionRequest, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures.Api33Ext4JavaImpl.reportImpressionAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        d d0 = AdSelectionManagerFutures.Api33Ext4JavaImpl.this.a;
                        A.checkNotNull(d0);
                        this.label = 1;
                        return d0.reportImpression(this.$reportImpressionRequest, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null), null, 1, null);
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.adselection.b
    public l1 selectAdsAsync(androidx.privacysandbox.ads.adservices.adselection.a a0) {
        A.checkNotNullParameter(a0, "adSelectionConfig");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(a0, null) {
            final androidx.privacysandbox.ads.adservices.adselection.a $adSelectionConfig;
            int label;

            {
                AdSelectionManagerFutures.Api33Ext4JavaImpl.this = adSelectionManagerFutures$Api33Ext4JavaImpl0;
                this.$adSelectionConfig = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures.Api33Ext4JavaImpl.selectAdsAsync.1(AdSelectionManagerFutures.Api33Ext4JavaImpl.this, this.$adSelectionConfig, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures.Api33Ext4JavaImpl.selectAdsAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        d d0 = AdSelectionManagerFutures.Api33Ext4JavaImpl.this.a;
                        A.checkNotNull(d0);
                        this.label = 1;
                        object0 = d0.selectAds(this.$adSelectionConfig, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null), null, 1, null);
    }
}

