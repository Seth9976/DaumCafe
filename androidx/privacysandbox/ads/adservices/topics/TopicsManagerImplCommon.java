package androidx.privacysandbox.ads.adservices.topics;

import O7.f;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import androidx.privacysandbox.ads.adservices.adid.b;
import java.util.ArrayList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public class TopicsManagerImplCommon extends e {
    public final TopicsManager a;

    public TopicsManagerImplCommon(TopicsManager topicsManager0) {
        A.checkNotNullParameter(topicsManager0, "mTopicsManager");
        super();
        this.a = topicsManager0;
    }

    public static Object a(TopicsManagerImplCommon topicsManagerImplCommon0, a a0, d d0) {
        androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon.getTopics.1 topicsManagerImplCommon$getTopics$10;
        if(d0 instanceof androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon.getTopics.1) {
            topicsManagerImplCommon$getTopics$10 = (androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon.getTopics.1)d0;
            int v = topicsManagerImplCommon$getTopics$10.label;
            if((v & 0x80000000) == 0) {
                topicsManagerImplCommon$getTopics$10 = new ContinuationImpl(topicsManagerImplCommon0, d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        TopicsManagerImplCommon.this = topicsManagerImplCommon0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TopicsManagerImplCommon.a(TopicsManagerImplCommon.this, null, this);
                    }
                };
            }
            else {
                topicsManagerImplCommon$getTopics$10.label = v ^ 0x80000000;
            }
        }
        else {
            topicsManagerImplCommon$getTopics$10 = new ContinuationImpl(topicsManagerImplCommon0, d0) {
                Object L$0;
                int label;
                Object result;

                {
                    TopicsManagerImplCommon.this = topicsManagerImplCommon0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TopicsManagerImplCommon.a(TopicsManagerImplCommon.this, null, this);
                }
            };
        }
        Object object0 = topicsManagerImplCommon$getTopics$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(topicsManagerImplCommon$getTopics$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                GetTopicsRequest getTopicsRequest0 = topicsManagerImplCommon0.convertRequest$ads_adservices_release(a0);
                topicsManagerImplCommon$getTopics$10.L$0 = topicsManagerImplCommon0;
                topicsManagerImplCommon$getTopics$10.label = 1;
                object0 = topicsManagerImplCommon0.b(getTopicsRequest0, topicsManagerImplCommon$getTopics$10);
                return object0 == object1 ? object1 : topicsManagerImplCommon0.convertResponse$ads_adservices_release(((GetTopicsResponse)object0));
            }
            case 1: {
                topicsManagerImplCommon0 = (TopicsManagerImplCommon)topicsManagerImplCommon$getTopics$10.L$0;
                r.throwOnFailure(object0);
                return topicsManagerImplCommon0.convertResponse$ads_adservices_release(((GetTopicsResponse)object0));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object access$getTopicsAsyncInternal(TopicsManagerImplCommon topicsManagerImplCommon0, GetTopicsRequest getTopicsRequest0, d d0) {
        return topicsManagerImplCommon0.b(getTopicsRequest0, d0);
    }

    public final Object b(GetTopicsRequest getTopicsRequest0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        h.z(this.a, getTopicsRequest0, new b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public GetTopicsRequest convertRequest$ads_adservices_release(a a0) {
        A.checkNotNullParameter(a0, "request");
        GetTopicsRequest getTopicsRequest0 = androidx.privacysandbox.ads.adservices.adselection.b.o().setAdsSdkName(a0.getAdsSdkName()).build();
        A.checkNotNullExpressionValue(getTopicsRequest0, "Builder()\n            .s…ame)\n            .build()");
        return getTopicsRequest0;
    }

    public final androidx.privacysandbox.ads.adservices.topics.b convertResponse$ads_adservices_release(GetTopicsResponse getTopicsResponse0) {
        A.checkNotNullParameter(getTopicsResponse0, "response");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: getTopicsResponse0.getTopics()) {
            Topic topic0 = (Topic)object0;
            arrayList0.add(new c(topic0.getTaxonomyVersion(), topic0.getModelVersion(), h.b(topic0)));
        }
        return new androidx.privacysandbox.ads.adservices.topics.b(arrayList0);
    }

    @Override  // androidx.privacysandbox.ads.adservices.topics.e
    public Object getTopics(a a0, d d0) {
        return TopicsManagerImplCommon.a(this, a0, d0);
    }
}

