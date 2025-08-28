package net.daum.android.cafe.activity.profile;

import Gc.g;
import La.f;
import La.n;
import La.q;
import La.t;
import La.w;
import Pa.h;
import S9.c;
import U7.p;
import ac.d;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.profile.entity.ProfileFriendTab;
import net.daum.android.cafe.activity.profile.entity.ProfileTab;
import net.daum.android.cafe.external.j;
import net.daum.android.cafe.model.profile.GiftSchemeResult;
import net.daum.android.cafe.model.profile.Profile;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@Metadata(d1 = {"\u0000\u00C6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\u000E\u0010D\u001A\u00020E2\u0006\u0010F\u001A\u00020GJ\u0010\u0010H\u001A\u00020E2\u0006\u0010I\u001A\u00020JH\u0002J\u0010\u0010K\u001A\u00020E2\b\b\u0002\u0010L\u001A\u00020GJ\u0006\u0010M\u001A\u00020EJ\u0016\u0010N\u001A\u00020E2\u0006\u0010\u0011\u001A\u00020\u000E2\u0006\u0010O\u001A\u00020\u000EJ\u0016\u0010P\u001A\u00020E2\u0006\u0010Q\u001A\u00020R2\u0006\u0010S\u001A\u00020TJ\u0016\u0010U\u001A\u00020E2\u0006\u0010V\u001A\u00020W2\u0006\u0010X\u001A\u00020TJ\u000E\u0010Y\u001A\u00020E2\u0006\u0010Q\u001A\u00020RJ\u0010\u0010Z\u001A\u00020E2\u0006\u0010\u001F\u001A\u00020\u001AH\u0002J\u0006\u0010[\u001A\u00020\u001AJ\u0006\u0010\\\u001A\u00020]R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0011\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\n\n\u0002\u0010\u0017\u001A\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u001A0\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001A0\u001C8F\u00A2\u0006\u0006\u001A\u0004\b\u001D\u0010\u001ER\u0013\u0010\u001F\u001A\u0004\u0018\u00010\u001A8F\u00A2\u0006\u0006\u001A\u0004\b \u0010!R\u0016\u0010\"\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0019\u0010$\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001C8F\u00A2\u0006\u0006\u001A\u0004\b%\u0010\u001ER\u0014\u0010&\u001A\b\u0012\u0004\u0012\u00020(0\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010)\u001A\b\u0012\u0004\u0012\u00020(0\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\u001ER\u0014\u0010+\u001A\b\u0012\u0004\u0012\u00020,0\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010-\u001A\b\u0012\u0004\u0012\u00020,0\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010\u001ER\u0014\u0010/\u001A\b\u0012\u0004\u0012\u0002000\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u00101\u001A\b\u0012\u0004\u0012\u0002000\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010\u001ER\u0014\u00103\u001A\b\u0012\u0004\u0012\u0002040\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u00105\u001A\b\u0012\u0004\u0012\u0002040\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u0010\u001ER\u0014\u00107\u001A\b\u0012\u0004\u0012\u0002080\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u00109\u001A\b\u0012\u0004\u0012\u0002080\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u0010\u001ER\u0014\u0010;\u001A\b\u0012\u0004\u0012\u00020<0\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010=\u001A\b\u0012\u0004\u0012\u00020<0\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010\u001ER\u0017\u0010?\u001A\b\u0012\u0004\u0012\u00020A0@\u00A2\u0006\b\n\u0000\u001A\u0004\bB\u0010C\u00A8\u0006^"}, d2 = {"Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getGiftSchemeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetGiftSchemeUseCase;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetGiftSchemeUseCase;)V", "profileRepository", "Lnet/daum/android/cafe/activity/profile/repository/ProfileRepository;", "grpCode", "", "getGrpCode", "()Ljava/lang/String;", "userId", "getUserId", "dateTime", "", "getDateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "_profileModelLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lnet/daum/android/cafe/model/profile/ProfileModel;", "profileModelLiveData", "Landroidx/lifecycle/LiveData;", "getProfileModelLiveData", "()Landroidx/lifecycle/LiveData;", "profileModel", "getProfileModel", "()Lnet/daum/android/cafe/model/profile/ProfileModel;", "_errorLiveData", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "errorLiveData", "getErrorLiveData", "_profileActionEvent", "Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "Lnet/daum/android/cafe/activity/profile/entity/ProfileAction;", "profileActionEvent", "getProfileActionEvent", "_changeRoleCodeActionEvent", "Lnet/daum/android/cafe/activity/profile/entity/ChangeRoleCodeAction;", "changeRoleCodeActionEvent", "getChangeRoleCodeActionEvent", "_profileToArticleActionEvent", "Lnet/daum/android/cafe/activity/profile/entity/ProfileToArticleAction;", "profileToArticleActionEvent", "getProfileToArticleActionEvent", "_profileToCommentArticleActionEvent", "Lnet/daum/android/cafe/activity/profile/entity/ProfileToCommentArticleAction;", "profileToCommentArticleActionEvent", "getProfileToCommentArticleActionEvent", "_profileToFriendActionEvent", "Lnet/daum/android/cafe/activity/profile/entity/ProfileToFriendAction;", "profileToFriendActionEvent", "getProfileToFriendActionEvent", "_profileToBlockActionEvent", "Lnet/daum/android/cafe/activity/profile/entity/ProfileToBlockAction;", "profileToBlockActionEvent", "getProfileToBlockActionEvent", "giftUiEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/external/KakaoTalkGiftUiEvent;", "getGiftUiEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "setShowProgressLayout", "", "isShow", "", "showErrorDialog", "throwable", "", "loadProfile", "isRefresh", "setFollowable", "changeRoleCode", "roleCode", "updateTabCount", "profileTab", "Lnet/daum/android/cafe/activity/profile/entity/ProfileTab;", "tabCount", "", "updateFriendCount", "friendTab", "Lnet/daum/android/cafe/activity/profile/entity/ProfileFriendTab;", "count", "setScrollToTop", "setRefresh", "requireProfileModel", "launchGiftScheme", "Lkotlinx/coroutines/Job;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileActivityViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final d A;
    public final d B;
    public final d C;
    public final d D;
    public final d E;
    public final d F;
    public final d G;
    public final d H;
    public final d I;
    public final d J;
    public final r K;
    public final g r;
    public final h s;
    public final String t;
    public final String u;
    public final Long v;
    public final X w;
    public final X x;
    public final d y;
    public final d z;

    public ProfileActivityViewModel(r0 r00, g g0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(g0, "getGiftSchemeUseCase");
        super(null, 1, null);
        this.r = g0;
        this.s = new h();
        Object object0 = r00.get("grpcode");
        A.checkNotNull(object0);
        this.t = (String)object0;
        Object object1 = r00.get("userid");
        A.checkNotNull(object1);
        this.u = (String)object1;
        this.v = (Long)r00.get("datetime");
        this.w = r00.getLiveData("PROFILE_MODEL");
        this.x = new X();
        d d0 = new d();
        this.y = d0;
        this.z = d0;
        d d1 = new d();
        this.A = d1;
        this.B = d1;
        d d2 = new d();
        this.C = d2;
        this.D = d2;
        d d3 = new d();
        this.E = d3;
        this.F = d3;
        d d4 = new d();
        this.G = d4;
        this.H = d4;
        d d5 = new d();
        this.I = d5;
        this.J = d5;
        this.K = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        ProfileActivityViewModel.loadProfile$default(this, false, 1, null);
    }

    public final void changeRoleCode(String s, String s1) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(s1, "roleCode");
        this.setShowProgressLayout(true);
        i i0 = new i(this, 0);
        i i1 = new i(this, 1);
        this.s.changeRoleCode(this.t, s, s1, i0, i1);
    }

    public final S getChangeRoleCodeActionEvent() {
        return this.B;
    }

    public final Long getDateTime() {
        return this.v;
    }

    public final S getErrorLiveData() {
        return this.x;
    }

    public final r getGiftUiEvent() {
        return this.K;
    }

    public final String getGrpCode() {
        return this.t;
    }

    public final S getProfileActionEvent() {
        return this.z;
    }

    public final ProfileModel getProfileModel() {
        return (ProfileModel)this.w.getValue();
    }

    public final S getProfileModelLiveData() {
        return this.w;
    }

    public final S getProfileToArticleActionEvent() {
        return this.D;
    }

    public final S getProfileToBlockActionEvent() {
        return this.J;
    }

    public final S getProfileToCommentArticleActionEvent() {
        return this.F;
    }

    public final S getProfileToFriendActionEvent() {
        return this.H;
    }

    public final String getUserId() {
        return this.u;
    }

    public final N0 launchGiftScheme() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                ProfileActivityViewModel.this = profileActivityViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1(ProfileActivityViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        ProfileModel profileModel0 = ProfileActivityViewModel.this.requireProfileModel();
                        String s = profileModel0.getProfile().getMember().getUserid();
                        kotlinx.coroutines.flow.h h0 = ProfileActivityViewModel.this.r.invoke(profileModel0.getGrpid(), s);
                        kotlinx.coroutines.flow.h h1 = ProfileActivityViewModel.this.showLoading(h0);
                        net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1.1 profileActivityViewModel$launchGiftScheme$1$10 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                ProfileActivityViewModel.this = profileActivityViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1.1(ProfileActivityViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Api ocafeError$Api0 = (Api)this.L$0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        net.daum.android.cafe.external.i i0 = net.daum.android.cafe.external.i.Companion.from(ocafeError$Api0);
                                        this.L$0 = null;
                                        this.label = 1;
                                        return ProfileActivityViewModel.this.emit(ProfileActivityViewModel.this.getGiftUiEvent(), i0, this) == object1 ? object1 : O7.a.boxBoolean(true);
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return O7.a.boxBoolean(true);
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = ProfileActivityViewModel.this.onError(h1, profileActivityViewModel$launchGiftScheme$1$10);
                        net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1.2 profileActivityViewModel$launchGiftScheme$1$20 = new p(s, null) {
                            final String $receiverUserId;
                            Object L$0;
                            int label;

                            {
                                ProfileActivityViewModel.this = profileActivityViewModel0;
                                this.$receiverUserId = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1.2(ProfileActivityViewModel.this, this.$receiverUserId, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((GiftSchemeResult)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(GiftSchemeResult giftSchemeResult0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.profile.ProfileActivityViewModel.launchGiftScheme.1.2)this.create(giftSchemeResult0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                GiftSchemeResult giftSchemeResult0 = (GiftSchemeResult)this.L$0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        j j0 = new j(giftSchemeResult0, ProfileActivityViewModel.this.getGrpCode(), this.$receiverUserId);
                                        this.L$0 = null;
                                        this.label = 1;
                                        return ProfileActivityViewModel.this.emit(ProfileActivityViewModel.this.getGiftUiEvent(), j0, this) == object1 ? object1 : L.INSTANCE;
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
                        };
                        kotlinx.coroutines.flow.h h3 = ProfileActivityViewModel.this.onSuccess(h2, profileActivityViewModel$launchGiftScheme$1$20);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(ProfileActivityViewModel.this, h3, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        String s1 = (String)this.L$1;
                        ProfileModel profileModel1 = (ProfileModel)this.L$0;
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

    public final void loadProfile(boolean z) {
        this.setShowProgressLayout(true);
        c c0 = new c(this, z, 2);
        i i0 = new i(this, 2);
        net.daum.android.cafe.activity.cafe.menu.view.a a0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 6);
        this.s.getMember(this.t, this.u, "Y", this.v, c0, i0, a0);
    }

    public static void loadProfile$default(ProfileActivityViewModel profileActivityViewModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        profileActivityViewModel0.loadProfile(z);
    }

    public final ProfileModel requireProfileModel() {
        ProfileModel profileModel0 = this.getProfileModel();
        A.checkNotNull(profileModel0);
        return profileModel0;
    }

    public final void setFollowable() {
        this.setShowProgressLayout(true);
        net.daum.android.cafe.activity.profile.j j0 = new net.daum.android.cafe.activity.profile.j(this, 0);
        net.daum.android.cafe.activity.profile.j j1 = new net.daum.android.cafe.activity.profile.j(this, 1);
        this.s.modifyPrivacy(this.t, "Y", j0, j1);
    }

    public final void setScrollToTop(ProfileTab profileTab0) {
        A.checkNotNullParameter(profileTab0, "profileTab");
        switch(k.$EnumSwitchMapping$0[profileTab0.ordinal()]) {
            case 1: {
                this.C.setValue(n.INSTANCE);
                return;
            }
            case 2: {
                this.I.setValue(q.INSTANCE);
                return;
            }
            case 3: {
                this.E.setValue(t.INSTANCE);
                return;
            }
            case 4: {
                this.G.setValue(w.INSTANCE);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void setShowProgressLayout(boolean z) {
        f f0 = new f(z);
        this.y.setValue(f0);
    }

    public final void updateFriendCount(ProfileFriendTab profileFriendTab0, int v) {
        A.checkNotNullParameter(profileFriendTab0, "friendTab");
        ProfileModel profileModel0 = this.requireProfileModel();
        Profile profile0 = profileModel0.getProfile();
        switch(k.$EnumSwitchMapping$1[profileFriendTab0.ordinal()]) {
            case 1: {
                profile0.setFollowingCnt(v);
                break;
            }
            case 2: {
                profile0.setFollowerCnt(v);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        La.i i0 = new La.i(profile0.getFriendCount(), profileModel0.isFriendAndBlockTabVisible());
        this.y.setValue(i0);
    }

    public final void updateTabCount(ProfileTab profileTab0, int v) {
        A.checkNotNullParameter(profileTab0, "profileTab");
        ProfileModel profileModel0 = this.requireProfileModel();
        d d0 = this.y;
        switch(k.$EnumSwitchMapping$0[profileTab0.ordinal()]) {
            case 1: {
                profileModel0.getProfile().setArticleCnt(v);
                d0.setValue(new La.g(v));
                return;
            }
            case 2: {
                profileModel0.getProfile().setBlockCnt(v);
                d0.setValue(new La.h(v, profileModel0.isFriendAndBlockTabVisible()));
            }
        }
    }
}

