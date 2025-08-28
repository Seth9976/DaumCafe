package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import O7.d;
import Tc.n;
import U7.p;
import U7.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OtableCategoryTablesResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItems;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1", f = "OcafeTableCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1 extends SuspendLambda implements p {
    int label;

    public OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1(l l0, kotlin.coroutines.d d0) {
        l.this = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1(l.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        ArrayList arrayList0 = new ArrayList();
        k k0 = new k(l.this, arrayList0, 0);
        h h0 = CafeStateStoreFlow.stateValueFlow$default(l.this, null, k0, 1, null);
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.2 ocafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$20 = new q(null) {
            final List $allTableIds;
            Object L$0;
            int label;

            {
                this.$allTableIds = list0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((OtableExploreItems)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(w w0, OtableExploreItems otableExploreItems0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.2 ocafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.2(this.$allTableIds, d0);
                ocafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$20.L$0 = w0;
                return ocafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                w w0 = (w)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return w.copy$default(w0, this.$allTableIds, null, 20, 2, null);
            }
        };
        h h1 = l.this.mapIfSuccess(h0, ocafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$20);
        j j0 = new j(1);
        l.this.launchInScopeWithState(h1, PagingLoadType.REFRESH, j0);
        return L.INSTANCE;

        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$1$1", f = "OcafeTableCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableCategoryTablesResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.1 extends SuspendLambda implements p {
            final List $allTableIds;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.1(List list0, kotlin.coroutines.d d0) {
                this.$allTableIds = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.1(this.$allTableIds, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableCategoryTablesResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableCategoryTablesResultModel otableCategoryTablesResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.1)this.create(otableCategoryTablesResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableCategoryTablesResultModel otableCategoryTablesResultModel0 = (OtableCategoryTablesResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                this.$allTableIds.addAll(otableCategoryTablesResultModel0.getTableIdOrders());
                return L.INSTANCE;
            }
        }


        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel$fetchTableIdsAndFirstPage$1$1$2", f = "OcafeTableCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItems;", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableCategoryTablesResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.2 extends SuspendLambda implements p {
            final List $allTableIds;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.2(List list0, kotlin.coroutines.d d0) {
                this.$allTableIds = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.2(this.$allTableIds, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableCategoryTablesResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableCategoryTablesResultModel otableCategoryTablesResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.2)this.create(otableCategoryTablesResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableCategoryTablesResultModel otableCategoryTablesResultModel0 = (OtableCategoryTablesResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return OtableExploreItems.Companion.from(0, otableCategoryTablesResultModel0, this.$allTableIds);
            }
        }

    }

    private static final h invokeSuspend$lambda$0(l l0, List list0) {
        return l0.mapData(l0.onSuccess(l0.ignoreCommonError(l.access$getGetCategoryOtablesFirstPageUseCase$p(l0).invoke(l.access$getCategoryId$p(l0))), new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.1(list0, null)), new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.1.2(list0, null));
    }

    private static final n invokeSuspend$lambda$1(w w0) {
        return w0.getPagingItems();
    }
}

