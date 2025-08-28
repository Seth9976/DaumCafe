package net.daum.android.cafe.activity.profile;

import Pa.g;
import U7.l;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.profile.state.LoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.profile.Follow;
import net.daum.android.cafe.model.profile.FollowResult;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class ProfileFollowingViewModel extends D0 {
    public static final int $stable = 8;
    public final r0 e;
    public final g f;
    public final d g;
    public final d h;
    public final X i;
    public final X j;
    public final d k;
    public final d l;
    public final X m;
    public final X n;
    public final AtomicInteger o;

    public ProfileFollowingViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.e = r00;
        this.f = new g();
        d d0 = new d();
        this.g = d0;
        this.h = d0;
        X x0 = new X();
        this.i = x0;
        this.j = x0;
        d d1 = new d();
        this.k = d1;
        this.l = d1;
        X x1 = new X();
        this.m = x1;
        this.n = x1;
        this.o = new AtomicInteger();
        this.loadInit();
    }

    public static final void access$handleInitError(ProfileFollowingViewModel profileFollowingViewModel0, Throwable throwable0) {
        profileFollowingViewModel0.g.setValue(LoadingStatus.LoadInitError);
        if(throwable0 instanceof NestedCafeException && A.areEqual("20005", ((NestedCafeException)throwable0).getNestException().getResultCode())) {
            profileFollowingViewModel0.k.call();
        }
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        profileFollowingViewModel0.m.setValue(errorLayoutType0);
        profileFollowingViewModel0.o.set(0);
    }

    public static final void access$handleInitFollowingList(ProfileFollowingViewModel profileFollowingViewModel0, FollowResult followResult0) {
        profileFollowingViewModel0.getClass();
        X x0 = profileFollowingViewModel0.m;
        AtomicInteger atomicInteger0 = profileFollowingViewModel0.o;
        d d0 = profileFollowingViewModel0.g;
        if(!followResult0.getFollowList().isEmpty()) {
            d0.setValue(LoadingStatus.Idle);
            atomicInteger0.set(followResult0.getFollowListCnt());
            profileFollowingViewModel0.i.setValue(followResult0.getFollowList());
            x0.setValue(null);
            return;
        }
        d0.setValue(LoadingStatus.LoadInitError);
        x0.setValue(ErrorLayoutType.EMPTY_FOLLOWING);
        atomicInteger0.set(0);
    }

    public static final void access$handleMoreFollowingList(ProfileFollowingViewModel profileFollowingViewModel0, FollowResult followResult0) {
        profileFollowingViewModel0.g.setValue(LoadingStatus.Idle);
        profileFollowingViewModel0.o.set(followResult0.getFollowListCnt());
        List list0 = B.join(((List)profileFollowingViewModel0.i.getValue()), followResult0.getFollowList());
        profileFollowingViewModel0.i.setValue(list0);
    }

    public final S getErrorLiveData() {
        return this.n;
    }

    public final int getFollowListCnt() {
        return this.o.get();
    }

    public final S getFollowingListLiveData() {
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
        return this.l;
    }

    public final void loadInit() {
        this.g.setValue(LoadingStatus.LoadInit);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileFollowingViewModel.loadInit.1 profileFollowingViewModel$loadInit$10 = new l() {
            {
                super(1, object0, ProfileFollowingViewModel.class, "handleInitFollowingList", "handleInitFollowingList(Lnet/daum/android/cafe/model/profile/FollowResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FollowResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(FollowResult followResult0) {
                A.checkNotNullParameter(followResult0, "p0");
                ProfileFollowingViewModel.access$handleInitFollowingList(((ProfileFollowingViewModel)this.receiver), followResult0);
            }
        };
        net.daum.android.cafe.activity.profile.ProfileFollowingViewModel.loadInit.2 profileFollowingViewModel$loadInit$20 = new l() {
            {
                super(1, object0, ProfileFollowingViewModel.class, "handleInitError", "handleInitError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                ProfileFollowingViewModel.access$handleInitError(((ProfileFollowingViewModel)this.receiver), throwable0);
            }
        };
        this.f.loadFollowingList(profileModel0, profileFollowingViewModel$loadInit$10, profileFollowingViewModel$loadInit$20, true);
    }

    public final void loadMore() {
        this.g.setValue(LoadingStatus.LoadMore);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileFollowingViewModel.loadMore.1 profileFollowingViewModel$loadMore$10 = new l() {
            {
                super(1, object0, ProfileFollowingViewModel.class, "handleMoreFollowingList", "handleMoreFollowingList(Lnet/daum/android/cafe/model/profile/FollowResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FollowResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(FollowResult followResult0) {
                A.checkNotNullParameter(followResult0, "p0");
                ProfileFollowingViewModel.access$handleMoreFollowingList(((ProfileFollowingViewModel)this.receiver), followResult0);
            }
        };
        o o0 = new o(this, 15);
        g.loadFollowingList$default(this.f, profileModel0, profileFollowingViewModel$loadMore$10, o0, false, 8, null);
    }

    public final void removeOrUpdate(net.daum.android.cafe.favorite.d d0) {
        A.checkNotNullParameter(d0, "info");
        List list0 = (List)this.j.getValue();
        if(list0 == null) {
            return;
        }
        Object object0 = null;
        for(Object object1: list0) {
            if(A.areEqual(((Follow)object1).getUserid(), d0.getUserId())) {
                object0 = object1;
                break;
            }
        }
        if(((Follow)object0) == null) {
            return;
        }
        boolean z = d0.getAfterState().isFavorite();
        X x0 = this.i;
        if(!z) {
            if(this.o.getAndDecrement() > 1) {
                List list1 = s0.toMutableList(list0);
                list1.remove(((Follow)object0));
                x0.setValue(list1);
                return;
            }
            x0.setValue(h0.emptyList());
            this.m.setValue(ErrorLayoutType.EMPTY_FOLLOWING);
            return;
        }
        FavoriteState favoriteState0 = d0.getAfterState();
        Integer integer0 = B.indexOfOrNull(list0, ((Follow)object0));
        if(integer0 != null) {
            List list2 = s0.toMutableList(list0);
            Follow follow0 = Follow.copy$default(((Follow)object0), null, null, null, null, null, null, null, null, null, null, null, null, false, 0x1FFF, null);
            follow0.setFavoriteState(favoriteState0);
            list2.set(((int)integer0), follow0);
            x0.setValue(list2);
        }
    }

    public final void setProfileModel(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "value");
        this.e.set("PROFILE_MODEL", profileModel0);
    }
}

