package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Z7.B;
import cc.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.e0;
import net.daum.android.cafe.v5.domain.usecase.home.m;
import net.daum.android.cafe.v5.domain.usecase.home.n;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010\u0011\u001A\u00020\u0012J\u0006\u0010\u0013\u001A\u00020\u0014J\b\u0010\u0015\u001A\u00020\u0012H\u0002J\b\u0010\u0016\u001A\u00020\u0014H\u0002J*\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\u001A\u001A\u000E\u0012\u0004\u0012\u00020\u001C\u0012\u0004\u0012\u00020\u00190\u001B2\u0006\u0010\u001D\u001A\u00020\u001EH\u0002J\u000E\u0010\u001F\u001A\u00020\u00142\u0006\u0010 \u001A\u00020!R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/OcafeTableRankingViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/TableRankingUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/contents/TableRankingUiEvent;", "getLoginStateUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;", "getRankedOtablesFirstPageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetRankedOtablesFirstPageUseCase;", "getRankedOtablesMorePageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetRankedOtablesMorePageUseCase;", "<init>", "(Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetRankedOtablesFirstPageUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetRankedOtablesMorePageUseCase;)V", "loginStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lnet/daum/android/cafe/feature/login/domain/model/CafeLoginState;", "getLoginStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "Lkotlinx/coroutines/Job;", "loadMore", "", "fetchRankingInfoAndFirstPage", "fetchMorePage", "getNextPagingRankingInfoList", "", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "allRankings", "", "", "startIndex", "", "changeFavoriteState", "tableFavoriteStateInfo", "Lnet/daum/android/cafe/v5/presentation/screen/otable/TableFavoriteStateInfo;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class s extends CafeStateViewModel {
    public static final int $stable = 8;
    public final m r;
    public final n s;
    public final e0 t;

    public s(d d0, m m0, n n0) {
        A.checkNotNullParameter(d0, "getLoginStateUseCase");
        A.checkNotNullParameter(m0, "getRankedOtablesFirstPageUseCase");
        A.checkNotNullParameter(n0, "getRankedOtablesMorePageUseCase");
        super(new x(null, null, 0, 7, null));
        this.r = m0;
        this.s = n0;
        this.t = d0.invoke();
    }

    public static final m access$getGetRankedOtablesFirstPageUseCase$p(s s0) {
        return s0.r;
    }

    public static final n access$getGetRankedOtablesMorePageUseCase$p(s s0) {
        return s0.s;
    }

    public static final List access$getNextPagingRankingInfoList(s s0, Map map0, int v) {
        s0.getClass();
        return v < map0.size() ? s0.toList(map0.values()).subList(v, B.coerceAtMost(v + 20, map0.size())) : h0.emptyList();
    }

    public final void changeFavoriteState(TableFavoriteStateInfo tableFavoriteStateInfo0) {
        A.checkNotNullParameter(tableFavoriteStateInfo0, "tableFavoriteStateInfo");
        this.setState(new f(tableFavoriteStateInfo0, 1));
    }

    public final e0 getLoginStateFlow() {
        return this.t;
    }

    public final void loadMore() {
        CafeStateViewModel.launchWithState$default(this, null, new OcafeTableRankingViewModel.fetchMorePage.1(this, null), 1, null);
    }

    public final N0 refresh() {
        return CafeStateViewModel.launch$default(this, null, new OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1(this, null), 1, null);
    }
}

