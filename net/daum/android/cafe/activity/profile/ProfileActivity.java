package net.daum.android.cafe.activity.profile;

import Ib.u;
import Oa.a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.y;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.profile.view.D;
import net.daum.android.cafe.external.KakaoTalkGiftEventCollector;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.favorite.d;
import net.daum.android.cafe.favorite.q;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.ProfileImageViewerActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.o;

@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005*\u0001\u001B\b\u0007\u0018\u0000 72\u00020\u0001:\u000267B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0016J\r\u0010\u001A\u001A\u00020\u001BH\u0002¢\u0006\u0002\u0010\u001CJ\u0018\u0010\u001D\u001A\u00020\u00172\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!H\u0002J\b\u0010\"\u001A\u00020\u0017H\u0014J\u0010\u0010#\u001A\u00020\u00172\u0006\u0010$\u001A\u00020%H\u0002J\u0010\u0010&\u001A\u00020\u00172\u0006\u0010\'\u001A\u00020(H\u0002J\"\u0010)\u001A\u00020\u00172\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020+2\b\u0010-\u001A\u0004\u0018\u00010.H\u0014J\u0010\u0010/\u001A\u00020\u00172\u0006\u00100\u001A\u000201H\u0002J\u0018\u0010/\u001A\u00020\u00172\u0006\u00102\u001A\u0002032\u0006\u00104\u001A\u000203H\u0002J\u0010\u00105\u001A\u00020\u00172\u0006\u0010$\u001A\u00020%H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001A\u00020\u0013X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u00068"}, d2 = {"Lnet/daum/android/cafe/activity/profile/ProfileActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "mediator", "Lnet/daum/android/cafe/activity/profile/mediator/ProfileMediator;", "getMediator", "()Lnet/daum/android/cafe/activity/profile/mediator/ProfileMediator;", "mediator$delegate", "Lkotlin/Lazy;", "giftEventCollector", "Lnet/daum/android/cafe/external/KakaoTalkGiftEventCollector;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "createOnClickUserInfoListener", "net/daum/android/cafe/activity/profile/ProfileActivity$createOnClickUserInfoListener$1", "()Lnet/daum/android/cafe/activity/profile/ProfileActivity$createOnClickUserInfoListener$1;", "initViewModel", "binding", "Lnet/daum/android/cafe/databinding/ActivityProfileBinding;", "view", "Lnet/daum/android/cafe/activity/profile/view/ProfileView;", "onResume", "startProfileSettingActivity", "member", "Lnet/daum/android/cafe/model/profile/Member;", "updateFavoriteState", "info", "Lnet/daum/android/cafe/favorite/FavoriteActionInfo$Friend;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "setMyProfileResult", "profileModel", "Lnet/daum/android/cafe/model/profile/ProfileModel;", "myName", "", "myProfileImage", "startImageViewerActivity", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileActivity extends b {
    public static final int $stable;
    public final n A;
    public static final z[] B;
    public static final c Companion;
    public final ProfileActivity.special..inlined.cafeViewModels.default.1 x;
    public final l y;
    public final KakaoTalkGiftEventCollector z;

    static {
        ProfileActivity.B = new z[]{com.google.common.base.z.t(ProfileActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", 0)};
        ProfileActivity.Companion = new c(null);
        ProfileActivity.$stable = 8;
    }

    public ProfileActivity() {
        super();
        this.x = new ProfileActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        this.y = kotlin.n.lazy(new Ca.c(20));
        this.z = new KakaoTalkGiftEventCollector();
        this.A = new n(Section.cafe, Page.member_profile, null, false, false, 28, null);
    }

    public static final void access$startImageViewerActivity(ProfileActivity profileActivity0, Member member0) {
        profileActivity0.getClass();
        o o0 = ProfileImageViewerActivity.Companion;
        if(o0.notDefaultImage(member0.getProfileimage(), member0.isDefaultProfileImage())) {
            profileActivity0.startActivity(o0.newIntent(profileActivity0, new OcafeImage(member0.getProfileimage())));
        }
    }

    public static final void access$startProfileSettingActivity(ProfileActivity profileActivity0, Member member0) {
        profileActivity0.getClass();
        ProfileSettingActivity.intent(profileActivity0).grpcode(member0.getGrpcode()).userid(member0.getUserid()).startForResult(RequestCode.PROFILE_SETTING_ACTIVITY.getCode());
    }

    public static final void access$updateFavoriteState(ProfileActivity profileActivity0, d d0) {
        profileActivity0.getClass();
        new q(profileActivity0, d0, new h(profileActivity0)).execute();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final n g() {
        return this.A;
    }

    public final a getMediator() {
        return (a)this.y.getValue();
    }

    public final ProfileActivityViewModel h() {
        return (ProfileActivityViewModel)this.x.getValue(this, ProfileActivity.B[0]);
    }

    public static final net.daum.android.cafe.activity.profile.d intent(Context context0) {
        return ProfileActivity.Companion.intent(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        String s = null;
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1) {
            if(v == RequestCode.PROFILE_ACTIVITY.getCode()) {
                String s1 = intent0 == null ? null : intent0.getStringExtra("name");
                if(intent0 != null) {
                    s = intent0.getStringExtra("profileimage");
                }
                if(s1 != null && s != null) {
                    Intent intent1 = new Intent();
                    intent1.putExtra("name", s1);
                    intent1.putExtra("profileimage", s);
                    this.setResult(-1, intent1);
                }
            }
            else if(v == RequestCode.PROFILE_SETTING_ACTIVITY.getCode()) {
                this.h().loadProfile(true);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.profile.b
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        u u0 = u.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(u0, "inflate(...)");
        this.setContentView(u0.getRoot());
        D d0 = new D(this, u0, this.h(), new e(this));
        this.h().getProfileActionEvent().observe(this, new f(new Nb.f(u0, 10, this, d0)));
        this.h().getProfileModelLiveData().observe(this, new f(new Bc.c(18, d0, this)));
        this.h().getErrorLiveData().observe(this, new f(new net.daum.android.cafe.activity.cafe.home.tabs.recent.o(d0, 5)));
        this.h().getChangeRoleCodeActionEvent().observe(this, new f(new net.daum.android.cafe.activity.cafe.home.tabs.recent.o(this, 6)));
        y y0 = this.getLifecycle();
        r r0 = this.h().getGiftUiEvent();
        this.z.collect(this, y0, r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public final void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            net.daum.android.cafe.activity.a.pageView$default(this, new net.daum.android.cafe.external.tiara.c(this.h().getGrpCode(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFE, null), null, 2, null);
            this.n = false;
        }
    }
}

