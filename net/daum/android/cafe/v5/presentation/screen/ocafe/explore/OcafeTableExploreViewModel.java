package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.p;
import U7.q;
import androidx.lifecycle.r0;
import androidx.room.support.f;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.feature.CheckCreateTableFeature;
import net.daum.android.cafe.v5.domain.feature.c;
import net.daum.android.cafe.v5.domain.usecase.home.o;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OtableCategoryList.Companion;
import net.daum.android.cafe.v5.presentation.model.OtableCategoryList;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B!\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010\u0016\u001A\u00020\u0017J\u000E\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u001AJ\u0006\u0010\u001B\u001A\u00020\u0017J\u0006\u0010\u001C\u001A\u00020\u0017J\u000E\u0010\u001D\u001A\u00020\u00172\u0006\u0010\u001E\u001A\u00020\u001FJ\u0006\u0010 \u001A\u00020!R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001A\u00020\r¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u001D\u0010\u0010\u001A\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/TableExploreUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/TableExploreUiEvent;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getTableCategoriesUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetTableCategoriesUseCase;", "checkCreateTableFeature", "Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/home/GetTableCategoriesUseCase;Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature;)V", "checkCreateTableFeatureFlow", "Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature$FlowConnector;", "getCheckCreateTableFeatureFlow", "()Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature$FlowConnector;", "defaultCategoryId", "", "getDefaultCategoryId", "()Ljava/lang/Integer;", "defaultCategoryId$delegate", "Lkotlin/Lazy;", "fetchTableCategories", "", "changeFavoriteState", "changedInfo", "Lnet/daum/android/cafe/v5/presentation/screen/otable/TableFavoriteStateInfo;", "scrollTop", "favoriteStateChangeApplied", "onScrolled", "scrolledDown", "", "checkCreateOtableLimit", "Lkotlinx/coroutines/Job;", "Tab", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeTableExploreViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final r0 r;
    public final o s;
    public final CheckCreateTableFeature t;
    public final c u;
    public final l v;

    public OcafeTableExploreViewModel(r0 r00, o o0, CheckCreateTableFeature checkCreateTableFeature0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(o0, "getTableCategoriesUseCase");
        A.checkNotNullParameter(checkCreateTableFeature0, "checkCreateTableFeature");
        super(new C(null, null, null, null, false, 0x1F, null));
        this.r = r00;
        this.s = o0;
        this.t = checkCreateTableFeature0;
        this.u = (c)checkCreateTableFeature0.connectFlow(this);
        this.v = n.lazy(new v(this, 1));
    }

    public static final Object access$fetchTableCategories$lambda$1$from(Companion otableCategoryList$Companion0, List list0, d d0) {
        return otableCategoryList$Companion0.from(list0);
    }

    public static final Integer access$getDefaultCategoryId(OcafeTableExploreViewModel ocafeTableExploreViewModel0) {
        return (Integer)ocafeTableExploreViewModel0.v.getValue();
    }

    public final void changeFavoriteState(TableFavoriteStateInfo tableFavoriteStateInfo0) {
        A.checkNotNullParameter(tableFavoriteStateInfo0, "changedInfo");
        this.setState(new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.n(tableFavoriteStateInfo0, 4));
    }

    public final N0 checkCreateOtableLimit() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OcafeTableExploreViewModel.this = ocafeTableExploreViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.checkCreateOtableLimit.1(OcafeTableExploreViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.checkCreateOtableLimit.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeTableExploreViewModel.this.t.checkLimitPolicy(this) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
    }

    public final void favoriteStateChangeApplied() {
        this.setState(new i(10));
    }

    public final void fetchTableCategories() {
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new v(this, 0), 1, null), new q(null) {
            Object L$0;
            int label;

            {
                OcafeTableExploreViewModel.this = ocafeTableExploreViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((C)object0), ((OtableCategoryList)object1), ((d)object2));
            }

            public final Object invoke(C c0, OtableCategoryList otableCategoryList0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.fetchTableCategories.2 ocafeTableExploreViewModel$fetchTableCategories$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.fetchTableCategories.2(OcafeTableExploreViewModel.this, d0);
                ocafeTableExploreViewModel$fetchTableCategories$20.L$0 = c0;
                return ocafeTableExploreViewModel$fetchTableCategories$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                C c0 = (C)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return C.copy$default(c0, null, OcafeTableExploreViewModel.access$getDefaultCategoryId(OcafeTableExploreViewModel.this), null, null, false, 29, null);
            }
        }), new i(8));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.fetchTableCategories.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel.fetchTableCategories.1.1(Object object0) {
                super(2, object0, Companion.class, "from", "from(Ljava/util/List;)Lnet/daum/android/cafe/v5/presentation/model/OtableCategoryList;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((List)object0), ((d)object1));
            }

            public final Object invoke(List list0, d d0) {
                return OcafeTableExploreViewModel.access$fetchTableCategories$lambda$1$from(((Companion)this.receiver), list0, d0);
            }
        }

    }

    public final c getCheckCreateTableFeatureFlow() {
        return this.u;
    }

    public final void onScrolled(boolean z) {
        this.setState(new f(z, 6));
    }

    public final void scrollTop() {
        this.setState(new i(9));
    }
}

