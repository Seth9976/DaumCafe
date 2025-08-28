package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import O7.d;
import Tc.n;
import U7.p;
import U7.q;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OtableCategoryTablesResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItems;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel$fetchMorePage$1", f = "OcafeTableCategoryViewModel.kt", i = {0, 0}, l = {76}, m = "invokeSuspend", n = {"curState", "nextPageIds"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "curState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/TableCategoryUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeTableCategoryViewModel.fetchMorePage.1 extends SuspendLambda implements q {
    Object L$0;
    Object L$1;
    int label;

    public OcafeTableCategoryViewModel.fetchMorePage.1(l l0, kotlin.coroutines.d d0) {
        l.this = l0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((w)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, w w0, kotlin.coroutines.d d0) {
        OcafeTableCategoryViewModel.fetchMorePage.1 ocafeTableCategoryViewModel$fetchMorePage$10 = new OcafeTableCategoryViewModel.fetchMorePage.1(l.this, d0);
        ocafeTableCategoryViewModel$fetchMorePage$10.L$0 = w0;
        return ocafeTableCategoryViewModel$fetchMorePage$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        w w0 = (w)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = l.access$getNextPagingTableIds(l.this, w0.getAllTableIds(), w0.getPagingStartIndex());
                if(list0.isEmpty()) {
                    return L.INSTANCE;
                }
                i i0 = new i(l.this, list0, w0, 0);
                h h0 = CafeStateStoreFlow.stateValueFlow$default(l.this, null, i0, 1, null);
                net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.2 ocafeTableCategoryViewModel$fetchMorePage$1$20 = new q() {
                    Object L$0;
                    int label;

                    {
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((w)object0), ((OtableExploreItems)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(w w0, OtableExploreItems otableExploreItems0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.2 ocafeTableCategoryViewModel$fetchMorePage$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.2(d0);
                        ocafeTableCategoryViewModel$fetchMorePage$1$20.L$0 = w0;
                        return ocafeTableCategoryViewModel$fetchMorePage$1$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        w w0 = (w)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return w.copy$default(w0, null, null, w0.getPagingStartIndex() + 20, 3, null);
                    }
                };
                h h1 = l.this.mapIfSuccess(h0, ocafeTableCategoryViewModel$fetchMorePage$1$20);
                j j0 = new j(0);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                return l.this.collectAndSetState(h1, PagingLoadType.PAGE, j0, this) == object1 ? object1 : L.INSTANCE;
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

        @d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel$fetchMorePage$1$1$1", f = "OcafeTableCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItems;", "it", "Lnet/daum/android/cafe/v5/domain/model/OtableCategoryTablesResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.1.1 extends SuspendLambda implements p {
            final w $curState;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.1.1(w w0, kotlin.coroutines.d d0) {
                this.$curState = w0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.1.1(this.$curState, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableCategoryTablesResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtableCategoryTablesResultModel otableCategoryTablesResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.1.1)this.create(otableCategoryTablesResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableCategoryTablesResultModel otableCategoryTablesResultModel0 = (OtableCategoryTablesResultModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                int v = this.$curState.itemCount();
                return OtableExploreItems.Companion.from(v, otableCategoryTablesResultModel0, this.$curState.getAllTableIds());
            }
        }

    }

    private static final h invokeSuspend$lambda$0(l l0, List list0, w w0) {
        return l0.mapData(l0.ignoreCommonError(l.access$getGetCategoryOtablesMorePageUseCase$p(l0).invoke(l.access$getCategoryId$p(l0), list0)), new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableCategoryViewModel.fetchMorePage.1.1.1(w0, null));
    }

    private static final n invokeSuspend$lambda$1(w w0) {
        return w0.getPagingItems();
    }
}

