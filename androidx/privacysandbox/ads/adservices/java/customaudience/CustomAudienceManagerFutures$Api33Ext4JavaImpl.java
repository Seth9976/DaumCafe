package androidx.privacysandbox.ads.adservices.java.customaudience;

import U7.p;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import com.google.common.util.concurrent.l1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import v1.e;
import v1.f;
import v1.g;

public final class CustomAudienceManagerFutures.Api33Ext4JavaImpl extends b {
    public final e a;

    public CustomAudienceManagerFutures.Api33Ext4JavaImpl(e e0) {
        super();
        this.a = e0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.customaudience.b
    public l1 joinCustomAudienceAsync(f f0) {
        A.checkNotNullParameter(f0, "request");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(f0, null) {
            final f $request;
            int label;

            {
                CustomAudienceManagerFutures.Api33Ext4JavaImpl.this = customAudienceManagerFutures$Api33Ext4JavaImpl0;
                this.$request = f0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures.Api33Ext4JavaImpl.joinCustomAudienceAsync.1(CustomAudienceManagerFutures.Api33Ext4JavaImpl.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures.Api33Ext4JavaImpl.joinCustomAudienceAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        e e0 = CustomAudienceManagerFutures.Api33Ext4JavaImpl.this.a;
                        A.checkNotNull(e0);
                        this.label = 1;
                        return e0.joinCustomAudience(this.$request, this) == object1 ? object1 : L.INSTANCE;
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

    @Override  // androidx.privacysandbox.ads.adservices.java.customaudience.b
    public l1 leaveCustomAudienceAsync(g g0) {
        A.checkNotNullParameter(g0, "request");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(g0, null) {
            final g $request;
            int label;

            {
                CustomAudienceManagerFutures.Api33Ext4JavaImpl.this = customAudienceManagerFutures$Api33Ext4JavaImpl0;
                this.$request = g0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures.Api33Ext4JavaImpl.leaveCustomAudienceAsync.1(CustomAudienceManagerFutures.Api33Ext4JavaImpl.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures.Api33Ext4JavaImpl.leaveCustomAudienceAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        e e0 = CustomAudienceManagerFutures.Api33Ext4JavaImpl.this.a;
                        A.checkNotNull(e0);
                        this.label = 1;
                        return e0.leaveCustomAudience(this.$request, this) == object1 ? object1 : L.INSTANCE;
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
}

