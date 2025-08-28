package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Ec.a;
import Mc.g;
import Qc.e;
import Tc.n;
import U7.l;
import U7.p;
import U7.q;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.LatestPostItemsModel;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.request.PostPagingInfoRequestModel;
import net.daum.android.cafe.v5.domain.usecase.home.j;
import net.daum.android.cafe.v5.domain.usecase.post.i;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Placeholder;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems.Companion;
import net.daum.android.cafe.v5.presentation.model.LatestPostItems;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u009C\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004B9\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0002J\u0006\u0010\u001A\u001A\u00020\u001BJ\u0006\u0010\u001C\u001A\u00020\u001BJ\u001C\u0010\u001D\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u001F2\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\"0!J$\u0010#\u001A\u00020\u001B2\f\u0010$\u001A\b\u0012\u0004\u0012\u00020%0!2\f\u0010&\u001A\b\u0012\u0004\u0012\u00020%0!H\u0002J\u0016\u0010\'\u001A\u00020\u001B2\f\u0010(\u001A\b\u0012\u0004\u0012\u00020%0!H\u0002J\u000E\u0010)\u001A\u00020\u001B2\u0006\u0010*\u001A\u00020+J\u000E\u0010,\u001A\u00020\u001B2\u0006\u0010-\u001A\u00020.J\u0017\u0010/\u001A\b\u0012\u0004\u0012\u0002000\u00152\u0006\u00101\u001A\u00020\u0005H\u0096\u0001J\u0016\u00102\u001A\u0002032\u0006\u00101\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u00104J\u0019\u00105\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00152\u0006\u00101\u001A\u00020\u0005H\u0096\u0001J\u0016\u00106\u001A\u0002072\u0006\u00101\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u00104J \u00108\u001A\u00020\u001B2\u0006\u00101\u001A\u00020\u00052\b\u00109\u001A\u0004\u0018\u00010\u0019H\u0096A\u00A2\u0006\u0002\u0010:R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006;"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/OcafeLatestPostListViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/LatestPostResultUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/LatestPostResultUiEvent;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "getLatestItemListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetOcafeLatestPostListUseCase;", "setRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;", "loadAdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/ad/LoadAdUseCase;", "readUnreadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/home/GetOcafeLatestPostListUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/ad/LoadAdUseCase;Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "fetchLatestItems", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;", "lastPostId", "", "fetchInitLatestItems", "", "fetchMoreLatestItems", "loadAd", "nativeAdLoader", "Lcom/kakao/adfit/ads/media/NativeAdLoader;", "placeholderList", "", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem;", "replace", "fromList", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "toList", "remove", "itemList", "toggleRecommendPost", "post", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "updatePost", "event", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent;", "contains", "", "content", "getPostLastCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "insertReadPost", "", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeLatestPostListViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final j r;
    public final i s;
    public final a t;
    public final d u;
    public final e v;
    public final OcafeUserStatusController w;

    public OcafeLatestPostListViewModel(j j0, i i0, a a0, d d0, e e0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(j0, "getLatestItemListUseCase");
        A.checkNotNullParameter(i0, "setRecommendPostUseCase");
        A.checkNotNullParameter(a0, "loadAdUseCase");
        A.checkNotNullParameter(d0, "readUnreadDelegate");
        A.checkNotNullParameter(e0, "postUpdateEventBus");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super(new h(null, null, 3, null));
        this.r = j0;
        this.s = i0;
        this.t = a0;
        this.u = d0;
        this.v = e0;
        this.w = ocafeUserStatusController0;
    }

    public static final kotlinx.coroutines.flow.h access$fetchLatestItems(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, String s) {
        ocafeLatestPostListViewModel0.getClass();
        PostPagingInfoRequestModel postPagingInfoRequestModel0 = new PostPagingInfoRequestModel(s);
        return ocafeLatestPostListViewModel0.mapData(ocafeLatestPostListViewModel0.r.invoke(postPagingInfoRequestModel0), new OcafeLatestPostListViewModel.fetchLatestItems.1(LatestPostItems.Companion));
    }

    public static final Object access$fetchLatestItems$from(Companion latestPostItems$Companion0, LatestPostItemsModel latestPostItemsModel0, kotlin.coroutines.d d0) {
        return b.from$default(latestPostItems$Companion0, latestPostItemsModel0, null, 2, null);
    }

    public static final void access$remove(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, List list0) {
        ocafeLatestPostListViewModel0.getClass();
        ocafeLatestPostListViewModel0.setState(new r(list0, 1));
    }

    public static final void access$replace(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, List list0, List list1) {
        ocafeLatestPostListViewModel0.getClass();
        ocafeLatestPostListViewModel0.setState(new u(2, list0, list1));
    }

    public static final Object access$toggleRecommendPost$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, kotlin.coroutines.d d0) {
        return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.u.contains(readUnreadCheckable0);
    }

    public final void fetchInitLatestItems() {
        kotlinx.coroutines.flow.h h0 = this.mapIfSuccess(this.mapIfError(CafeStateStoreFlow.stateValueFlow$default(this, null, new k(this, 3), 1, null), new q() {
            Object L$0;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((h)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(h h0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.2 ocafeLatestPostListViewModel$fetchInitLatestItems$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.2(d0);
                ocafeLatestPostListViewModel$fetchInitLatestItems$20.L$0 = h0;
                return ocafeLatestPostListViewModel$fetchInitLatestItems$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                h h0 = (h)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return h.copy$default(h0, null, null, 2, null);
            }
        }), new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((h)object0), ((LatestPostItems)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(h h0, LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.3 ocafeLatestPostListViewModel$fetchInitLatestItems$30 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.3(d0);
                ocafeLatestPostListViewModel$fetchInitLatestItems$30.L$0 = h0;
                ocafeLatestPostListViewModel$fetchInitLatestItems$30.L$1 = latestPostItems0;
                return ocafeLatestPostListViewModel$fetchInitLatestItems$30.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                h h0 = (h)this.L$0;
                LatestPostItems latestPostItems0 = (LatestPostItems)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return h.copy$default(h0, latestPostItems0.getLastToken(), null, 2, null);
            }
        });
        t t0 = new t(1);
        this.launchInScopeWithState(h0, PagingLoadType.REFRESH, t0);

        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel$fetchInitLatestItems$1$2", f = "OcafeLatestPostListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.2 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.2(kotlin.coroutines.d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.2(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return net.daum.android.cafe.v5.presentation.model.OcafeError.Companion.error$default(OcafeError.Companion, ErrorLayoutType.EMPTY_All_ARTICLE, null, 2, null);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel$fetchInitLatestItems$1$3", f = "OcafeLatestPostListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.3 extends SuspendLambda implements p {
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.3(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, kotlin.coroutines.d d0) {
                OcafeLatestPostListViewModel.this = ocafeLatestPostListViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.3(OcafeLatestPostListViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((LatestPostItems)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchInitLatestItems.1.3)this.create(latestPostItems0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                LatestPostItems latestPostItems0 = (LatestPostItems)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OcafeLatestPostListViewModel ocafeLatestPostListViewModel0 = OcafeLatestPostListViewModel.this;
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: latestPostItems0.getPostList()) {
                    if(object1 instanceof Placeholder) {
                        arrayList0.add(object1);
                    }
                }
                ocafeLatestPostListViewModel0.setEvent(new f(arrayList0));
                return L.INSTANCE;
            }
        }

    }

    public final void fetchMoreLatestItems() {
        CafeStateViewModel.launchWithState$default(this, null, new q(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                OcafeLatestPostListViewModel.this = ocafeLatestPostListViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((h)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, h h0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1 ocafeLatestPostListViewModel$fetchMoreLatestItems$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1(OcafeLatestPostListViewModel.this, d0);
                ocafeLatestPostListViewModel$fetchMoreLatestItems$10.L$0 = h0;
                return ocafeLatestPostListViewModel$fetchMoreLatestItems$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                h h0 = (h)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        String s = h0.getLastToken();
                        if(s == null) {
                            return L.INSTANCE;
                        }
                        s s1 = new s(OcafeLatestPostListViewModel.this, s);
                        kotlinx.coroutines.flow.h h1 = CafeStateStoreFlow.stateValueFlow$default(OcafeLatestPostListViewModel.this, null, s1, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.2 ocafeLatestPostListViewModel$fetchMoreLatestItems$1$20 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((h)object0), ((LatestPostItems)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(h h0, LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.2 ocafeLatestPostListViewModel$fetchMoreLatestItems$1$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.2(d0);
                                ocafeLatestPostListViewModel$fetchMoreLatestItems$1$20.L$0 = h0;
                                ocafeLatestPostListViewModel$fetchMoreLatestItems$1$20.L$1 = latestPostItems0;
                                return ocafeLatestPostListViewModel$fetchMoreLatestItems$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                h h0 = (h)this.L$0;
                                LatestPostItems latestPostItems0 = (LatestPostItems)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                return h.copy$default(h0, latestPostItems0.getLastToken(), null, 2, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = OcafeLatestPostListViewModel.this.mapIfSuccess(h1, ocafeLatestPostListViewModel$fetchMoreLatestItems$1$20);
                        t t0 = new t(0);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OcafeLatestPostListViewModel.this.collectAndSetState(h2, PagingLoadType.PAGE, t0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        String s2 = (String)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel$fetchMoreLatestItems$1$1$1", f = "OcafeLatestPostListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.1.1 extends SuspendLambda implements p {
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.1.1(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, kotlin.coroutines.d d0) {
                        OcafeLatestPostListViewModel.this = ocafeLatestPostListViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.1.1(OcafeLatestPostListViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((LatestPostItems)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(LatestPostItems latestPostItems0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.1.1)this.create(latestPostItems0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        LatestPostItems latestPostItems0 = (LatestPostItems)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        OcafeLatestPostListViewModel ocafeLatestPostListViewModel0 = OcafeLatestPostListViewModel.this;
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object1: latestPostItems0.getPostList()) {
                            if(object1 instanceof Placeholder) {
                                arrayList0.add(object1);
                            }
                        }
                        ocafeLatestPostListViewModel0.setEvent(new f(arrayList0));
                        return L.INSTANCE;
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, String s) {
                return ocafeLatestPostListViewModel0.onSuccess(OcafeLatestPostListViewModel.access$fetchLatestItems(ocafeLatestPostListViewModel0, s), new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.1.1(ocafeLatestPostListViewModel0, null));
            }

            private static final n invokeSuspend$lambda$1(h h0) {
                return h0.getLatestPostItems();
            }
        }, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.u.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.u.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.u.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.u.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final void loadAd(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(list0, "placeholderList");
        if(list0.isEmpty()) {
            return;
        }
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.t.invoke(nativeAdLoader0, list0.size()), new p(list0, null) {
            final List $placeholderList;
            Object L$0;
            int label;

            {
                OcafeLatestPostListViewModel.this = ocafeLatestPostListViewModel0;
                this.$placeholderList = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.loadAd.1(OcafeLatestPostListViewModel.this, this.$placeholderList, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((List)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(List list0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.loadAd.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0 = (List)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OcafeLatestPostListViewModel ocafeLatestPostListViewModel0 = OcafeLatestPostListViewModel.this;
                List list1 = this.$placeholderList;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object1: list0) {
                    arrayList0.add(new Ad(((NativeAdBinder)object1), 0L, 2, null));
                }
                OcafeLatestPostListViewModel.access$replace(ocafeLatestPostListViewModel0, list1, arrayList0);
                return L.INSTANCE;
            }
        }), new p(list0, null) {
            final List $placeholderList;
            int label;

            {
                OcafeLatestPostListViewModel.this = ocafeLatestPostListViewModel0;
                this.$placeholderList = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.loadAd.2(OcafeLatestPostListViewModel.this, this.$placeholderList, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.loadAd.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OcafeLatestPostListViewModel.access$remove(OcafeLatestPostListViewModel.this, this.$placeholderList);
                return O7.a.boxBoolean(true);
            }
        }), null, 1, null);
    }

    public final void toggleRecommendPost(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "post");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.onError(this.s.invoke(latestPost0.getTableId(), latestPost0.getPostId(), !latestPost0.getDidIRecommend()), new ErrorHandlerList(new p[]{new p() {
            {
                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return OcafeLatestPostListViewModel.access$toggleRecommendPost$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
            }
        }})), new p(latestPost0, null) {
            final LatestPost $post;
            Object L$0;
            int label;

            {
                OcafeLatestPostListViewModel.this = ocafeLatestPostListViewModel0;
                this.$post = latestPost0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.toggleRecommendPost.2(OcafeLatestPostListViewModel.this, this.$post, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtablePostRecommendResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtablePostRecommendResultModel otablePostRecommendResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.toggleRecommendPost.2)this.create(otablePostRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        u u0 = new u(0, this.$post, otablePostRecommendResultModel0);
                        OcafeLatestPostListViewModel.this.setState(u0);
                        Mc.f f0 = new Mc.f(this.$post.getTableId(), this.$post.getPostId(), otablePostRecommendResultModel0.getDidIRecommend(), otablePostRecommendResultModel0.getRecommendCount());
                        this.L$0 = null;
                        this.label = 1;
                        return OcafeLatestPostListViewModel.this.v.produceEvent(f0, this) == object1 ? object1 : L.INSTANCE;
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

            private static final h invokeSuspend$lambda$2(LatestPost latestPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0, h h0) {
                n n0 = h0.getLatestPostItems();
                return h.copy$default(h0, null, ((n)n0.update(new v(n0, latestPost0, otablePostRecommendResultModel0))), 1, null);
            }
        }), null, 1, null);
    }

    public final void updatePost(g g0) {
        A.checkNotNullParameter(g0, "event");
        this.setState(new r(g0, 0));
    }
}

