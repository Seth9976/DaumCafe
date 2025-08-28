package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Mc.f;
import Mc.g;
import O7.a;
import Qc.e;
import Tc.n;
import U7.l;
import U7.q;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.OtablePopularPostsModel;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.request.OtablePopularPostsGetRequestModel;
import net.daum.android.cafe.v5.domain.usecase.block.GetOcafeProfileBlockedIds;
import net.daum.android.cafe.v5.domain.usecase.block.h;
import net.daum.android.cafe.v5.domain.usecase.post.c;
import net.daum.android.cafe.v5.domain.usecase.post.i;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPosts.Companion;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPosts;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%BC\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\b\b\u0001\u0010\u0010\u001A\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0019J\u000E\u0010\u001A\u001A\u00020\u00172\u0006\u0010\u001B\u001A\u00020\u001CJ\u0006\u0010\u001D\u001A\u00020\u001EJ\u000E\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020!J\u000E\u0010\"\u001A\u00020\u00172\u0006\u0010#\u001A\u00020$R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001A\u00020\u0011¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getOtablePopularPostsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/GetOtablePopularPostsUseCase;", "getOcafeProfileBlockedIds", "Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedIds;", "unblockProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;", "setRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "tableId", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/post/GetOtablePopularPostsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedIds;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;J)V", "getTableId", "()J", "onPostUpdateEvent", "", "update", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent;", "fetchPopularPosts", "loadFirstPage", "", "updateProfileBlockedIds", "Lkotlinx/coroutines/Job;", "requestUnblockProfile", "profileId", "", "toggleRecommendPost", "post", "Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPost;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePopularPostViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final c r;
    public final GetOcafeProfileBlockedIds s;
    public final h t;
    public final i u;
    public final e v;
    public final OcafeUserStatusController w;
    public final long x;

    public OtablePopularPostViewModel(c c0, GetOcafeProfileBlockedIds getOcafeProfileBlockedIds0, h h0, i i0, e e0, OcafeUserStatusController ocafeUserStatusController0, long v) {
        A.checkNotNullParameter(c0, "getOtablePopularPostsUseCase");
        A.checkNotNullParameter(getOcafeProfileBlockedIds0, "getOcafeProfileBlockedIds");
        A.checkNotNullParameter(h0, "unblockProfileUseCase");
        A.checkNotNullParameter(i0, "setRecommendPostUseCase");
        A.checkNotNullParameter(e0, "postUpdateEventBus");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super(new p(null, null, 0, null, 15, null));
        this.r = c0;
        this.s = getOcafeProfileBlockedIds0;
        this.t = h0;
        this.u = i0;
        this.v = e0;
        this.w = ocafeUserStatusController0;
        this.x = v;
    }

    public static final Object access$toggleRecommendPost$handleAuthError(OcafeUserStatusController ocafeUserStatusController0, Api ocafeError$Api0, d d0) {
        return a.boxBoolean(ocafeUserStatusController0.handleAuthError(ocafeError$Api0));
    }

    public final void fetchPopularPosts(boolean z) {
        CafeStateViewModel.launchWithState$default(this, null, new q(this, null) {
            final boolean $loadFirstPage;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$loadFirstPage = z;
                OtablePopularPostViewModel.this = otablePopularPostViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((p)object1), ((d)object2));
            }

            public final Object invoke(V v0, p p0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1 otablePopularPostViewModel$fetchPopularPosts$10 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1(this.$loadFirstPage, OtablePopularPostViewModel.this, d0);
                otablePopularPostViewModel$fetchPopularPosts$10.L$0 = p0;
                return otablePopularPostViewModel$fetchPopularPosts$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                p p0 = (p)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = OtablePopularPostViewModel.this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(OtablePopularPostViewModel.this, null, new s(OtablePopularPostViewModel.this, 0, (this.$loadFirstPage ? "9223372036854775807" : p0.getLastPostId())), 1, null), new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((p)object0), ((OtablePopularPosts)object1), ((d)object2));
                            }

                            public final Object invoke(p p0, OtablePopularPosts otablePopularPosts0, d d0) {
                                net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.2 otablePopularPostViewModel$fetchPopularPosts$1$20 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.2(d0);
                                otablePopularPostViewModel$fetchPopularPosts$1$20.L$0 = p0;
                                otablePopularPostViewModel$fetchPopularPosts$1$20.L$1 = otablePopularPosts0;
                                return otablePopularPostViewModel$fetchPopularPosts$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                p p0 = (p)this.L$0;
                                OtablePopularPosts otablePopularPosts0 = (OtablePopularPosts)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return p.copy$default(p0, ((OtablePopularPost)s0.last(otablePopularPosts0.getPosts())).getPostId(), null, otablePopularPosts0.getTotalCount(), null, 10, null);
                            }
                        });
                        net.daum.android.cafe.v5.presentation.screen.otable.home.popular.r r0 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.r(1);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OtablePopularPostViewModel.this.collectAndSetState(h0, (this.$loadFirstPage ? PagingLoadType.REFRESH : PagingLoadType.PAGE), r0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        String s = (String)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.1 extends AdaptedFunctionReference implements U7.p {
                    public net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.1(Object object0) {
                        super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/OtablePopularPostsModel;)Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPosts;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((OtablePopularPostsModel)object0), ((d)object1));
                    }

                    public final Object invoke(OtablePopularPostsModel otablePopularPostsModel0, d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.invokeSuspend$lambda$1$from(((Companion)this.receiver), otablePopularPostsModel0, d0);
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel$fetchPopularPosts$1$1$3", f = "OtablePopularPostViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.3 extends SuspendLambda implements l {
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.3(d d0) {
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.3(d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((d)object0));
                    }

                    public final Object invoke(d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.3)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return net.daum.android.cafe.v5.presentation.model.OcafeError.Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_NO_POPULAR_ARTICLE, null, 2, null);
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$1(OtablePopularPostViewModel otablePopularPostViewModel0, String s) {
                return otablePopularPostViewModel0.mapToErrorIfSuccess(otablePopularPostViewModel0.mapData(otablePopularPostViewModel0.ignoreCommonError(otablePopularPostViewModel0.r.invoke(otablePopularPostViewModel0.getTableId(), new OtablePopularPostsGetRequestModel(s))), new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.1(OtablePopularPosts.Companion)), new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.r(0), new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.fetchPopularPosts.1.1.3(null));
            }

            private static final Object invokeSuspend$lambda$1$from(Companion otablePopularPosts$Companion0, OtablePopularPostsModel otablePopularPostsModel0, d d0) {
                return otablePopularPosts$Companion0.from(otablePopularPostsModel0);
            }

            private static final boolean invokeSuspend$lambda$1$lambda$0(OtablePopularPosts otablePopularPosts0) {
                return otablePopularPosts0.getPosts().isEmpty();
            }

            private static final n invokeSuspend$lambda$2(p p0) {
                return p0.getPopularPosts();
            }
        }, 1, null);
    }

    public final long getTableId() {
        return this.x;
    }

    public final void onPostUpdateEvent(g g0) {
        A.checkNotNullParameter(g0, "update");
        this.setState(new w(g0, 2));
    }

    public final N0 requestUnblockProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return CafeStateViewModel.launch$default(this, null, new U7.p(s, null) {
            final String $profileId;
            Object L$0;
            Object L$1;
            int label;

            {
                OtablePopularPostViewModel.this = otablePopularPostViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.requestUnblockProfile.1(OtablePopularPostViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.requestUnblockProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncStateFlow cafeAsyncStateFlow0;
                OtablePopularPostViewModel otablePopularPostViewModel0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        otablePopularPostViewModel0 = OtablePopularPostViewModel.this;
                        this.L$0 = otablePopularPostViewModel0;
                        this.L$1 = otablePopularPostViewModel0;
                        this.label = 1;
                        object0 = otablePopularPostViewModel0.t.invoke(this.$profileId, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        cafeAsyncStateFlow0 = otablePopularPostViewModel0;
                        break;
                    }
                    case 1: {
                        otablePopularPostViewModel0 = (OtablePopularPostViewModel)this.L$1;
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
                kotlinx.coroutines.flow.h h0 = otablePopularPostViewModel0.onSuccess(((kotlinx.coroutines.flow.h)object0), new U7.p(null) {
                    int label;

                    {
                        OtablePopularPostViewModel.this = otablePopularPostViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.requestUnblockProfile.1.1(OtablePopularPostViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.requestUnblockProfile.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OtablePopularPostViewModel.this.updateProfileBlockedIds();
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

    public final void toggleRecommendPost(OtablePopularPost otablePopularPost0) {
        A.checkNotNullParameter(otablePopularPost0, "post");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.onError(this.u.invoke(otablePopularPost0.getTableId(), otablePopularPost0.getPostId(), !otablePopularPost0.getDidIRecommend()), new ErrorHandlerList(new U7.p[]{new U7.p() {
            {
                super(2, object0, OcafeUserStatusController.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return OtablePopularPostViewModel.access$toggleRecommendPost$handleAuthError(((OcafeUserStatusController)this.receiver), ocafeError$Api0, d0);
            }
        }})), new U7.p(otablePopularPost0, null) {
            final OtablePopularPost $post;
            Object L$0;
            int label;

            {
                OtablePopularPostViewModel.this = otablePopularPostViewModel0;
                this.$post = otablePopularPost0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.toggleRecommendPost.2(OtablePopularPostViewModel.this, this.$post, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtablePostRecommendResultModel)object0), ((d)object1));
            }

            public final Object invoke(OtablePostRecommendResultModel otablePostRecommendResultModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.toggleRecommendPost.2)this.create(otablePostRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        u u0 = new u(this.$post, otablePostRecommendResultModel0);
                        OtablePopularPostViewModel.this.setState(u0);
                        f f0 = new f(this.$post.getTableId(), this.$post.getPostId(), otablePostRecommendResultModel0.getDidIRecommend(), otablePostRecommendResultModel0.getRecommendCount());
                        this.L$0 = null;
                        this.label = 1;
                        return OtablePopularPostViewModel.this.v.produceEvent(f0, this) == object1 ? object1 : L.INSTANCE;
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

            private static final p invokeSuspend$lambda$2(OtablePopularPost otablePopularPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0, p p0) {
                n n0 = p0.getPopularPosts();
                return p.copy$default(p0, null, ((n)n0.update(new v(n0, otablePopularPost0, otablePostRecommendResultModel0))), 0, null, 13, null);
            }
        }), null, 1, null);
    }

    public final N0 updateProfileBlockedIds() {
        return CafeStateViewModel.launch$default(this, null, new U7.p(null) {
            int label;

            {
                OtablePopularPostViewModel.this = otablePopularPostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.updateProfileBlockedIds.1(OtablePopularPostViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.updateProfileBlockedIds.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = OtablePopularPostViewModel.this.s.invoke(this);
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
                w w0 = new w(((List)object0), 0);
                OtablePopularPostViewModel.this.setState(w0);
                return L.INSTANCE;
            }

            private static final p invokeSuspend$lambda$0(List list0, p p0) {
                return p.copy$default(p0, null, null, 0, list0, 7, null);
            }
        }, 1, null);
    }
}

