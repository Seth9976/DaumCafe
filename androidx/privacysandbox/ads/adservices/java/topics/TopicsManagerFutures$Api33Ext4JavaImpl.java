package androidx.privacysandbox.ads.adservices.java.topics;

import U7.p;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import androidx.privacysandbox.ads.adservices.topics.a;
import androidx.privacysandbox.ads.adservices.topics.e;
import com.google.common.util.concurrent.l1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public final class TopicsManagerFutures.Api33Ext4JavaImpl extends b {
    public final e a;

    public TopicsManagerFutures.Api33Ext4JavaImpl(e e0) {
        A.checkNotNullParameter(e0, "mTopicsManager");
        super();
        this.a = e0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.topics.b
    public l1 getTopicsAsync(a a0) {
        A.checkNotNullParameter(a0, "request");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getMain()), null, null, new p(a0, null) {
            final a $request;
            int label;

            {
                TopicsManagerFutures.Api33Ext4JavaImpl.this = topicsManagerFutures$Api33Ext4JavaImpl0;
                this.$request = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures.Api33Ext4JavaImpl.getTopicsAsync.1(TopicsManagerFutures.Api33Ext4JavaImpl.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures.Api33Ext4JavaImpl.getTopicsAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = TopicsManagerFutures.Api33Ext4JavaImpl.this.a.getTopics(this.$request, this);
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

