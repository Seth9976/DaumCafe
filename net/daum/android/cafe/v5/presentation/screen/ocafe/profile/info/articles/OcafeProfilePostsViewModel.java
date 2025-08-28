package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import Fa.M;
import Tc.n;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.domain.model.UserPostsModel;
import net.daum.android.cafe.v5.domain.model.request.PostPagingInfoRequestModel;
import net.daum.android.cafe.v5.domain.usecase.f;
import net.daum.android.cafe.v5.domain.usecase.g;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.composable.common.b;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0011J\u000E\u0010\u0012\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u0014J\u0010\u0010\u0015\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u0014H\u0002J\u0018\u0010\u0016\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0017\u001A\u00020\u0018J\u000E\u0010\u0019\u001A\u00020\u000F2\u0006\u0010\u001A\u001A\u00020\u001BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostsViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getPostsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfilePostsUseCase;", "getPostCountUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfilePostCountUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfilePostsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfilePostCountUseCase;)V", "getGetPostsUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfilePostsUseCase;", "getGetPostCountUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfilePostCountUseCase;", "onPostUpdateEvent", "", "update", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent;", "refresh", "profileLookup", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "fetchPostCount", "fetchPosts", "isRefresh", "", "deletedPost", "targetPostId", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfilePostsViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final g r;
    public final f s;

    public OcafeProfilePostsViewModel(g g0, f f0) {
        A.checkNotNullParameter(g0, "getPostsUseCase");
        A.checkNotNullParameter(f0, "getPostCountUseCase");
        super(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f(null, null, 3, null));
        this.r = g0;
        this.s = f0;
    }

    public final void deletedPost(String s) {
        A.checkNotNullParameter(s, "targetPostId");
        this.setState(new M(s, 17));
    }

    public final void fetchPosts(OcafeProfileLookupModel ocafeProfileLookupModel0, boolean z) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "profileLookup");
        CafeStateViewModel.launchWithState$default(this, null, new q(this, ocafeProfileLookupModel0, null) {
            final boolean $isRefresh;
            final OcafeProfileLookupModel $profileLookup;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$isRefresh = z;
                OcafeProfilePostsViewModel.this = ocafeProfilePostsViewModel0;
                this.$profileLookup = ocafeProfileLookupModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f)object1), ((d)object2));
            }

            public final Object invoke(V v0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f f0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1 ocafeProfilePostsViewModel$fetchPosts$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1(this.$isRefresh, OcafeProfilePostsViewModel.this, this.$profileLookup, d0);
                ocafeProfilePostsViewModel$fetchPosts$10.L$0 = f0;
                return ocafeProfilePostsViewModel$fetchPosts$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f f0 = (net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        String s = this.$isRefresh ? "9223372036854775807" : ((c)s0.last(f0.getPostItems().getItems())).getPost().getPostId();
                        h h0 = CafeStateStoreFlow.stateValueFlow$default(OcafeProfilePostsViewModel.this, null, new m(OcafeProfilePostsViewModel.this, this.$profileLookup, s, this.$isRefresh), 1, null);
                        l l0 = new l(1);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OcafeProfilePostsViewModel.this.collectAndSetState(h0, (this.$isRefresh ? PagingLoadType.REFRESH : PagingLoadType.PAGE), l0, this) == object1 ? object1 : L.INSTANCE;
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

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.2 extends AdaptedFunctionReference implements p {
                    public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.2(Object object0) {
                        super(2, object0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.g.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/UserPostsModel;)Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePosts;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((UserPostsModel)object0), ((d)object1));
                    }

                    public final Object invoke(UserPostsModel userPostsModel0, d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.invokeSuspend$lambda$2$from(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.g)this.receiver), userPostsModel0, d0);
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel$fetchPosts$1$1$4", f = "OcafeProfilePostsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.4 extends SuspendLambda implements U7.l {
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.4(d d0) {
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.4(d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((d)object0));
                    }

                    public final Object invoke(d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.4)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_PROFILE_NO_POST, null, 2, null);
                    }
                }

            }

            private static final h invokeSuspend$lambda$2(OcafeProfilePostsViewModel ocafeProfilePostsViewModel0, OcafeProfileLookupModel ocafeProfileLookupModel0, String s, boolean z) {
                h h0 = ocafeProfilePostsViewModel0.getGetPostsUseCase().invoke(ocafeProfileLookupModel0, new PostPagingInfoRequestModel(s));
                if(z) {
                    h0 = ocafeProfilePostsViewModel0.ignoreCommonError(h0);
                }
                return ocafeProfilePostsViewModel0.mapToErrorIfSuccess(ocafeProfilePostsViewModel0.mapData(h0, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.2(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.h.Companion)), new l(0), new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.1.4(null));
            }

            private static final Object invokeSuspend$lambda$2$from(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.g g0, UserPostsModel userPostsModel0, d d0) {
                return g0.from(userPostsModel0);
            }

            private static final boolean invokeSuspend$lambda$2$lambda$1(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.h h0) {
                return h0.getUserPosts().isEmpty();
            }

            private static final n invokeSuspend$lambda$3(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f f0) {
                return f0.getPostItems();
            }
        }, 1, null);
    }

    public static void fetchPosts$default(OcafeProfilePostsViewModel ocafeProfilePostsViewModel0, OcafeProfileLookupModel ocafeProfileLookupModel0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        ocafeProfilePostsViewModel0.fetchPosts(ocafeProfileLookupModel0, z);
    }

    public final f getGetPostCountUseCase() {
        return this.s;
    }

    public final g getGetPostsUseCase() {
        return this.r;
    }

    public final void onPostUpdateEvent(Mc.g g0) {
        A.checkNotNullParameter(g0, "update");
        this.setState(new b(g0, 2));
    }

    public final void refresh(OcafeProfileLookupModel ocafeProfileLookupModel0) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "profileLookup");
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new net.daum.android.cafe.activity.select.fragment.adapter.type.a(24, this, ocafeProfileLookupModel0), 1, null), new OcafeProfilePostsViewModel.fetchPostCount.2(null)));
        this.fetchPosts(ocafeProfileLookupModel0, true);
    }
}

