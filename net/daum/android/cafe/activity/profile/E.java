package net.daum.android.cafe.activity.profile;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.profile.view.H;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.favorite.d;
import net.daum.android.cafe.model.profile.Member;

public final class e implements H {
    public final ProfileActivity a;

    public e(ProfileActivity profileActivity0) {
        super();
        this.a = profileActivity0;
    }

    @Override  // net.daum.android.cafe.activity.profile.view.H
    public void onClickFavorite(d d0) {
        A.checkNotNullParameter(d0, "friend");
        ProfileActivity.access$updateFavoriteState(this.a, d0);
    }

    @Override  // net.daum.android.cafe.activity.profile.view.H
    public void onClickImage(Member member0) {
        A.checkNotNullParameter(member0, "member");
        ProfileActivity.access$startImageViewerActivity(this.a, member0);
    }

    @Override  // net.daum.android.cafe.activity.profile.view.H
    public void onClickSetting(Member member0) {
        A.checkNotNullParameter(member0, "member");
        ProfileActivity.access$startProfileSettingActivity(this.a, member0);
        t.click$default(Section.cafe, Page.member_profile, Layer.member_edit_btn, null, null, null, 56, null);
    }
}

