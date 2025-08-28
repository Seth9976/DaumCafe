package androidx.privacysandbox.ads.adservices.java.adid;

import U7.p;
import androidx.privacysandbox.ads.adservices.adid.d;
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

public final class AdIdManagerFutures.Api33Ext4JavaImpl extends b {
    public final d a;

    public AdIdManagerFutures.Api33Ext4JavaImpl(d d0) {
        A.checkNotNullParameter(d0, "mAdIdManager");
        super();
        this.a = d0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.adid.b
    public l1 getAdIdAsync() {
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(null) {
            int label;

            {
                AdIdManagerFutures.Api33Ext4JavaImpl.this = adIdManagerFutures$Api33Ext4JavaImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.privacysandbox.ads.adservices.java.adid.AdIdManagerFutures.Api33Ext4JavaImpl.getAdIdAsync.1(AdIdManagerFutures.Api33Ext4JavaImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.adid.AdIdManagerFutures.Api33Ext4JavaImpl.getAdIdAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = AdIdManagerFutures.Api33Ext4JavaImpl.this.a.getAdId(this);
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

