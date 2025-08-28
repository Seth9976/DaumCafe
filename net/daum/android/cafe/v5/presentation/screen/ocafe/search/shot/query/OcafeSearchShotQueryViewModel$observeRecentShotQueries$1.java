package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query;

import O7.d;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel$observeRecentShotQueries$1", f = "OcafeSearchShotQueryViewModel.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotQueryViewModel.observeRecentShotQueries.1 extends SuspendLambda implements p {
    int label;

    public OcafeSearchShotQueryViewModel.observeRecentShotQueries.1(OcafeSearchShotQueryViewModel ocafeSearchShotQueryViewModel0, kotlin.coroutines.d d0) {
        OcafeSearchShotQueryViewModel.this = ocafeSearchShotQueryViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeSearchShotQueryViewModel.observeRecentShotQueries.1(OcafeSearchShotQueryViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeSearchShotQueryViewModel.observeRecentShotQueries.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = OcafeSearchShotQueryViewModel.access$getGetRecentShotQueriesUseCase$p(OcafeSearchShotQueryViewModel.this).invoke();
                net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.observeRecentShotQueries.1.1 ocafeSearchShotQueryViewModel$observeRecentShotQueries$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        OcafeSearchShotQueryViewModel.this = ocafeSearchShotQueryViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.observeRecentShotQueries.1.1(OcafeSearchShotQueryViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((List)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(List list0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.observeRecentShotQueries.1.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        List list0 = (List)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        b b0 = new b(list0, 0);
                        OcafeSearchShotQueryViewModel.this.setState(b0);
                        return L.INSTANCE;
                    }

                    private static final net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a invokeSuspend$lambda$0(List list0, net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a a0) {
                        return net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a.copy$default(a0, null, list0, 1, null);
                    }
                };
                this.label = 1;
                return j.collectLatest(h0, ocafeSearchShotQueryViewModel$observeRecentShotQueries$1$10, this) == object1 ? object1 : L.INSTANCE;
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
}

