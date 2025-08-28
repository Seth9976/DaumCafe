package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import Tc.n;
import U7.l;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.domain.model.UserCommentsModel;
import net.daum.android.cafe.v5.domain.model.request.CommentPagingInfoRequestModel;
import net.daum.android.cafe.v5.domain.usecase.c;
import net.daum.android.cafe.v5.domain.usecase.d;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0011J\u0010\u0010\u0012\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0011H\u0002J\u0018\u0010\u0013\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0014\u001A\u00020\u0015R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/OcafeProfileCommentsViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/OcafeProfileCommentUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileCommentsUseCase;", "getCommentCountUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileCommentCountUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileCommentCountUseCase;)V", "getGetCommentsUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileCommentsUseCase;", "getGetCommentCountUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/GetOcafeProfileCommentCountUseCase;", "refresh", "", "profileLookup", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "fetchCommentCount", "fetchComments", "isRefresh", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCommentsViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final d r;
    public final c s;

    public OcafeProfileCommentsViewModel(d d0, c c0) {
        A.checkNotNullParameter(d0, "getCommentsUseCase");
        A.checkNotNullParameter(c0, "getCommentCountUseCase");
        super(new j(null, null, 3, null));
        this.r = d0;
        this.s = c0;
    }

    public final void fetchComments(OcafeProfileLookupModel ocafeProfileLookupModel0, boolean z) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "profileLookup");
        CafeStateViewModel.launchWithState$default(this, null, new q(this, ocafeProfileLookupModel0, null) {
            final boolean $isRefresh;
            final OcafeProfileLookupModel $profileLookup;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$isRefresh = z;
                OcafeProfileCommentsViewModel.this = ocafeProfileCommentsViewModel0;
                this.$profileLookup = ocafeProfileLookupModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((j)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, j j0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1 ocafeProfileCommentsViewModel$fetchComments$10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1(this.$isRefresh, OcafeProfileCommentsViewModel.this, this.$profileLookup, d0);
                ocafeProfileCommentsViewModel$fetchComments$10.L$0 = j0;
                return ocafeProfileCommentsViewModel$fetchComments$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                j j0 = (j)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        String s = this.$isRefresh ? "9223372036854775807" : ((e)s0.last(j0.getCommentItems().getItems())).getComment().getCommentId();
                        h h0 = CafeStateStoreFlow.stateValueFlow$default(OcafeProfileCommentsViewModel.this, null, new o(OcafeProfileCommentsViewModel.this, this.$profileLookup, s, this.$isRefresh), 1, null);
                        p p0 = new p(0);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return OcafeProfileCommentsViewModel.this.collectAndSetState(h0, (this.$isRefresh ? PagingLoadType.REFRESH : PagingLoadType.PAGE), p0, this) == object1 ? object1 : L.INSTANCE;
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
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.2 extends AdaptedFunctionReference implements U7.p {
                    public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.2(Object object0) {
                        super(2, object0, k.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/UserCommentsModel;)Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/OcafeProfileComments;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((UserCommentsModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(UserCommentsModel userCommentsModel0, kotlin.coroutines.d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.invokeSuspend$lambda$2$from(((k)this.receiver), userCommentsModel0, d0);
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel$fetchComments$1$1$4", f = "OcafeProfileCommentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.4 extends SuspendLambda implements l {
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.4(kotlin.coroutines.d d0) {
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.4(d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((kotlin.coroutines.d)object0));
                    }

                    public final Object invoke(kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.4)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_PROFILE_NO_COMMENT, null, 2, null);
                    }
                }

            }

            private static final h invokeSuspend$lambda$2(OcafeProfileCommentsViewModel ocafeProfileCommentsViewModel0, OcafeProfileLookupModel ocafeProfileLookupModel0, String s, boolean z) {
                h h0 = ocafeProfileCommentsViewModel0.getGetCommentsUseCase().invoke(ocafeProfileLookupModel0, new CommentPagingInfoRequestModel(s));
                if(z) {
                    h0 = ocafeProfileCommentsViewModel0.ignoreCommonError(h0);
                }
                return ocafeProfileCommentsViewModel0.mapToErrorIfSuccess(ocafeProfileCommentsViewModel0.mapData(h0, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.2(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.l.Companion)), new p(1), new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel.fetchComments.1.1.4(null));
            }

            private static final Object invokeSuspend$lambda$2$from(k k0, UserCommentsModel userCommentsModel0, kotlin.coroutines.d d0) {
                return k0.from(userCommentsModel0);
            }

            private static final boolean invokeSuspend$lambda$2$lambda$1(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.l l0) {
                return l0.getUserComments().isEmpty();
            }

            private static final n invokeSuspend$lambda$3(j j0) {
                return j0.getCommentItems();
            }
        }, 1, null);
    }

    public static void fetchComments$default(OcafeProfileCommentsViewModel ocafeProfileCommentsViewModel0, OcafeProfileLookupModel ocafeProfileLookupModel0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        ocafeProfileCommentsViewModel0.fetchComments(ocafeProfileLookupModel0, z);
    }

    public final c getGetCommentCountUseCase() {
        return this.s;
    }

    public final d getGetCommentsUseCase() {
        return this.r;
    }

    public final void refresh(OcafeProfileLookupModel ocafeProfileLookupModel0) {
        A.checkNotNullParameter(ocafeProfileLookupModel0, "profileLookup");
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new net.daum.android.cafe.activity.select.fragment.adapter.type.a(26, this, ocafeProfileLookupModel0), 1, null), new OcafeProfileCommentsViewModel.fetchCommentCount.2(null)));
        this.fetchComments(ocafeProfileLookupModel0, true);
    }
}

