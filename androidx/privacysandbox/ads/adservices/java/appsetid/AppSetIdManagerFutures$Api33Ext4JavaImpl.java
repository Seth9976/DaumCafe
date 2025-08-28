package androidx.privacysandbox.ads.adservices.java.appsetid;

import U7.p;
import androidx.privacysandbox.ads.adservices.appsetid.d;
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

public final class AppSetIdManagerFutures.Api33Ext4JavaImpl extends b {
    public final d a;

    public AppSetIdManagerFutures.Api33Ext4JavaImpl(d d0) {
        A.checkNotNullParameter(d0, "mAppSetIdManager");
        super();
        this.a = d0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.appsetid.b
    public l1 getAppSetIdAsync() {
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(null) {
            int label;

            {
                AppSetIdManagerFutures.Api33Ext4JavaImpl.this = appSetIdManagerFutures$Api33Ext4JavaImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.privacysandbox.ads.adservices.java.appsetid.AppSetIdManagerFutures.Api33Ext4JavaImpl.getAppSetIdAsync.1(AppSetIdManagerFutures.Api33Ext4JavaImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.appsetid.AppSetIdManagerFutures.Api33Ext4JavaImpl.getAppSetIdAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = AppSetIdManagerFutures.Api33Ext4JavaImpl.this.a.getAppSetId(this);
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

