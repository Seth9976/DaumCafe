package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import Mc.f;
import Qc.e;
import U7.p;
import U7.q;
import androidx.lifecycle.r0;
import java.net.UnknownHostException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.M;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchResultModel;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;
import net.daum.android.cafe.v5.domain.usecase.post.i;
import net.daum.android.cafe.v5.domain.usecase.shot.SearchShotUseCase;
import net.daum.android.cafe.v5.domain.usecase.shot.a;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPostPage.Companion;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B9\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F¢\u0006\u0004\b\u0010\u0010\u0011J\u000E\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0017J\u0006\u0010\u0018\u001A\u00020\u0015J\u0006\u0010\u0019\u001A\u00020\u0015J\u0006\u0010\u001A\u001A\u00020\u0015J\u000E\u0010\u001B\u001A\u00020\u00152\u0006\u0010\u001C\u001A\u00020\u001DJ\u0010\u0010\u001E\u001A\u00020\u00152\u0006\u0010\u001F\u001A\u00020 H\u0002J\u000E\u0010!\u001A\u00020\u00152\u0006\u0010\"\u001A\u00020#J\u0006\u0010$\u001A\u00020\u0015J\u0006\u0010%\u001A\u00020\u0015J\u000E\u0010&\u001A\u0004\u0018\u00010\'*\u00020(H\u0002R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/OcafeSearchShotResultViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/SearchShotResultUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/SearchShotResultUiEvent;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "shotSearchShotUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/shot/SearchShotUseCase;", "addRecentShotQueryUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/shot/AddRecentShotQueryUseCase;", "setRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/shot/SearchShotUseCase;Lnet/daum/android/cafe/v5/domain/usecase/shot/AddRecentShotQueryUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "errorAcceptor", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor;", "shotSearch", "", "query", "", "loadMore", "refresh", "retry", "setSortOrder", "sortOrder", "Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;", "fetchSearch", "requestModel", "Lnet/daum/android/cafe/v5/domain/model/ShotSearchRequestModel;", "toggleRecommendPost", "post", "Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost;", "requestLogin", "requestVerification", "toSearchResultErrorType", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSearchShotResultViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final SearchShotUseCase r;
    public final a s;
    public final i t;
    public final e u;
    public final OcafeUserStatusController v;
    public final Sa.a w;

    public OcafeSearchShotResultViewModel(r0 r00, SearchShotUseCase searchShotUseCase0, a a0, i i0, e e0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(searchShotUseCase0, "shotSearchShotUseCase");
        A.checkNotNullParameter(a0, "addRecentShotQueryUseCase");
        A.checkNotNullParameter(i0, "setRecommendPostUseCase");
        A.checkNotNullParameter(e0, "postUpdateEventBus");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        String s = (String)r00.get("SHOT_NAME");
        if(s == null) {
            s = "";
        }
        String s1 = (String)r00.get("SORT_ORDER");
        super(new v(s, OcafeSearchShotResultOrder.Companion.valueOfOrDefault(s1, OcafeSearchShotResultOrder.RECENCY), 0, null, 0, null, null, 0x7C, null));
        this.r = searchShotUseCase0;
        this.s = a0;
        this.t = i0;
        this.u = e0;
        this.v = ocafeUserStatusController0;
        this.w = new Sa.a();
    }

    public static final Object access$fetchSearch$lambda$5$from(Companion ocafeShotSearchPostPage$Companion0, OcafeShotSearchResultModel ocafeShotSearchResultModel0, d d0) {
        return ocafeShotSearchPostPage$Companion0.from(ocafeShotSearchResultModel0);
    }

    public static final SearchResultErrorAcceptor.ErrorType access$toSearchResultErrorType(OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel0, Throwable throwable0) {
        ocafeSearchShotResultViewModel0.getClass();
        if(throwable0 instanceof NestedCafeException) {
            String s = ((NestedCafeException)throwable0).getInternalResultCode();
            A.checkNotNullExpressionValue(s, "getInternalResultCode(...)");
            Integer integer0 = M.toIntOrNull(s);
            return integer0 == null ? ocafeSearchShotResultViewModel0.w.findAcceptErrorType(0) : ocafeSearchShotResultViewModel0.w.findAcceptErrorType(((int)integer0));
        }
        return throwable0 instanceof UnknownHostException ? SearchResultErrorAcceptor.ErrorType.NetworkError : null;
    }

    public static final Object access$toggleRecommendPost$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, d d0) {
        return O7.a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
    }

    public final void b(ShotSearchRequestModel shotSearchRequestModel0) {
        boolean z = shotSearchRequestModel0.isRefresh();
        this.launchInScopeWithState(this.mapIfSuccess(this.mapIfError(this.mapIfLoading(CafeStateStoreFlow.stateValueFlow$default(this, null, new m(0, this, shotSearchRequestModel0), 1, null), new OcafeSearchShotResultViewModel.fetchSearch.2(shotSearchRequestModel0, null)), new OcafeSearchShotResultViewModel.fetchSearch.3(z, this, null)), new OcafeSearchShotResultViewModel.fetchSearch.4(z, null)), (z ? PagingLoadType.REFRESH : PagingLoadType.PAGE), new net.daum.android.cafe.v5.presentation.screen.home.composable.item.i(24));
    }

    public final void loadMore() {
        this.withState(new n(this, 0));
    }

    public final void refresh() {
        this.withState(new n(this, 2));
    }

    public final void requestLogin() {
        this.setEvent(s.INSTANCE);
    }

    public final void requestVerification() {
        this.setEvent(t.INSTANCE);
    }

    public final void retry() {
        this.withState(new n(this, 1));
    }

    public final void setSortOrder(OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
        A.checkNotNullParameter(ocafeSearchShotResultOrder0, "sortOrder");
        this.withState(new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.i(3, this, ocafeSearchShotResultOrder0));
    }

    public final void shotSearch(String s) {
        A.checkNotNullParameter(s, "query");
        CafeStateViewModel.launchWithState$default(this, null, new q(this, null) {
            final String $query;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$query = s;
                OcafeSearchShotResultViewModel.this = ocafeSearchShotResultViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((v)object1), ((d)object2));
            }

            public final Object invoke(V v0, v v1, d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel.shotSearch.1 ocafeSearchShotResultViewModel$shotSearch$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel.shotSearch.1(this.$query, OcafeSearchShotResultViewModel.this, d0);
                ocafeSearchShotResultViewModel$shotSearch$10.L$0 = v1;
                return ocafeSearchShotResultViewModel$shotSearch$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(this.$query.length() == 0) {
                            return L.INSTANCE;
                        }
                        ShotSearchRequestModel shotSearchRequestModel0 = v.toRequestModel$default(v0, this.$query, 1, null, 4, null);
                        OcafeSearchShotResultViewModel.this.b(shotSearchRequestModel0);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OcafeSearchShotResultViewModel.this.s.invoke(this.$query, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        ShotSearchRequestModel shotSearchRequestModel1 = (ShotSearchRequestModel)this.L$1;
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

    public final void toggleRecommendPost(OcafeShotSearchPost ocafeShotSearchPost0) {
        A.checkNotNullParameter(ocafeShotSearchPost0, "post");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.onError(this.t.invoke(ocafeShotSearchPost0.getTableId(), ocafeShotSearchPost0.getPostId(), !ocafeShotSearchPost0.getDidIRecommend()), new ErrorHandlerList(new p[]{new p() {
            {
                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return OcafeSearchShotResultViewModel.access$toggleRecommendPost$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
            }
        }})), new p(ocafeShotSearchPost0, null) {
            final OcafeShotSearchPost $post;
            Object L$0;
            int label;

            {
                OcafeSearchShotResultViewModel.this = ocafeSearchShotResultViewModel0;
                this.$post = ocafeShotSearchPost0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel.toggleRecommendPost.2(OcafeSearchShotResultViewModel.this, this.$post, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtablePostRecommendResultModel)object0), ((d)object1));
            }

            public final Object invoke(OtablePostRecommendResultModel otablePostRecommendResultModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel.toggleRecommendPost.2)this.create(otablePostRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.i i0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.i(1, this.$post, otablePostRecommendResultModel0);
                        OcafeSearchShotResultViewModel.this.setState(i0);
                        f f0 = new f(this.$post.getTableId(), this.$post.getPostId(), otablePostRecommendResultModel0.getDidIRecommend(), otablePostRecommendResultModel0.getRecommendCount());
                        this.L$0 = null;
                        this.label = 1;
                        return OcafeSearchShotResultViewModel.this.u.produceEvent(f0, this) == object1 ? object1 : L.INSTANCE;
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

            private static final v invokeSuspend$lambda$2(OcafeShotSearchPost ocafeShotSearchPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0, v v0) {
                Tc.n n0 = v0.getSearchedItems();
                return v.copy$default(v0, null, null, 0, ((Tc.n)n0.update(new o(n0, ocafeShotSearchPost0, otablePostRecommendResultModel0))), 0, null, null, 0x77, null);
            }
        }), null, 1, null);
    }
}

