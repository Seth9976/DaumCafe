package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.OcafeNewRecommendCountModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel$fetchRecommendFeedbackCount$1", f = "OcafeViewModel.kt", i = {}, l = {0xB3, 0xB5}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeViewModel.fetchRecommendFeedbackCount.1 extends SuspendLambda implements p {
    int label;

    public OcafeViewModel.fetchRecommendFeedbackCount.1(OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
        OcafeViewModel.this = ocafeViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeViewModel.fetchRecommendFeedbackCount.1(OcafeViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeViewModel.fetchRecommendFeedbackCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = OcafeViewModel.access$needShowFeedbackToast(OcafeViewModel.this, this);
                if(object0 == object1) {
                    return object1;
                }
                goto label_9;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_9:
                if(!((Boolean)object0).booleanValue()) {
                    return L.INSTANCE;
                }
                h h0 = OcafeViewModel.access$getCafeDataStore$p(OcafeViewModel.this).getOcafeLatestFeedbackSeenTime();
                this.label = 2;
                object0 = j.first(h0, this);
                if(object0 == object1) {
                    return object1;
                }
                goto label_17;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        r.throwOnFailure(object0);
    label_17:
        h h1 = OcafeViewModel.access$getGetNewRecommendCountUseCase$p(OcafeViewModel.this).invoke(((Number)object0).longValue());
        h h2 = OcafeViewModel.this.ignoreCommonError(h1);
        net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchRecommendFeedbackCount.1.1 ocafeViewModel$fetchRecommendFeedbackCount$1$10 = new p(null) {
            Object L$0;
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchRecommendFeedbackCount.1.1(OcafeViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeNewRecommendCountModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OcafeNewRecommendCountModel ocafeNewRecommendCountModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchRecommendFeedbackCount.1.1)this.create(ocafeNewRecommendCountModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeNewRecommendCountModel ocafeNewRecommendCountModel0 = (OcafeNewRecommendCountModel)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = ocafeNewRecommendCountModel0;
                        this.label = 1;
                        if(OcafeViewModel.access$seenFeedbackToast(OcafeViewModel.this, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(ocafeNewRecommendCountModel0.getTotalRecommendCount() > 0) {
                    this.L$0 = null;
                    this.label = 2;
                    if(OcafeViewModel.this.b(ocafeNewRecommendCountModel0, 6000L, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        };
        h h3 = OcafeViewModel.this.onSuccess(h2, ocafeViewModel$fetchRecommendFeedbackCount$1$10);
        CafeStateViewModel.launchInScopeWithState$default(OcafeViewModel.this, h3, null, 1, null);
        return L.INSTANCE;
    }
}

