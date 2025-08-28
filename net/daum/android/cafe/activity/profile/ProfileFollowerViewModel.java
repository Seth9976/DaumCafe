package net.daum.android.cafe.activity.profile;

import Pa.f;
import U7.l;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.profile.state.LoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.profile.Follow;
import net.daum.android.cafe.model.profile.FollowResult;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class ProfileFollowerViewModel extends D0 {
    public static final int $stable = 8;
    public final r0 e;
    public final f f;
    public final d g;
    public final d h;
    public final X i;
    public final X j;
    public final d k;
    public final d l;
    public final d m;
    public final d n;
    public final d o;
    public final d p;
    public final X q;
    public final X r;
    public final AtomicInteger s;

    public ProfileFollowerViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.e = r00;
        this.f = new f();
        d d0 = new d();
        this.g = d0;
        this.h = d0;
        X x0 = new X();
        this.i = x0;
        this.j = x0;
        d d1 = new d();
        this.k = d1;
        this.l = d1;
        d d2 = new d();
        this.m = d2;
        this.n = d2;
        d d3 = new d();
        this.o = d3;
        this.p = d3;
        X x1 = new X();
        this.q = x1;
        this.r = x1;
        this.s = new AtomicInteger();
        this.loadInit();
    }

    public static final void access$handleDeleteError(ProfileFollowerViewModel profileFollowerViewModel0, Throwable throwable0) {
        profileFollowerViewModel0.m.setValue(Boolean.FALSE);
        if(throwable0 instanceof NestedCafeException && A.areEqual("20005", ((NestedCafeException)throwable0).getNestException().getResultCode())) {
            profileFollowerViewModel0.o.call();
        }
    }

    public static final void access$handleInitError(ProfileFollowerViewModel profileFollowerViewModel0, Throwable throwable0) {
        profileFollowerViewModel0.g.setValue(LoadingStatus.LoadInitError);
        if(throwable0 instanceof NestedCafeException && A.areEqual("20005", ((NestedCafeException)throwable0).getNestException().getResultCode())) {
            profileFollowerViewModel0.o.call();
        }
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        profileFollowerViewModel0.q.setValue(errorLayoutType0);
        profileFollowerViewModel0.s.set(0);
    }

    public static final void access$handleInitFollowerList(ProfileFollowerViewModel profileFollowerViewModel0, FollowResult followResult0) {
        profileFollowerViewModel0.getClass();
        X x0 = profileFollowerViewModel0.q;
        AtomicInteger atomicInteger0 = profileFollowerViewModel0.s;
        d d0 = profileFollowerViewModel0.g;
        if(!followResult0.getFollowList().isEmpty()) {
            d0.setValue(LoadingStatus.Idle);
            atomicInteger0.set(followResult0.getFollowListCnt());
            profileFollowerViewModel0.i.setValue(followResult0.getFollowList());
            x0.setValue(null);
            return;
        }
        d0.setValue(LoadingStatus.LoadInitError);
        x0.setValue(ErrorLayoutType.EMPTY_FOLLOWER);
        atomicInteger0.set(0);
    }

    public static final void access$handleMoreFollowerList(ProfileFollowerViewModel profileFollowerViewModel0, FollowResult followResult0) {
        profileFollowerViewModel0.g.setValue(LoadingStatus.Idle);
        profileFollowerViewModel0.s.set(followResult0.getFollowListCnt());
        List list0 = B.join(((List)profileFollowerViewModel0.i.getValue()), followResult0.getFollowList());
        profileFollowerViewModel0.i.setValue(list0);
    }

    public final void deleteFollower(Follow follow0) {
        A.checkNotNullParameter(follow0, "follow");
        this.m.setValue(Boolean.TRUE);
        J j0 = new J(this, follow0, 1);
        net.daum.android.cafe.activity.profile.ProfileFollowerViewModel.deleteFollower.2 profileFollowerViewModel$deleteFollower$20 = new l() {
            {
                super(1, object0, ProfileFollowerViewModel.class, "handleDeleteError", "handleDeleteError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                ProfileFollowerViewModel.access$handleDeleteError(((ProfileFollowerViewModel)this.receiver), throwable0);
            }
        };
        this.f.deleteFollower(follow0.getGrpcode(), follow0.getUserid(), j0, profileFollowerViewModel$deleteFollower$20);
    }

    public final S getDeleteFollowerEvent() {
        return this.l;
    }

    public final S getErrorLiveData() {
        return this.r;
    }

    public final int getFollowListCnt() {
        return this.s.get();
    }

    public final S getFollowerListLiveData() {
        return this.j;
    }

    public final S getLoadingEvent() {
        return this.h;
    }

    public final ProfileModel getProfileModel() {
        Object object0 = this.e.get("PROFILE_MODEL");
        A.checkNotNull(object0);
        return (ProfileModel)object0;
    }

    public final S getShowErrorDialogEvent() {
        return this.p;
    }

    public final S getShowProgressDialogEvent() {
        return this.n;
    }

    public final void loadInit() {
        this.g.setValue(LoadingStatus.LoadInit);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileFollowerViewModel.loadInit.1 profileFollowerViewModel$loadInit$10 = new l() {
            {
                super(1, object0, ProfileFollowerViewModel.class, "handleInitFollowerList", "handleInitFollowerList(Lnet/daum/android/cafe/model/profile/FollowResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FollowResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(FollowResult followResult0) {
                A.checkNotNullParameter(followResult0, "p0");
                ProfileFollowerViewModel.access$handleInitFollowerList(((ProfileFollowerViewModel)this.receiver), followResult0);
            }
        };
        net.daum.android.cafe.activity.profile.ProfileFollowerViewModel.loadInit.2 profileFollowerViewModel$loadInit$20 = new l() {
            {
                super(1, object0, ProfileFollowerViewModel.class, "handleInitError", "handleInitError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                ProfileFollowerViewModel.access$handleInitError(((ProfileFollowerViewModel)this.receiver), throwable0);
            }
        };
        this.f.loadFollowerList(profileModel0, profileFollowerViewModel$loadInit$10, profileFollowerViewModel$loadInit$20, true);
    }

    public final void loadMore() {
        this.g.setValue(LoadingStatus.LoadMore);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileFollowerViewModel.loadMore.1 profileFollowerViewModel$loadMore$10 = new l() {
            {
                super(1, object0, ProfileFollowerViewModel.class, "handleMoreFollowerList", "handleMoreFollowerList(Lnet/daum/android/cafe/model/profile/FollowResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FollowResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(FollowResult followResult0) {
                A.checkNotNullParameter(followResult0, "p0");
                ProfileFollowerViewModel.access$handleMoreFollowerList(((ProfileFollowerViewModel)this.receiver), followResult0);
            }
        };
        o o0 = new o(this, 14);
        f.loadFollowerList$default(this.f, profileModel0, profileFollowerViewModel$loadMore$10, o0, false, 8, null);
    }

    public final void setProfileModel(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "value");
        this.e.set("PROFILE_MODEL", profileModel0);
    }
}

