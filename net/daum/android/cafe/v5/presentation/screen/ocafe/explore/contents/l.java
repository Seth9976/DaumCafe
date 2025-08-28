package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Z7.B;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.e0;
import net.daum.android.cafe.v5.domain.usecase.home.c;
import net.daum.android.cafe.v5.domain.usecase.home.d;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B+\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\b\u0001\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0013\u001A\u00020\u0014J\u0006\u0010\u0015\u001A\u00020\u0016J\b\u0010\u0017\u001A\u00020\u0014H\u0002J\b\u0010\u0018\u001A\u00020\u0016H\u0002J$\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u001B0\u001A2\f\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001B0\u001A2\u0006\u0010\u001D\u001A\u00020\u000BH\u0002J\u000E\u0010\u001E\u001A\u00020\u00162\u0006\u0010\u001F\u001A\u00020 R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/OcafeTableCategoryViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/TableCategoryUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/TableCategoryUiEvent;", "getLoginStateUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;", "getCategoryOtablesFirstPageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetCategoryOtablesFirstPageUseCase;", "getCategoryOtablesMorePageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetCategoryOtablesMorePageUseCase;", "categoryId", "", "<init>", "(Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetCategoryOtablesFirstPageUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetCategoryOtablesMorePageUseCase;I)V", "loginStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lnet/daum/android/cafe/feature/login/domain/model/CafeLoginState;", "getLoginStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "Lkotlinx/coroutines/Job;", "loadMore", "", "fetchTableIdsAndFirstPage", "fetchMorePage", "getNextPagingTableIds", "", "", "allTableIds", "startIndex", "changeFavoriteState", "tableFavoriteStateInfo", "Lnet/daum/android/cafe/v5/presentation/screen/otable/TableFavoriteStateInfo;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class l extends CafeStateViewModel {
    public static final int $stable = 8;
    public final c r;
    public final d s;
    public final int t;
    public final e0 u;

    public l(cc.d d0, c c0, d d1, int v) {
        A.checkNotNullParameter(d0, "getLoginStateUseCase");
        A.checkNotNullParameter(c0, "getCategoryOtablesFirstPageUseCase");
        A.checkNotNullParameter(d1, "getCategoryOtablesMorePageUseCase");
        super(new w(null, null, 0, 7, null));
        this.r = c0;
        this.s = d1;
        this.t = v;
        this.u = d0.invoke();
    }

    public static final int access$getCategoryId$p(l l0) {
        return l0.t;
    }

    public static final c access$getGetCategoryOtablesFirstPageUseCase$p(l l0) {
        return l0.r;
    }

    public static final d access$getGetCategoryOtablesMorePageUseCase$p(l l0) {
        return l0.s;
    }

    public static final List access$getNextPagingTableIds(l l0, List list0, int v) {
        l0.getClass();
        return v < list0.size() ? list0.subList(v, B.coerceAtMost(v + 20, list0.size())) : h0.emptyList();
    }

    public final void changeFavoriteState(TableFavoriteStateInfo tableFavoriteStateInfo0) {
        A.checkNotNullParameter(tableFavoriteStateInfo0, "tableFavoriteStateInfo");
        this.setState(new f(tableFavoriteStateInfo0, 0));
    }

    public final e0 getLoginStateFlow() {
        return this.u;
    }

    public final void loadMore() {
        CafeStateViewModel.launchWithState$default(this, null, new OcafeTableCategoryViewModel.fetchMorePage.1(this, null), 1, null);
    }

    public final N0 refresh() {
        return CafeStateViewModel.launch$default(this, null, new OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1(this, null), 1, null);
    }
}

