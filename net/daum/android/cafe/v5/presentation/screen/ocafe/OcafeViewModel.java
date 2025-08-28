package net.daum.android.cafe.v5.presentation.screen.ocafe;

import Tc.n;
import U7.q;
import cd.e;
import cd.f;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.feature.login.domain.repository.LoginRepositoryKt;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.feature.CheckCreateTableFeature;
import net.daum.android.cafe.v5.domain.feature.TooltipFeature;
import net.daum.android.cafe.v5.domain.feature.c;
import net.daum.android.cafe.v5.domain.feature.s;
import net.daum.android.cafe.v5.domain.model.CheckCreateOtableLimitModel;
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemListModel;
import net.daum.android.cafe.v5.domain.model.OcafeNewRecommendCountModel;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.domain.usecase.b;
import net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.GetShouldShowProfileGuideUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.k;
import net.daum.android.cafe.v5.domain.usecase.home.l;
import net.daum.android.cafe.v5.domain.usecase.home.p;
import net.daum.android.cafe.v5.domain.usecase.post.i;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeMainHomeItemList.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeMainHomeItemList;
import net.daum.android.cafe.v5.presentation.model.OtableCreationLimitPolicy;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 y2\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001yB\u0089\u0001\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0019\u0012\u0006\u0010\u001A\u001A\u00020\u001B\u0012\u0006\u0010\u001C\u001A\u00020\u001D\u0012\u0006\u0010\u001E\u001A\u00020\u001F\u0012\u0006\u0010 \u001A\u00020!\u0012\u0006\u0010\"\u001A\u00020#\u0012\u0006\u0010$\u001A\u00020%\u00A2\u0006\u0004\b&\u0010\'J\u0006\u0010/\u001A\u000200J\u0010\u00101\u001A\u00020,2\b\b\u0002\u00102\u001A\u000203J\b\u00104\u001A\u00020,H\u0002J\b\u00105\u001A\u000200H\u0002J\u0006\u00106\u001A\u00020,J\u0006\u00107\u001A\u00020,J\b\u00108\u001A\u00020,H\u0007J\u0010\u00109\u001A\u00020,2\u0006\u0010:\u001A\u00020;H\u0007J\u000E\u0010<\u001A\u00020,2\u0006\u0010=\u001A\u00020>J\u0006\u0010?\u001A\u000200J\b\u0010@\u001A\u000200H\u0002J\b\u0010A\u001A\u000200H\u0007J\u0006\u0010B\u001A\u000200J\u0006\u0010C\u001A\u00020,J\b\u0010D\u001A\u00020,H\u0002J\b\u0010E\u001A\u000200H\u0002J \u0010F\u001A\u00020,2\u0006\u0010G\u001A\u00020H2\b\b\u0002\u0010I\u001A\u00020JH\u0082@\u00A2\u0006\u0002\u0010KJ\u0010\u0010L\u001A\u00020,2\u0006\u0010M\u001A\u00020NH\u0002J\u0010\u0010O\u001A\u0002002\b\b\u0002\u0010P\u001A\u000203J\f\u0010Q\u001A\u00020\u0002*\u00020\u0002H\u0002J\u0016\u0010R\u001A\u00020,2\u0006\u0010S\u001A\u00020TH\u0082@\u00A2\u0006\u0002\u0010UJ\u0006\u0010V\u001A\u00020,J\u000E\u0010W\u001A\u00020,2\u0006\u0010X\u001A\u00020YJ\u000E\u0010W\u001A\u00020,2\u0006\u0010X\u001A\u00020ZJ\u001C\u0010[\u001A\u00020,2\u0006\u0010\\\u001A\u00020]2\f\u0010^\u001A\b\u0012\u0004\u0012\u00020`0_J\u000E\u0010a\u001A\u0002002\u0006\u0010X\u001A\u00020bJ\u0016\u0010c\u001A\u00020,2\u0006\u0010d\u001A\u00020J2\u0006\u0010e\u001A\u00020fJ\u000E\u0010g\u001A\u000203H\u0082@\u00A2\u0006\u0002\u0010hJ\u000E\u0010i\u001A\u00020,H\u0082@\u00A2\u0006\u0002\u0010hJ\u000E\u0010j\u001A\u00020,2\u0006\u0010k\u001A\u000203J\u0006\u0010l\u001A\u000200J\u0006\u0010m\u001A\u00020,J\u0017\u0010n\u001A\b\u0012\u0004\u0012\u0002030o2\u0006\u0010p\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010q\u001A\u00020r2\u0006\u0010p\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u0010sJ\u0019\u0010t\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010N0o2\u0006\u0010p\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010u\u001A\u00020J2\u0006\u0010p\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u0010sJ \u0010v\u001A\u00020,2\u0006\u0010p\u001A\u00020\u00052\b\u0010w\u001A\u0004\u0018\u00010NH\u0096A\u00A2\u0006\u0002\u0010xR\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001E\u001A\u00020\u001FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010 \u001A\u00020!X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\"\u001A\u00020#X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010$\u001A\u00020%X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010(\u001A\u00020)X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010*\u001A\b\u0012\u0004\u0012\u00020,0+\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.\u00A8\u0006z"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeMainUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeMainUiEvent;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "loginRepository", "Lnet/daum/android/cafe/feature/login/domain/repository/LoginRepository;", "checkCreateTableFeature", "Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature;", "setCreateOtableLimitUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/SetCreateOtableLimitUseCase;", "checkBlockedProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/DefaultCheckBlockedProfileUseCase;", "clearOcafeDataStoreUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/ClearOcafeDataStoreUseCase;", "getOcafeMainHomeItemListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetOcafeMainHomeItemListUseCase;", "loadAdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/ad/LoadAdUseCase;", "getShouldShowProfileGuideUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetShouldShowProfileGuideUseCase;", "setNotShowProfileGuideUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/SetNotShowProfileGuideUseCase;", "setRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;", "getOcafeTopImageUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetOcafeMainHomeTopImageUseCase;", "getNewRecommendCountUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetNewRecommendCountUseCase;", "readUnreadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "cafeDataStore", "Lnet/daum/android/cafe/v5/data/local/CafeDataStore;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "tooltipFeature", "Lnet/daum/android/cafe/v5/domain/feature/TooltipFeature;", "<init>", "(Lnet/daum/android/cafe/feature/login/domain/repository/LoginRepository;Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature;Lnet/daum/android/cafe/v5/domain/usecase/otable/SetCreateOtableLimitUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/DefaultCheckBlockedProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/ClearOcafeDataStoreUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetOcafeMainHomeItemListUseCase;Lnet/daum/android/cafe/v5/domain/usecase/ad/LoadAdUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetShouldShowProfileGuideUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/SetNotShowProfileGuideUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetOcafeMainHomeTopImageUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetNewRecommendCountUseCase;Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/v5/data/local/CafeDataStore;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;Lnet/daum/android/cafe/v5/domain/feature/TooltipFeature;)V", "createTableFeatureFlow", "Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature$FlowConnector;", "showProfileGuideEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getShowProfileGuideEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "clearOcafeDataStore", "Lkotlinx/coroutines/Job;", "setup", "showGuideIfNoProfile", "", "initFeature", "fetchProfile", "requestOpenOcafeDrawer", "requestCreateTable", "openCafeDrawer", "openCreateTable", "otableCreationLimitPolicy", "Lnet/daum/android/cafe/v5/presentation/model/OtableCreationLimitPolicy;", "setCreateTableLimitForThisUser", "limitTypeOfUserModel", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "setCreateProfileLater", "checkShowProfileGuide", "showProfileGuide", "fetchBlockedProfiles", "fetchTopImageAndHomeItemList", "fetchTopImage", "fetchRecommendFeedbackCount", "showRecommendFeedback", "feedback", "Lnet/daum/android/cafe/v5/domain/model/OcafeNewRecommendCountModel;", "duration", "", "(Lnet/daum/android/cafe/v5/domain/model/OcafeNewRecommendCountModel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTopImageFetched", "url", "", "fetchHomeItemList", "updateToken", "showDefaultPageIfListEmpty", "updateFirstTokenAndPostsType", "items", "Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moreHomeItemList", "updatePost", "post", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent$RecommendUpdate;", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent$CommentUpdate;", "loadAd", "nativeAdLoader", "Lcom/kakao/adfit/ads/media/NativeAdLoader;", "placeholderList", "", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/MainHomeItem$NativeAdPlaceholder;", "toggleRecommendPost", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "changeFavoriteState", "tableId", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "needShowFeedbackToast", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seenFeedbackToast", "setBadgeVisible", "isVisible", "showWriteFirstTooltip", "reloadPublicProfile", "contains", "Lkotlinx/coroutines/flow/Flow;", "content", "getPostLastCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "insertReadPost", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable;
    public final i A;
    public final l B;
    public final net.daum.android.cafe.v5.domain.usecase.home.i C;
    public static final C Companion;
    public final d D;
    public final CafeDataStore E;
    public final OcafeUserStatusController F;
    public final TooltipFeature G;
    public final c H;
    public final r I;
    public static final s J;
    public final a r;
    public final CheckCreateTableFeature s;
    public final Kc.l t;
    public final DefaultCheckBlockedProfileUseCase u;
    public final b v;
    public final k w;
    public final Ec.a x;
    public final GetShouldShowProfileGuideUseCase y;
    public final p z;

    static {
        OcafeViewModel.Companion = new C(null);
        OcafeViewModel.$stable = 8;
        OcafeViewModel.J = new s("FIRST_WRITE_FIRST_TOOLTIP_SHOW_TIME", "LAST_WRITE_FIRST_TOOLTIP_SEEN_TIME_PER_DAY");
    }

    public OcafeViewModel(a a0, CheckCreateTableFeature checkCreateTableFeature0, Kc.l l0, DefaultCheckBlockedProfileUseCase defaultCheckBlockedProfileUseCase0, b b0, k k0, Ec.a a1, GetShouldShowProfileGuideUseCase getShouldShowProfileGuideUseCase0, p p0, i i0, l l1, net.daum.android.cafe.v5.domain.usecase.home.i i1, d d0, CafeDataStore cafeDataStore0, OcafeUserStatusController ocafeUserStatusController0, TooltipFeature tooltipFeature0) {
        A.checkNotNullParameter(a0, "loginRepository");
        A.checkNotNullParameter(checkCreateTableFeature0, "checkCreateTableFeature");
        A.checkNotNullParameter(l0, "setCreateOtableLimitUseCase");
        A.checkNotNullParameter(defaultCheckBlockedProfileUseCase0, "checkBlockedProfileUseCase");
        A.checkNotNullParameter(b0, "clearOcafeDataStoreUseCase");
        A.checkNotNullParameter(k0, "getOcafeMainHomeItemListUseCase");
        A.checkNotNullParameter(a1, "loadAdUseCase");
        A.checkNotNullParameter(getShouldShowProfileGuideUseCase0, "getShouldShowProfileGuideUseCase");
        A.checkNotNullParameter(p0, "setNotShowProfileGuideUseCase");
        A.checkNotNullParameter(i0, "setRecommendPostUseCase");
        A.checkNotNullParameter(l1, "getOcafeTopImageUseCase");
        A.checkNotNullParameter(i1, "getNewRecommendCountUseCase");
        A.checkNotNullParameter(d0, "readUnreadDelegate");
        A.checkNotNullParameter(cafeDataStore0, "cafeDataStore");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        A.checkNotNullParameter(tooltipFeature0, "tooltipFeature");
        super(new t(null, null, false, null, null, false, null, false, null, 0, null, 0x7FF, null));
        this.r = a0;
        this.s = checkCreateTableFeature0;
        this.t = l0;
        this.u = defaultCheckBlockedProfileUseCase0;
        this.v = b0;
        this.w = k0;
        this.x = a1;
        this.y = getShouldShowProfileGuideUseCase0;
        this.z = p0;
        this.A = i0;
        this.B = l1;
        this.C = i1;
        this.D = d0;
        this.E = cafeDataStore0;
        this.F = ocafeUserStatusController0;
        this.G = tooltipFeature0;
        this.H = (c)checkCreateTableFeature0.connectFlow(this);
        this.I = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        kotlinx.coroutines.l.launch$default(this.getScope(), null, null, new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        v v0 = new v(OcafeViewModel.this, 1);
                        this.label = 1;
                        return LoginRepositoryKt.observeState(OcafeViewModel.access$getLoginRepository$p(OcafeViewModel.this), v0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final L invokeSuspend$lambda$0(OcafeViewModel ocafeViewModel0) {
                ocafeViewModel0.setup(true);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public static final CafeDataStore access$getCafeDataStore$p(OcafeViewModel ocafeViewModel0) {
        return ocafeViewModel0.E;
    }

    public static final net.daum.android.cafe.v5.domain.usecase.home.i access$getGetNewRecommendCountUseCase$p(OcafeViewModel ocafeViewModel0) {
        return ocafeViewModel0.C;
    }

    public static final GetShouldShowProfileGuideUseCase access$getGetShouldShowProfileGuideUseCase$p(OcafeViewModel ocafeViewModel0) {
        return ocafeViewModel0.y;
    }

    public static final a access$getLoginRepository$p(OcafeViewModel ocafeViewModel0) {
        return ocafeViewModel0.r;
    }

    public static final OcafeUserStatusController access$getOcafeUserStatusController$p(OcafeViewModel ocafeViewModel0) {
        return ocafeViewModel0.F;
    }

    public static final Object access$needShowFeedbackToast(OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
        long v2;
        OcafeViewModel.needShowFeedbackToast.1 ocafeViewModel$needShowFeedbackToast$10;
        ocafeViewModel0.getClass();
        if(d0 instanceof OcafeViewModel.needShowFeedbackToast.1) {
            ocafeViewModel$needShowFeedbackToast$10 = (OcafeViewModel.needShowFeedbackToast.1)d0;
            int v = ocafeViewModel$needShowFeedbackToast$10.label;
            if((v & 0x80000000) == 0) {
                ocafeViewModel$needShowFeedbackToast$10 = new OcafeViewModel.needShowFeedbackToast.1(ocafeViewModel0, d0);
            }
            else {
                ocafeViewModel$needShowFeedbackToast$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeViewModel$needShowFeedbackToast$10 = new OcafeViewModel.needShowFeedbackToast.1(ocafeViewModel0, d0);
        }
        Object object0 = ocafeViewModel$needShowFeedbackToast$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(ocafeViewModel$needShowFeedbackToast$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                long v1 = System.currentTimeMillis();
                h h0 = ocafeViewModel0.E.getOcafeLatestFeedbackSeenTime();
                ocafeViewModel$needShowFeedbackToast$10.J$0 = v1;
                ocafeViewModel$needShowFeedbackToast$10.label = 1;
                object0 = j.first(h0, ocafeViewModel$needShowFeedbackToast$10);
                if(object0 != object1) {
                    v2 = v1;
                    break;
                }
                return object1;
            }
            case 1: {
                v2 = ocafeViewModel$needShowFeedbackToast$10.J$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(v2 - ((Number)object0).longValue() <= ((long)K.ONE_DAY_MILLIS)) {
            z = false;
        }
        return O7.a.boxBoolean(z);
    }

    public static final void access$onTopImageFetched(OcafeViewModel ocafeViewModel0, String s) {
        ocafeViewModel0.getClass();
        ocafeViewModel0.setState(new G(s, 4));
    }

    public static final Object access$seenFeedbackToast(OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
        Object object0 = ocafeViewModel0.E.setOcafeLatestFeedbackSeenTime(System.currentTimeMillis(), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final t access$showDefaultPageIfListEmpty(OcafeViewModel ocafeViewModel0, t t0) {
        ocafeViewModel0.getClass();
        return t0.getItems().isEmpty() ? t.copy$default(t0, ((n)t0.getItems().addAll(h0.listOf(new cd.c[]{cd.c.INSTANCE, cd.c.INSTANCE}))), null, false, null, null, false, null, false, null, 0, null, 0x7FE, null) : t0;
    }

    public static final Object access$showRecommendFeedback(OcafeViewModel ocafeViewModel0, OcafeNewRecommendCountModel ocafeNewRecommendCountModel0, long v, kotlin.coroutines.d d0) {
        return ocafeViewModel0.b(ocafeNewRecommendCountModel0, v, d0);
    }

    public static final Object access$updateFirstTokenAndPostsType(OcafeViewModel ocafeViewModel0, OcafeMainHomeItemList ocafeMainHomeItemList0, kotlin.coroutines.d d0) {
        ocafeViewModel0.getClass();
        Object object0 = kotlinx.coroutines.j.withContext(j0.getIO(), new OcafeViewModel.updateFirstTokenAndPostsType.2(ocafeMainHomeItemList0, null), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public final Object b(OcafeNewRecommendCountModel ocafeNewRecommendCountModel0, long v, kotlin.coroutines.d d0) {
        OcafeViewModel.showRecommendFeedback.1 ocafeViewModel$showRecommendFeedback$10;
        if(d0 instanceof OcafeViewModel.showRecommendFeedback.1) {
            ocafeViewModel$showRecommendFeedback$10 = (OcafeViewModel.showRecommendFeedback.1)d0;
            int v1 = ocafeViewModel$showRecommendFeedback$10.label;
            if((v1 & 0x80000000) == 0) {
                ocafeViewModel$showRecommendFeedback$10 = new OcafeViewModel.showRecommendFeedback.1(this, d0);
            }
            else {
                ocafeViewModel$showRecommendFeedback$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            ocafeViewModel$showRecommendFeedback$10 = new OcafeViewModel.showRecommendFeedback.1(this, d0);
        }
        Object object0 = ocafeViewModel$showRecommendFeedback$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeViewModel$showRecommendFeedback$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                this.setState(new G(ocafeNewRecommendCountModel0, 1));
                ocafeViewModel$showRecommendFeedback$10.L$0 = null;
                ocafeViewModel$showRecommendFeedback$10.J$0 = v;
                ocafeViewModel$showRecommendFeedback$10.label = 1;
                if(DelayKt.delay(v, ocafeViewModel$showRecommendFeedback$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                OcafeNewRecommendCountModel ocafeNewRecommendCountModel1 = (OcafeNewRecommendCountModel)ocafeViewModel$showRecommendFeedback$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.setState(new F(3));
        return L.INSTANCE;
    }

    public final void changeFavoriteState(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        this.setState(new net.daum.android.cafe.v5.presentation.screen.ocafe.A(v, favoriteState0, 0));
    }

    public final N0 clearOcafeDataStore() {
        return CafeStateViewModel.launch$default(this, null, new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.clearOcafeDataStore.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.clearOcafeDataStore.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(OcafeViewModel.this.v.invoke(this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OcafeViewModel.this.setEvent(m.INSTANCE);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.D.contains(readUnreadCheckable0);
    }

    public final N0 fetchBlockedProfiles() {
        return CafeStateViewModel.launch$default(this, null, new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchBlockedProfiles.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchBlockedProfiles.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeViewModel.this.u.reload(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 fetchHomeItemList(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new U7.p(z, null) {
            final boolean $updateToken;
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                this.$updateToken = z;
                super(2, d0);
            }

            public static h a(OcafeViewModel ocafeViewModel0, boolean z) {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.invokeSuspend$lambda$0(ocafeViewModel0, z);
            }

            public static n b(t t0) {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.invokeSuspend$lambda$1(t0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1(OcafeViewModel.this, this.$updateToken, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        E e0 = new E(OcafeViewModel.this, this.$updateToken);
                        h h0 = CafeStateStoreFlow.stateValueFlow$default(OcafeViewModel.this, null, e0, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.2 ocafeViewModel$fetchHomeItemList$1$20 = new U7.p(null) {
                            Object L$0;
                            int label;

                            {
                                OcafeViewModel.this = ocafeViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.2(OcafeViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((t)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(t t0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.2)this.create(t0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                t t0 = (t)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                return OcafeViewModel.access$showDefaultPageIfListEmpty(OcafeViewModel.this, t0);
                            }
                        };
                        h h1 = OcafeViewModel.this.mapIfLoading(h0, ocafeViewModel$fetchHomeItemList$1$20);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.3 ocafeViewModel$fetchHomeItemList$1$30 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((t)object0), ((OcafeMainHomeItemList)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(t t0, OcafeMainHomeItemList ocafeMainHomeItemList0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.3 ocafeViewModel$fetchHomeItemList$1$30 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.3(d0);
                                ocafeViewModel$fetchHomeItemList$1$30.L$0 = t0;
                                ocafeViewModel$fetchHomeItemList$1$30.L$1 = ocafeMainHomeItemList0;
                                return ocafeViewModel$fetchHomeItemList$1$30.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                t t0 = (t)this.L$0;
                                OcafeMainHomeItemList ocafeMainHomeItemList0 = (OcafeMainHomeItemList)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                String s = UUID.randomUUID().toString();
                                A.checkNotNullExpressionValue(s, "toString(...)");
                                return t.copy$default(t0, null, s, ocafeMainHomeItemList0.getHasMore(), ocafeMainHomeItemList0.getLastToken(), null, false, null, false, ocafeMainHomeItemList0.getSecondLastToken(), ocafeMainHomeItemList0.getPoolDepth(), null, 0x4F1, null);
                            }
                        };
                        h h2 = OcafeViewModel.this.mapIfSuccess(h1, ocafeViewModel$fetchHomeItemList$1$30);
                        h h3 = OcafeViewModel.this.withState(h2, net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.4.INSTANCE);
                        F f0 = new F(0);
                        this.label = 1;
                        return OcafeViewModel.this.collectAndSetState(h3, PagingLoadType.REFRESH, f0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.1 extends AdaptedFunctionReference implements U7.p {
                    public net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.1(Object object0) {
                        super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;)Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((OcafeMainHomeItemListModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(OcafeMainHomeItemListModel ocafeMainHomeItemListModel0, kotlin.coroutines.d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.invokeSuspend$lambda$0$from(((Companion)this.receiver), ocafeMainHomeItemListModel0, d0);
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel$fetchHomeItemList$1$1$2", f = "OcafeViewModel.kt", i = {0}, l = {0xE3}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.2 extends SuspendLambda implements U7.p {
                    final boolean $updateToken;
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.2(boolean z, OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
                        this.$updateToken = z;
                        OcafeViewModel.this = ocafeViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.2(this.$updateToken, OcafeViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((OcafeMainHomeItemList)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(OcafeMainHomeItemList ocafeMainHomeItemList0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.2)this.create(ocafeMainHomeItemList0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        OcafeMainHomeItemList ocafeMainHomeItemList0 = (OcafeMainHomeItemList)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                if(this.$updateToken) {
                                    this.L$0 = ocafeMainHomeItemList0;
                                    this.label = 1;
                                    if(OcafeViewModel.access$updateFirstTokenAndPostsType(OcafeViewModel.this, ocafeMainHomeItemList0, this) == object1) {
                                        return object1;
                                    }
                                }
                                break;
                            }
                            case 1: {
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        OcafeViewModel ocafeViewModel0 = OcafeViewModel.this;
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object2: ocafeMainHomeItemList0.getItems()) {
                            if(object2 instanceof f) {
                                arrayList0.add(object2);
                            }
                        }
                        ocafeViewModel0.setEvent(new net.daum.android.cafe.v5.presentation.screen.ocafe.p(arrayList0));
                        return L.INSTANCE;
                    }
                }


                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.4 extends FunctionReferenceImpl implements U7.l {
                    public static final net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.4 INSTANCE;

                    static {
                        net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.4.INSTANCE = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.4();
                    }

                    public net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.4() {
                        super(1, t.class, "assignIndexToPost", "assignIndexToPost()V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((t)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(t t0) {
                        A.checkNotNullParameter(t0, "p0");
                        t0.assignIndexToPost();
                    }
                }

            }

            private static final h invokeSuspend$lambda$0(OcafeViewModel ocafeViewModel0, boolean z) {
                return ocafeViewModel0.onSuccess(ocafeViewModel0.mapData(ocafeViewModel0.ignoreCommonError(k.invoke$default(ocafeViewModel0.w, null, null, 0, 7, null)), new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.1(OcafeMainHomeItemList.Companion)), new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchHomeItemList.1.1.2(z, ocafeViewModel0, null));
            }

            private static final Object invokeSuspend$lambda$0$from(Companion ocafeMainHomeItemList$Companion0, OcafeMainHomeItemListModel ocafeMainHomeItemListModel0, kotlin.coroutines.d d0) {
                return ocafeMainHomeItemList$Companion0.from(ocafeMainHomeItemListModel0);
            }

            private static final n invokeSuspend$lambda$1(t t0) {
                return t0.getItems();
            }
        }, 1, null);
    }

    public static N0 fetchHomeItemList$default(OcafeViewModel ocafeViewModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return ocafeViewModel0.fetchHomeItemList(z);
    }

    public final void fetchTopImageAndHomeItemList() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.ignoreCommonError(this.B.invoke()), new OcafeViewModel.fetchTopImage.1(this, null)), null, 1, null);
        this.fetchHomeItemList(false);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.D.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.D.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    public final r getShowProfileGuideEvent() {
        return this.I;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.D.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.D.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final void loadAd(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(list0, "placeholderList");
        if(list0.isEmpty()) {
            return;
        }
        this.launchInScopeWithState(this.mapIfSuccess(this.mapIfError(CafeStateStoreFlow.stateValueFlow$default(this, null, new Tc.d(this, nativeAdLoader0, list0), 1, null), new q(null) {
            final List $placeholderList;
            Object L$0;
            int label;

            {
                this.$placeholderList = list0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((t)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(t t0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.loadAd.2 ocafeViewModel$loadAd$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.loadAd.2(this.$placeholderList, d0);
                ocafeViewModel$loadAd$20.L$0 = t0;
                return ocafeViewModel$loadAd$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                t t0 = (t)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return t.copy$default(t0, ((n)t0.getItems().removeAll(this.$placeholderList)), null, false, null, null, false, null, false, null, 0, null, 0x7FE, null);
            }
        }), new q(null) {
            final List $placeholderList;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$placeholderList = list0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((t)object0), ((List)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(t t0, List list0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.loadAd.3 ocafeViewModel$loadAd$30 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.loadAd.3(this.$placeholderList, d0);
                ocafeViewModel$loadAd$30.L$0 = t0;
                ocafeViewModel$loadAd$30.L$1 = list0;
                return ocafeViewModel$loadAd$30.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                t t0 = (t)this.L$0;
                List list0 = (List)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                n n0 = t0.getItems();
                List list1 = this.$placeholderList;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object1: list0) {
                    arrayList0.add(new e(((NativeAdBinder)object1), System.nanoTime()));
                }
                Iterator iterator1 = list1.iterator();
                Iterator iterator2 = arrayList0.iterator();
                ArrayList arrayList1 = new ArrayList(Math.min(i0.collectionSizeOrDefault(list1, 10), i0.collectionSizeOrDefault(arrayList0, 10)));
                while(iterator1.hasNext() && iterator2.hasNext()) {
                    Object object2 = iterator1.next();
                    Object object3 = iterator2.next();
                    Integer integer0 = B.indexOfOrNull(n0.getItems(), ((f)object2));
                    arrayList1.add((integer0 == null ? null : ((cd.l)n0.getItems().set(integer0.intValue(), ((e)object3)))));
                }
                n0.removeAll(list1);
                return t.copy$default(t0, n0, null, false, null, null, false, null, false, null, 0, null, 0x7FE, null);
            }
        }));
    }

    public final void moreHomeItemList() {
        CafeStateViewModel.launchWithState$default(this, null, new q(null) {
            Object L$0;
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(3, d0);
            }

            public static h a(OcafeViewModel ocafeViewModel0, t t0) {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.invokeSuspend$lambda$0(ocafeViewModel0, t0);
            }

            public static n b(t t0) {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.invokeSuspend$lambda$1(t0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((t)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, t t0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1 ocafeViewModel$moreHomeItemList$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1(OcafeViewModel.this, d0);
                ocafeViewModel$moreHomeItemList$10.L$0 = t0;
                return ocafeViewModel$moreHomeItemList$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                t t0 = (t)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(t0.getHasMore() && t0.getLastToken() != null) {
                            H h0 = new H(0, OcafeViewModel.this, t0);
                            h h1 = CafeStateStoreFlow.stateValueFlow$default(OcafeViewModel.this, null, h0, 1, null);
                            net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.2 ocafeViewModel$moreHomeItemList$1$20 = new q() {
                                Object L$0;
                                Object L$1;
                                int label;

                                {
                                    super(3, d0);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    return this.invoke(((t)object0), ((OcafeMainHomeItemList)object1), ((kotlin.coroutines.d)object2));
                                }

                                public final Object invoke(t t0, OcafeMainHomeItemList ocafeMainHomeItemList0, kotlin.coroutines.d d0) {
                                    net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.2 ocafeViewModel$moreHomeItemList$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.2(d0);
                                    ocafeViewModel$moreHomeItemList$1$20.L$0 = t0;
                                    ocafeViewModel$moreHomeItemList$1$20.L$1 = ocafeMainHomeItemList0;
                                    return ocafeViewModel$moreHomeItemList$1$20.invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    t t0 = (t)this.L$0;
                                    OcafeMainHomeItemList ocafeMainHomeItemList0 = (OcafeMainHomeItemList)this.L$1;
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    kotlin.r.throwOnFailure(object0);
                                    return t.copy$default(t0, null, null, ocafeMainHomeItemList0.getHasMore(), ocafeMainHomeItemList0.getLastToken(), null, false, null, false, ocafeMainHomeItemList0.getSecondLastToken(), ocafeMainHomeItemList0.getPoolDepth(), null, 0x4F3, null);
                                }
                            };
                            h h2 = OcafeViewModel.this.mapIfSuccess(h1, ocafeViewModel$moreHomeItemList$1$20);
                            h h3 = OcafeViewModel.this.withState(h2, net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.3.INSTANCE);
                            F f0 = new F(1);
                            this.L$0 = null;
                            this.label = 1;
                            return OcafeViewModel.this.collectAndSetState(h3, PagingLoadType.PAGE, f0, this) == object1 ? object1 : L.INSTANCE;
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.1.1 extends AdaptedFunctionReference implements U7.p {
                    public net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.1.1(Object object0) {
                        super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;)Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((OcafeMainHomeItemListModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(OcafeMainHomeItemListModel ocafeMainHomeItemListModel0, kotlin.coroutines.d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.invokeSuspend$lambda$0$from(((Companion)this.receiver), ocafeMainHomeItemListModel0, d0);
                    }
                }


                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.3 extends FunctionReferenceImpl implements U7.l {
                    public static final net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.3 INSTANCE;

                    static {
                        net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.3.INSTANCE = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.3();
                    }

                    public net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.3() {
                        super(1, t.class, "assignIndexToPost", "assignIndexToPost()V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((t)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(t t0) {
                        A.checkNotNullParameter(t0, "p0");
                        t0.assignIndexToPost();
                    }
                }

            }

            private static final h invokeSuspend$lambda$0(OcafeViewModel ocafeViewModel0, t t0) {
                return ocafeViewModel0.mapData(ocafeViewModel0.w.invoke(t0.getLastToken(), t0.getSecondLastToken(), t0.getPoolDepth()), new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.moreHomeItemList.1.1.1(OcafeMainHomeItemList.Companion));
            }

            private static final Object invokeSuspend$lambda$0$from(Companion ocafeMainHomeItemList$Companion0, OcafeMainHomeItemListModel ocafeMainHomeItemListModel0, kotlin.coroutines.d d0) {
                return ocafeMainHomeItemList$Companion0.from(ocafeMainHomeItemListModel0);
            }

            private static final n invokeSuspend$lambda$1(t t0) {
                return t0.getItems();
            }
        }, 1, null);
    }

    public final void openCafeDrawer() {
        this.setEvent(net.daum.android.cafe.v5.presentation.screen.ocafe.r.INSTANCE);
    }

    public final void openCreateTable(OtableCreationLimitPolicy otableCreationLimitPolicy0) {
        A.checkNotNullParameter(otableCreationLimitPolicy0, "otableCreationLimitPolicy");
        this.setEvent(new net.daum.android.cafe.v5.presentation.screen.ocafe.q(otableCreationLimitPolicy0));
    }

    public final void reloadPublicProfile() {
        T.requestPublicProfile$default(this.F, null, 1, null);
    }

    public final void requestCreateTable() {
        z z0 = new z(this, 0);
        T.checkPublicProfile$default(this.F, null, z0, 1, null);

        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel$requestCreateTable$1$1", f = "OcafeViewModel.kt", i = {}, l = {0x7F}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.requestCreateTable.1.1 extends SuspendLambda implements U7.p {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.requestCreateTable.1.1(OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.requestCreateTable.1.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.requestCreateTable.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeViewModel.this.s.checkLimitPolicy(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }

    }

    public final void requestOpenOcafeDrawer() {
        z z0 = new z(this, 1);
        T.checkPublicProfile$default(this.F, null, z0, 1, null);
    }

    public final void setBadgeVisible(boolean z) {
        this.setState(new androidx.room.support.f(z, 4));
    }

    public final N0 setCreateProfileLater() {
        return CafeStateViewModel.launch$default(this, null, new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.setCreateProfileLater.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.setCreateProfileLater.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeViewModel.this.z.invoke(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void setCreateTableLimitForThisUser(LimitTypeOfUserModel limitTypeOfUserModel0) {
        A.checkNotNullParameter(limitTypeOfUserModel0, "limitTypeOfUserModel");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.t.invoke(limitTypeOfUserModel0), new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.setCreateTableLimitForThisUser.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CheckCreateOtableLimitModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(CheckCreateOtableLimitModel checkCreateOtableLimitModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.setCreateTableLimitForThisUser.1)this.create(checkCreateOtableLimitModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OcafeViewModel.this.setEvent(net.daum.android.cafe.v5.presentation.screen.ocafe.n.INSTANCE);
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public final void setup(boolean z) {
        OcafeViewModel.initFeature.1 ocafeViewModel$initFeature$10 = new OcafeViewModel.initFeature.1(this, null);
        j.launchIn(j.onEach(this.H.getReadyToCreateTableEvent(), ocafeViewModel$initFeature$10), this.getScope());
        net.daum.android.cafe.v5.presentation.screen.ocafe.B b0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.B(this, z);
        this.F.requestPublicProfile(b0);
        CafeStateViewModel.launch$default(this, null, new OcafeViewModel.fetchProfile.1(this, null), 1, null);
        this.fetchBlockedProfiles();
        OcafeViewModel.fetchHomeItemList$default(this, false, 1, null);
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.ignoreCommonError(this.B.invoke()), new OcafeViewModel.fetchTopImage.1(this, null)), null, 1, null);
        CafeStateViewModel.launch$default(this, null, new OcafeViewModel.fetchRecommendFeedbackCount.1(this, null), 1, null);
    }

    public static void setup$default(OcafeViewModel ocafeViewModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        ocafeViewModel0.setup(z);
    }

    public final N0 showProfileGuide() {
        return CafeStateViewModel.launch$default(this, null, new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.showProfileGuide.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.showProfileGuide.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeViewModel.this.emit(OcafeViewModel.this.getShowProfileGuideEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 showWriteFirstTooltip() {
        return CafeStateViewModel.launch$default(this, null, new U7.p(null) {
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                super(2, d0);
            }

            public static t a(t t0) {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.showWriteFirstTooltip.1.invokeSuspend$lambda$0(t0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.showWriteFirstTooltip.1(OcafeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.showWriteFirstTooltip.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                F f0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = OcafeViewModel.this.G.isShowTooltipFlow(OcafeViewModel.J, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_9;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                    label_9:
                        if(((Boolean)object0).booleanValue()) {
                            this.label = 2;
                            if(OcafeViewModel.this.G.setFirstTooltipShownToday(OcafeViewModel.J, this) == object1) {
                                return object1;
                            }
                            f0 = new F(2);
                            OcafeViewModel.this.setState(f0);
                            return L.INSTANCE;
                        }
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        f0 = new F(2);
                        OcafeViewModel.this.setState(f0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }

            private static final t invokeSuspend$lambda$0(t t0) {
                return t.copy$default(t0, null, null, false, null, null, false, null, true, null, 0, null, 0x77F, null);
            }
        }, 1, null);
    }

    public final N0 toggleRecommendPost(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        return CafeStateViewModel.launch$default(this, null, new U7.p(latestPost0, null) {
            final LatestPost $post;
            int label;

            {
                OcafeViewModel.this = ocafeViewModel0;
                this.$post = latestPost0;
                super(2, d0);
            }

            public static h a(OcafeViewModel ocafeViewModel0, LatestPost latestPost0) {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.toggleRecommendPost.1.invokeSuspend$lambda$0(ocafeViewModel0, latestPost0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.toggleRecommendPost.1(OcafeViewModel.this, this.$post, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.toggleRecommendPost.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        H h0 = new H(1, OcafeViewModel.this, this.$post);
                        h h1 = CafeStateStoreFlow.stateValueFlow$default(OcafeViewModel.this, null, h0, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.toggleRecommendPost.1.2 ocafeViewModel$toggleRecommendPost$1$20 = new q(null) {
                            final LatestPost $post;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$post = latestPost0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((t)object0), ((OtablePostRecommendResultModel)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(t t0, OtablePostRecommendResultModel otablePostRecommendResultModel0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.toggleRecommendPost.1.2 ocafeViewModel$toggleRecommendPost$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.toggleRecommendPost.1.2(this.$post, d0);
                                ocafeViewModel$toggleRecommendPost$1$20.L$0 = t0;
                                ocafeViewModel$toggleRecommendPost$1$20.L$1 = otablePostRecommendResultModel0;
                                return ocafeViewModel$toggleRecommendPost$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                t t0 = (t)this.L$0;
                                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                n n0 = t0.getItems();
                                return t.copy$default(t0, ((n)n0.update(new I(n0, this.$post, otablePostRecommendResultModel0, this.$post))), null, false, null, null, false, null, false, null, 0, null, 0x7FE, null);
                            }
                        };
                        h h2 = OcafeViewModel.this.mapIfSuccess(h1, ocafeViewModel$toggleRecommendPost$1$20);
                        this.label = 1;
                        return OcafeViewModel.this.collectAndSetState(h2, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final h invokeSuspend$lambda$0(OcafeViewModel ocafeViewModel0, LatestPost latestPost0) {
                return ocafeViewModel0.A.invoke(latestPost0.getTableId(), latestPost0.getPostId(), !latestPost0.getDidIRecommend());
            }
        }, 1, null);
    }

    public final void updatePost(Mc.e e0) {
        A.checkNotNullParameter(e0, "post");
        this.setState(new G(e0, 3));
    }

    public final void updatePost(Mc.f f0) {
        A.checkNotNullParameter(f0, "post");
        this.setState(new G(f0, 2));
    }
}

