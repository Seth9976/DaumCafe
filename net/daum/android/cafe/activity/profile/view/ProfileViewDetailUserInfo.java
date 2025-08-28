package net.daum.android.cafe.activity.profile.view;

import Ib.x3;
import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import l9.f;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.model.profile.Profile;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0011J\u000E\u0010\u0012\u001A\u00020\u000F2\u0006\u0010\n\u001A\u00020\u000BR\u0010\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/profile/view/ProfileViewDetailUserInfo;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewListener", "Lnet/daum/android/cafe/activity/profile/view/ProfileViewDetailUserInfo$OnRequestCloseInfoViewListener;", "binding", "Lnet/daum/android/cafe/databinding/ViewProfileUserInfoBinding;", "bind", "", "profile", "Lnet/daum/android/cafe/model/profile/Profile;", "setOnUserInfoViewActionListener", "OnRequestCloseInfoViewListener", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileViewDetailUserInfo extends LinearLayout {
    public static final int $stable = 8;
    public E b;
    public final x3 c;

    public ProfileViewDetailUserInfo(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ProfileViewDetailUserInfo(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ProfileViewDetailUserInfo(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        x3 x30 = x3.inflate(LayoutInflater.from(context0), this);
        A.checkNotNullExpressionValue(x30, "inflate(...)");
        this.c = x30;
        f f0 = new f(this, 20);
        x30.closeButton.setOnClickListener(f0);
    }

    public ProfileViewDetailUserInfo(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void bind(Profile profile0) {
        A.checkNotNullParameter(profile0, "profile");
        Member member0 = profile0.getMember();
        this.c.userIdText.setText(member0.getEmail());
        A.checkNotNullExpressionValue(this.c.saLayout, "saLayout");
        String s = member0.getSexNage();
        int v = s != null && s.length() > 0 ? 0 : 8;
        this.c.saLayout.setVisibility(v);
        this.c.saText.setText((member0.getSexNage() == null ? "" : member0.getSexNage()));
        this.c.homeVisitCntText.setText(member0.getHomeVisitCnt());
        this.c.regdtText.setText(member0.getRegdt());
        this.c.lastcntdtText.setText(member0.getLastcntdt());
        Context context0 = this.getContext();
        int v1 = Z0.ProfileViewUserInfo_table_header_tot_cnt;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(profile0.getTotalArticleCnt());
        Spanned spanned0 = z.getTemplateMessage(context0, v1, new String[]{stringBuilder0.toString()});
        this.c.totArticleCntText.setText(spanned0);
        Context context1 = this.getContext();
        int v2 = Z0.ProfileViewUserInfo_table_header_tot_cnt;
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append(profile0.getTotalCommentCnt());
        Spanned spanned1 = z.getTemplateMessage(context1, v2, new String[]{stringBuilder1.toString()});
        this.c.totCommentCntText.setText(spanned1);
    }

    public final void setOnUserInfoViewActionListener(E e0) {
        A.checkNotNullParameter(e0, "viewListener");
        this.b = e0;
    }
}

