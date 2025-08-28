package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import Ec.a;
import Mc.f;
import Mc.g;
import Qc.e;
import Tc.n;
import U7.p;
import U7.q;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemsModel;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.domain.usecase.block.GetOcafeProfileBlockedIds;
import net.daum.android.cafe.v5.domain.usecase.block.h;
import net.daum.android.cafe.v5.domain.usecase.post.GetOtableLatestPostsUseCase;
import net.daum.android.cafe.v5.domain.usecase.post.i;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Placeholder;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems.Companion;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u00AA\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001ABS\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\b\b\u0001\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u000E\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u001DJ\u0006\u0010\u001E\u001A\u00020\u001BJ\u001A\u0010\u001F\u001A\u00020 *\u00020 2\f\u0010!\u001A\b\u0012\u0004\u0012\u00020#0\"H\u0002J\u0006\u0010$\u001A\u00020\u001BJ \u0010%\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\'0&2\n\b\u0002\u0010(\u001A\u0004\u0018\u00010)H\u0002J\u000E\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020)J\u0006\u0010-\u001A\u00020+J\u001C\u0010.\u001A\u00020+2\u0006\u0010/\u001A\u0002002\f\u00101\u001A\b\u0012\u0004\u0012\u00020#0\"J\u000E\u00102\u001A\u00020\u001B2\u0006\u00103\u001A\u000204J\u0006\u00105\u001A\u00020\u001BJ\u0017\u00106\u001A\b\u0012\u0004\u0012\u0002070&2\u0006\u00108\u001A\u00020\u0005H\u0096\u0001J\u0016\u00109\u001A\u00020:2\u0006\u00108\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u0010;J\u0019\u0010<\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010)0&2\u0006\u00108\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010=\u001A\u00020\u00172\u0006\u00108\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u0010;J \u0010>\u001A\u00020\u001B2\u0006\u00108\u001A\u00020\u00052\b\u0010?\u001A\u0004\u0018\u00010)H\u0096A\u00A2\u0006\u0002\u0010@R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostUiEvent;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "getOtableLatestPostsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/GetOtableLatestPostsUseCase;", "getOcafeProfileBlockedIds", "Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedIds;", "unblockProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;", "loadAdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/ad/LoadAdUseCase;", "setRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;", "readUnreadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "tableId", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/post/GetOtableLatestPostsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedIds;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/ad/LoadAdUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;J)V", "onPostUpdateEvent", "", "update", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent;", "fetchInit", "mapRecycleAd", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;", "adList", "", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem;", "fetchMoreLatestPosts", "fetchLatestPosts", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "lastToken", "", "requestUnblockProfile", "Lkotlinx/coroutines/Job;", "profileId", "updateProfileBlockedIds", "loadAd", "nativeAdLoader", "Lcom/kakao/adfit/ads/media/NativeAdLoader;", "placeholderList", "toggleRecommendPost", "post", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "setReloadAdEvent", "contains", "", "content", "getPostLastCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "insertReadPost", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableLatestPostViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final GetOtableLatestPostsUseCase r;
    public final GetOcafeProfileBlockedIds s;
    public final h t;
    public final a u;
    public final i v;
    public final d w;
    public final e x;
    public final OcafeUserStatusController y;
    public final long z;

    public OtableLatestPostViewModel(GetOtableLatestPostsUseCase getOtableLatestPostsUseCase0, GetOcafeProfileBlockedIds getOcafeProfileBlockedIds0, h h0, a a0, i i0, d d0, e e0, OcafeUserStatusController ocafeUserStatusController0, long v) {
        A.checkNotNullParameter(getOtableLatestPostsUseCase0, "getOtableLatestPostsUseCase");
        A.checkNotNullParameter(getOcafeProfileBlockedIds0, "getOcafeProfileBlockedIds");
        A.checkNotNullParameter(h0, "unblockProfileUseCase");
        A.checkNotNullParameter(a0, "loadAdUseCase");
        A.checkNotNullParameter(i0, "setRecommendPostUseCase");
        A.checkNotNullParameter(d0, "readUnreadDelegate");
        A.checkNotNullParameter(e0, "postUpdateEventBus");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super(new G(null, null, null, 7, null));
        this.r = getOtableLatestPostsUseCase0;
        this.s = getOcafeProfileBlockedIds0;
        this.t = h0;
        this.u = a0;
        this.v = i0;
        this.w = d0;
        this.x = e0;
        this.y = ocafeUserStatusController0;
        this.z = v;
    }

    public static final kotlinx.coroutines.flow.h access$fetchLatestPosts(OtableLatestPostViewModel otableLatestPostViewModel0, String s) {
        return otableLatestPostViewModel0.mapData(otableLatestPostViewModel0.r.invoke(otableLatestPostViewModel0.z, s), new OtableLatestPostViewModel.fetchLatestPosts.1(LatestPostItems.Companion));
    }

    public static final Object access$fetchLatestPosts$from(Companion latestPostItems$Companion0, LatestPostItemsModel latestPostItemsModel0, kotlin.coroutines.d d0) {
        return b.from$default(latestPostItems$Companion0, latestPostItemsModel0, null, 2, null);
    }

    public static final LatestPostItems access$mapRecycleAd(OtableLatestPostViewModel otableLatestPostViewModel0, LatestPostItems latestPostItems0, List list0) {
        otableLatestPostViewModel0.getClass();
        Iterable iterable0 = latestPostItems0.getPostList();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        int v = 0;
        for(Object object0: iterable0) {
            LatestPostItem latestPostItem0 = (LatestPostItem)object0;
            if(latestPostItem0 instanceof Placeholder) {
                AdItem latestPostItem$AdItem0 = (AdItem)s0.getOrNull(list0, v % list0.size());
                latestPostItem0 = latestPostItem$AdItem0 == null ? ((AdItem)latestPostItem0) : latestPostItem$AdItem0;
                ++v;
            }
            arrayList0.add(latestPostItem0);
        }
        return LatestPostItems.copy$default(latestPostItems0, false, null, arrayList0, 3, null);
    }

    public static final Object access$toggleRecommendPost$lambda$4$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, kotlin.coroutines.d d0) {
        return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.w.contains(readUnreadCheckable0);
    }

    public final void fetchInit() {
        CafeStateViewModel.launchWithState$default(this, null, new q(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                super(3, d0);
            }

            public static kotlinx.coroutines.flow.h a(OtableLatestPostViewModel otableLatestPostViewModel0, SnapshotStateList snapshotStateList0) {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.invokeSuspend$lambda$0(otableLatestPostViewModel0, snapshotStateList0);
            }

            public static n b(G g0) {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.invokeSuspend$lambda$1(g0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((G)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, G g0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1 otableLatestPostViewModel$fetchInit$10 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1(OtableLatestPostViewModel.this, d0);
                otableLatestPostViewModel$fetchInit$10.L$0 = g0;
                return otableLatestPostViewModel$fetchInit$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                G g0 = (G)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        H h0 = new H(1, OtableLatestPostViewModel.this, g0.getPosts().getItems());
                        kotlinx.coroutines.flow.h h1 = CafeStateStoreFlow.stateValueFlow$default(OtableLatestPostViewModel.this, null, h0, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.2 otableLatestPostViewModel$fetchInit$1$20 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((G)object0), ((LatestPostItems)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(G g0, LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.2 otableLatestPostViewModel$fetchInit$1$20 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.2(d0);
                                otableLatestPostViewModel$fetchInit$1$20.L$0 = g0;
                                otableLatestPostViewModel$fetchInit$1$20.L$1 = latestPostItems0;
                                return otableLatestPostViewModel$fetchInit$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                G g0 = (G)this.L$0;
                                LatestPostItems latestPostItems0 = (LatestPostItems)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return G.copy$default(g0, latestPostItems0.getLastToken(), null, null, 6, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = OtableLatestPostViewModel.this.mapIfSuccess(h1, otableLatestPostViewModel$fetchInit$1$20);
                        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.3 otableLatestPostViewModel$fetchInit$1$30 = new q() {
                            Object L$0;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((G)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(G g0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.3 otableLatestPostViewModel$fetchInit$1$30 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.3(d0);
                                otableLatestPostViewModel$fetchInit$1$30.L$0 = g0;
                                return otableLatestPostViewModel$fetchInit$1$30.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                G g0 = (G)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return G.copy$default(g0, null, null, null, 6, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h3 = OtableLatestPostViewModel.this.mapIfError(h2, otableLatestPostViewModel$fetchInit$1$30);
                        J j0 = new J(0);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OtableLatestPostViewModel.this.collectAndSetState(h3, PagingLoadType.REFRESH, j0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        SnapshotStateList snapshotStateList0 = (SnapshotStateList)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel$fetchInit$1$1$1", f = "OtableLatestPostViewModel.kt", i = {0, 0, 0, 1, 1}, l = {0x4F, 81}, m = "invokeSuspend", n = {"$this$transformIfSuccess", "it", "adList", "$this$transformIfSuccess", "it"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
                @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;", "it"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.1 extends SuspendLambda implements q {
                    final SnapshotStateList $lastPostItems;
                    private Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.1(SnapshotStateList snapshotStateList0, OtableLatestPostViewModel otableLatestPostViewModel0, kotlin.coroutines.d d0) {
                        this.$lastPostItems = snapshotStateList0;
                        OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((kotlinx.coroutines.flow.i)object0), ((LatestPostItems)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(kotlinx.coroutines.flow.i i0, LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.1 otableLatestPostViewModel$fetchInit$1$1$10 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.1(this.$lastPostItems, OtableLatestPostViewModel.this, d0);
                        otableLatestPostViewModel$fetchInit$1$1$10.L$0 = i0;
                        otableLatestPostViewModel$fetchInit$1$1$10.L$1 = latestPostItems0;
                        return otableLatestPostViewModel$fetchInit$1$1$10.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        kotlinx.coroutines.flow.i i0 = (kotlinx.coroutines.flow.i)this.L$0;
                        LatestPostItems latestPostItems0 = (LatestPostItems)this.L$1;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(latestPostItems0.getPostList().isEmpty()) {
                                    Error cafeAsyncState$Error0 = new Error(net.daum.android.cafe.v5.presentation.model.OcafeError.Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_NO_LATEST_POST, null, 2, null), null, false, 6, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if(i0.emit(cafeAsyncState$Error0, this) == object1) {
                                        return object1;
                                    }
                                }
                                else {
                                    ArrayList arrayList0 = new ArrayList();
                                    for(Object object2: this.$lastPostItems) {
                                        if(object2 instanceof Ad) {
                                            arrayList0.add(object2);
                                        }
                                    }
                                    Success cafeAsyncState$Success0 = new Success(OtableLatestPostViewModel.access$mapRecycleAd(OtableLatestPostViewModel.this, latestPostItems0, arrayList0));
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 1;
                                    if(i0.emit(cafeAsyncState$Success0, this) == object1) {
                                        return object1;
                                    }
                                }
                                return L.INSTANCE;
                            }
                            case 1: {
                                List list0 = (List)this.L$2;
                                break;
                            }
                            case 2: {
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel$fetchInit$1$1$2", f = "OtableLatestPostViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.2 extends SuspendLambda implements p {
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.2(OtableLatestPostViewModel otableLatestPostViewModel0, kotlin.coroutines.d d0) {
                        OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.2(OtableLatestPostViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((LatestPostItems)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.2)this.create(latestPostItems0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        LatestPostItems latestPostItems0 = (LatestPostItems)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OtableLatestPostViewModel otableLatestPostViewModel0 = OtableLatestPostViewModel.this;
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object1: latestPostItems0.getPostList()) {
                            if(object1 instanceof AdItem) {
                                arrayList0.add(object1);
                            }
                        }
                        otableLatestPostViewModel0.setEvent(new E(arrayList0));
                        return L.INSTANCE;
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(OtableLatestPostViewModel otableLatestPostViewModel0, SnapshotStateList snapshotStateList0) {
                return otableLatestPostViewModel0.onSuccess(otableLatestPostViewModel0.transformIfSuccess(otableLatestPostViewModel0.ignoreCommonError(otableLatestPostViewModel0.mapData(otableLatestPostViewModel0.r.invoke(otableLatestPostViewModel0.z, null), new OtableLatestPostViewModel.fetchLatestPosts.1(LatestPostItems.Companion))), new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.1(snapshotStateList0, otableLatestPostViewModel0, null)), new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchInit.1.1.2(otableLatestPostViewModel0, null));
            }

            private static final n invokeSuspend$lambda$1(G g0) {
                return g0.getPosts();
            }
        }, 1, null);
    }

    public final void fetchMoreLatestPosts() {
        CafeStateViewModel.launchWithState$default(this, null, new q(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                super(3, d0);
            }

            public static kotlinx.coroutines.flow.h a(OtableLatestPostViewModel otableLatestPostViewModel0, String s) {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.invokeSuspend$lambda$0(otableLatestPostViewModel0, s);
            }

            public static n b(G g0) {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.invokeSuspend$lambda$1(g0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((G)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, G g0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1 otableLatestPostViewModel$fetchMoreLatestPosts$10 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1(OtableLatestPostViewModel.this, d0);
                otableLatestPostViewModel$fetchMoreLatestPosts$10.L$0 = g0;
                return otableLatestPostViewModel$fetchMoreLatestPosts$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                G g0 = (G)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        String s = g0.getLastToken();
                        if(s == null) {
                            return L.INSTANCE;
                        }
                        H h0 = new H(2, OtableLatestPostViewModel.this, s);
                        kotlinx.coroutines.flow.h h1 = CafeStateStoreFlow.stateValueFlow$default(OtableLatestPostViewModel.this, null, h0, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.2 otableLatestPostViewModel$fetchMoreLatestPosts$1$20 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((G)object0), ((LatestPostItems)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(G g0, LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.2 otableLatestPostViewModel$fetchMoreLatestPosts$1$20 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.2(d0);
                                otableLatestPostViewModel$fetchMoreLatestPosts$1$20.L$0 = g0;
                                otableLatestPostViewModel$fetchMoreLatestPosts$1$20.L$1 = latestPostItems0;
                                return otableLatestPostViewModel$fetchMoreLatestPosts$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                G g0 = (G)this.L$0;
                                LatestPostItems latestPostItems0 = (LatestPostItems)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return G.copy$default(g0, latestPostItems0.getLastToken(), null, null, 6, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = OtableLatestPostViewModel.this.mapIfSuccess(h1, otableLatestPostViewModel$fetchMoreLatestPosts$1$20);
                        J j0 = new J(1);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OtableLatestPostViewModel.this.collectAndSetState(h2, PagingLoadType.PAGE, j0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        String s1 = (String)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel$fetchMoreLatestPosts$1$1$1", f = "OtableLatestPostViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.1.1 extends SuspendLambda implements p {
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.1.1(OtableLatestPostViewModel otableLatestPostViewModel0, kotlin.coroutines.d d0) {
                        OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.1.1(OtableLatestPostViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((LatestPostItems)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.1.1)this.create(latestPostItems0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        LatestPostItems latestPostItems0 = (LatestPostItems)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OtableLatestPostViewModel otableLatestPostViewModel0 = OtableLatestPostViewModel.this;
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object1: latestPostItems0.getPostList()) {
                            if(object1 instanceof Placeholder) {
                                arrayList0.add(object1);
                            }
                        }
                        otableLatestPostViewModel0.setEvent(new E(arrayList0));
                        return L.INSTANCE;
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(OtableLatestPostViewModel otableLatestPostViewModel0, String s) {
                return otableLatestPostViewModel0.onSuccess(OtableLatestPostViewModel.access$fetchLatestPosts(otableLatestPostViewModel0, s), new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.fetchMoreLatestPosts.1.1.1(otableLatestPostViewModel0, null));
            }

            private static final n invokeSuspend$lambda$1(G g0) {
                return g0.getPosts();
            }
        }, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.w.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.w.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.w.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.w.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final N0 loadAd(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(list0, "placeholderList");
        return CafeStateViewModel.launch$default(this, null, new p(this, nativeAdLoader0, null) {
            final NativeAdLoader $nativeAdLoader;
            final List $placeholderList;
            int label;

            {
                this.$placeholderList = list0;
                OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                this.$nativeAdLoader = nativeAdLoader0;
                super(2, d0);
            }

            public static kotlinx.coroutines.flow.h a(OtableLatestPostViewModel otableLatestPostViewModel0, NativeAdLoader nativeAdLoader0, List list0) {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.invokeSuspend$lambda$0(otableLatestPostViewModel0, nativeAdLoader0, list0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1(this.$placeholderList, OtableLatestPostViewModel.this, this.$nativeAdLoader, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(this.$placeholderList.isEmpty()) {
                    return L.INSTANCE;
                }
                K k0 = new K(OtableLatestPostViewModel.this, this.$nativeAdLoader, this.$placeholderList);
                kotlinx.coroutines.flow.h h0 = CafeStateStoreFlow.stateValueFlow$default(OtableLatestPostViewModel.this, null, k0, 1, null);
                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.2 otableLatestPostViewModel$loadAd$1$20 = new q(null) {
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
                        return this.invoke(((G)object0), ((List)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(G g0, List list0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.2 otableLatestPostViewModel$loadAd$1$20 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.2(this.$placeholderList, d0);
                        otableLatestPostViewModel$loadAd$1$20.L$0 = g0;
                        otableLatestPostViewModel$loadAd$1$20.L$1 = list0;
                        return otableLatestPostViewModel$loadAd$1$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        G g0 = (G)this.L$0;
                        List list0 = (List)this.L$1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        n n0 = g0.getPosts();
                        List list1 = this.$placeholderList;
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                        for(Object object1: list0) {
                            arrayList0.add(new Ad(((NativeAdBinder)object1), 0L, 2, null));
                        }
                        return G.copy$default(g0, null, ((n)n0.replaceAll(list1, arrayList0)), null, 5, null);
                    }
                };
                kotlinx.coroutines.flow.h h1 = OtableLatestPostViewModel.this.mapIfSuccess(h0, otableLatestPostViewModel$loadAd$1$20);
                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.3 otableLatestPostViewModel$loadAd$1$30 = new q(null) {
                    final List $placeholderList;
                    Object L$0;
                    int label;

                    {
                        this.$placeholderList = list0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((G)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(G g0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.3 otableLatestPostViewModel$loadAd$1$30 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.loadAd.1.3(this.$placeholderList, d0);
                        otableLatestPostViewModel$loadAd$1$30.L$0 = g0;
                        return otableLatestPostViewModel$loadAd$1$30.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        G g0 = (G)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return G.copy$default(g0, null, ((n)g0.getPosts().removeAll(this.$placeholderList)), null, 5, null);
                    }
                };
                kotlinx.coroutines.flow.h h2 = OtableLatestPostViewModel.this.mapIfError(h1, otableLatestPostViewModel$loadAd$1$30);
                OtableLatestPostViewModel.this.launchInScopeWithState(h2);
                return L.INSTANCE;
            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(OtableLatestPostViewModel otableLatestPostViewModel0, NativeAdLoader nativeAdLoader0, List list0) {
                return otableLatestPostViewModel0.u.invoke(nativeAdLoader0, list0.size());
            }
        }, 1, null);
    }

    public final void onPostUpdateEvent(g g0) {
        A.checkNotNullParameter(g0, "update");
        this.setState(new O(g0, 2));
    }

    public final N0 requestUnblockProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $profileId;
            Object L$0;
            Object L$1;
            int label;

            {
                OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.requestUnblockProfile.1(OtableLatestPostViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.requestUnblockProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncStateFlow cafeAsyncStateFlow0;
                OtableLatestPostViewModel otableLatestPostViewModel0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        otableLatestPostViewModel0 = OtableLatestPostViewModel.this;
                        this.L$0 = otableLatestPostViewModel0;
                        this.L$1 = otableLatestPostViewModel0;
                        this.label = 1;
                        object0 = otableLatestPostViewModel0.t.invoke(this.$profileId, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        cafeAsyncStateFlow0 = otableLatestPostViewModel0;
                        break;
                    }
                    case 1: {
                        otableLatestPostViewModel0 = (OtableLatestPostViewModel)this.L$1;
                        cafeAsyncStateFlow0 = (CafeAsyncStateFlow)this.L$0;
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
                kotlinx.coroutines.flow.h h0 = otableLatestPostViewModel0.onSuccess(((kotlinx.coroutines.flow.h)object0), new p(null) {
                    int label;

                    {
                        OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.requestUnblockProfile.1.1(OtableLatestPostViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.requestUnblockProfile.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OtableLatestPostViewModel.this.updateProfileBlockedIds();
                        return L.INSTANCE;
                    }
                });
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(cafeAsyncStateFlow0, h0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setReloadAdEvent() {
        this.setState(new O(this, 1));
    }

    public final void toggleRecommendPost(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new H(0, this, latestPost0), 1, null), new q(null) {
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
                return this.invoke(((G)object0), ((OtablePostRecommendResultModel)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(G g0, OtablePostRecommendResultModel otablePostRecommendResultModel0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.2 otableLatestPostViewModel$toggleRecommendPost$20 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.2(this.$post, d0);
                otableLatestPostViewModel$toggleRecommendPost$20.L$0 = g0;
                otableLatestPostViewModel$toggleRecommendPost$20.L$1 = otablePostRecommendResultModel0;
                return otableLatestPostViewModel$toggleRecommendPost$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                G g0 = (G)this.L$0;
                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                n n0 = g0.getPosts();
                return G.copy$default(g0, null, ((n)n0.update(new N(n0, this.$post, otablePostRecommendResultModel0))), null, 5, null);
            }
        }));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.1.1(Object object0) {
                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return OtableLatestPostViewModel.access$toggleRecommendPost$lambda$4$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel$toggleRecommendPost$1$2", f = "OtableLatestPostViewModel.kt", i = {0}, l = {0xA9}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OtablePostRecommendResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.1.2 extends SuspendLambda implements p {
            final LatestPost $post;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.1.2(OtableLatestPostViewModel otableLatestPostViewModel0, LatestPost latestPost0, kotlin.coroutines.d d0) {
                OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                this.$post = latestPost0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.1.2(OtableLatestPostViewModel.this, this.$post, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtablePostRecommendResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtablePostRecommendResultModel otablePostRecommendResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.toggleRecommendPost.1.2)this.create(otablePostRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        f f0 = new f(this.$post.getTableId(), this.$post.getPostId(), otablePostRecommendResultModel0.getDidIRecommend(), otablePostRecommendResultModel0.getRecommendCount());
                        this.L$0 = null;
                        this.label = 1;
                        return OtableLatestPostViewModel.this.x.produceEvent(f0, this) == object1 ? object1 : L.INSTANCE;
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

    }

    public final N0 updateProfileBlockedIds() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableLatestPostViewModel.this = otableLatestPostViewModel0;
                super(2, d0);
            }

            public static G a(List list0, G g0) {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.updateProfileBlockedIds.1.invokeSuspend$lambda$0(list0, g0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.updateProfileBlockedIds.1(OtableLatestPostViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostViewModel.updateProfileBlockedIds.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = OtableLatestPostViewModel.this.s.invoke(this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                O o0 = new O(((List)object0), 0);
                OtableLatestPostViewModel.this.setState(o0);
                return L.INSTANCE;
            }

            private static final G invokeSuspend$lambda$0(List list0, G g0) {
                return G.copy$default(g0, null, null, list0, 3, null);
            }
        }, 1, null);
    }
}

