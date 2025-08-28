package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import O7.d;
import U7.p;
import U7.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.domain.model.OtableRankingResultModel;
import net.daum.android.cafe.v5.domain.usecase.home.n;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.OtableExploreRankings;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel$fetchMorePage$1", f = "OcafeTableRankingViewModel.kt", i = {0, 0}, l = {75}, m = "invokeSuspend", n = {"curState", "nextPageRankingInfoList"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "curState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/TableRankingUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeTableRankingViewModel.fetchMorePage.1 extends SuspendLambda implements q {
    Object L$0;
    Object L$1;
    int label;

    public OcafeTableRankingViewModel.fetchMorePage.1(s s0, kotlin.coroutines.d d0) {
        s.this = s0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((x)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, x x0, kotlin.coroutines.d d0) {
        OcafeTableRankingViewModel.fetchMorePage.1 ocafeTableRankingViewModel$fetchMorePage$10 = new OcafeTableRankingViewModel.fetchMorePage.1(s.this, d0);
        ocafeTableRankingViewModel$fetchMorePage$10.L$0 = x0;
        return ocafeTableRankingViewModel$fetchMorePage$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        x x0 = (x)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = s.access$getNextPagingRankingInfoList(s.this, x0.getAllTableRankings(), x0.getPagingStartIndex());
                if(list0.isEmpty()) {
                    return L.INSTANCE;
                }
                i i0 = new i(s.this, list0, x0, 1);
                h h0 = CafeStateStoreFlow.stateValueFlow$default(s.this, null, i0, 1, null);
                net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.2 ocafeTableRankingViewModel$fetchMorePage$1$20 = new q() {
                    Object L$0;
                    int label;

                    {
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((x)object0), ((OtableExploreRankings)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(x x0, OtableExploreRankings otableExploreRankings0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.2 ocafeTableRankingViewModel$fetchMorePage$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.2(d0);
                        ocafeTableRankingViewModel$fetchMorePage$1$20.L$0 = x0;
                        return ocafeTableRankingViewModel$fetchMorePage$1$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        x x0 = (x)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return x.copy$default(x0, null, null, x0.getPagingStartIndex() + 20, 3, null);
                    }
                };
                h h1 = s.this.mapIfSuccess(h0, ocafeTableRankingViewModel$fetchMorePage$1$20);
                j j0 = new j(2);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                return s.this.collectAndSetState(h1, PagingLoadType.PAGE, j0, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                List list1 = (List)this.L$1;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }

        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel$fetchMorePage$1$1$2", f = "OcafeTableRankingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankings;", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.1.2 extends SuspendLambda implements p {
            final x $curState;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.1.2(x x0, kotlin.coroutines.d d0) {
                this.$curState = x0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.1.2(this.$curState, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableRankingResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableRankingResultModel otableRankingResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.1.2)this.create(otableRankingResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableRankingResultModel otableRankingResultModel0 = (OtableRankingResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return OtableExploreRankings.Companion.from(this.$curState.getPagingItems().getItems().size(), otableRankingResultModel0, this.$curState.getAllTableRankings());
            }
        }

    }

    private static final h invokeSuspend$lambda$1(s s0, List list0, x x0) {
        n n0 = s.access$getGetRankedOtablesMorePageUseCase$p(s0);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(((OtableRankingInfoModel)object0).getTableId());
        }
        return s0.mapData(s0.ignoreCommonError(n0.invoke(arrayList0)), new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchMorePage.1.1.2(x0, null));
    }

    private static final Tc.n invokeSuspend$lambda$2(x x0) {
        return x0.getPagingItems();
    }
}

