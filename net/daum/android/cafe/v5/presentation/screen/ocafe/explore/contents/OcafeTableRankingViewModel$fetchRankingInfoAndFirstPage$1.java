package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import O7.d;
import Tc.n;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.domain.model.OtableRankingResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.OtableExploreRankings;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1", f = "OcafeTableRankingViewModel.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"allTableRankings"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1(s s0, kotlin.coroutines.d d0) {
        s.this = s0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1(s.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                k k0 = new k(s.this, linkedHashMap0, 1);
                h h0 = CafeStateStoreFlow.stateValueFlow$default(s.this, null, k0, 1, null);
                net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.2 ocafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$20 = new q(null) {
                    final Map $allTableRankings;
                    Object L$0;
                    int label;

                    {
                        this.$allTableRankings = map0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((x)object0), ((OtableExploreRankings)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(x x0, OtableExploreRankings otableExploreRankings0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.2 ocafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.2(this.$allTableRankings, d0);
                        ocafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$20.L$0 = x0;
                        return ocafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        x x0 = (x)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return x.copy$default(x0, this.$allTableRankings, null, 20, 2, null);
                    }
                };
                h h1 = s.this.mapIfSuccess(h0, ocafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$20);
                j j0 = new j(3);
                this.L$0 = null;
                this.label = 1;
                return s.this.collectAndSetState(h1, PagingLoadType.REFRESH, j0, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                Map map0 = (Map)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }

        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$1$1", f = "OcafeTableRankingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.1 extends SuspendLambda implements p {
            final Map $allTableRankings;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.1(Map map0, kotlin.coroutines.d d0) {
                this.$allTableRankings = map0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.1(this.$allTableRankings, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableRankingResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableRankingResultModel otableRankingResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.1)this.create(otableRankingResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableRankingResultModel otableRankingResultModel0 = (OtableRankingResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Map map0 = this.$allTableRankings;
                List list0 = otableRankingResultModel0.getRankingInfos();
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(list0, 10, 16));
                for(Object object1: list0) {
                    linkedHashMap0.put(O7.a.boxLong(((OtableRankingInfoModel)object1).getTableId()), object1);
                }
                map0.putAll(linkedHashMap0);
                return L.INSTANCE;
            }
        }


        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel$fetchRankingInfoAndFirstPage$1$1$2", f = "OcafeTableRankingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankings;", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.2 extends SuspendLambda implements p {
            final Map $allTableRankings;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.2(Map map0, kotlin.coroutines.d d0) {
                this.$allTableRankings = map0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.2(this.$allTableRankings, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableRankingResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableRankingResultModel otableRankingResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.2)this.create(otableRankingResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableRankingResultModel otableRankingResultModel0 = (OtableRankingResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return OtableExploreRankings.Companion.from(0, otableRankingResultModel0, this.$allTableRankings);
            }
        }

    }

    private static final h invokeSuspend$lambda$0(s s0, Map map0) {
        return s0.mapData(s0.onSuccess(s0.ignoreCommonError(s.access$getGetRankedOtablesFirstPageUseCase$p(s0).invoke()), new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.1(map0, null)), new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.1.2(map0, null));
    }

    private static final n invokeSuspend$lambda$1(x x0) {
        return x0.getPagingItems();
    }
}

