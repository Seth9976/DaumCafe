package net.daum.android.cafe.activity.profile;

import Kd.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.profile.view.h;
import net.daum.android.cafe.util.z;

public class ProfileSettingResetActivity extends a {
    public String r;
    public String s;
    public c t;
    public h u;
    public Na.c v;

    public ProfileSettingResetActivity() {
        super();
    }

    public final void h() {
        Bundle bundle0 = this.getIntent().getExtras();
        if(bundle0 != null) {
            if(bundle0.containsKey("userid")) {
                this.s = (String)bundle0.get("userid");
            }
            if(bundle0.containsKey("grpcode")) {
                this.r = (String)bundle0.get("grpcode");
            }
        }
    }

    public static f0 intent(Context context0) {
        return new f0(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        this.h();
        this.u = h.getInstance(this);
        this.t = c.getInstance(this);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_profile_setting_reset);
        this.u.afterSetContentView();
        this.t.afterSetContentView();
        Na.c c0 = new Na.c(this, new e0(this));
        this.v = c0;
        c0.loadProfile(this.r, this.s, false);
    }

    public void resetProfile(String s, String s1) {
        if(z.isEmpty(s1)) {
            Toast.makeText(this, Z0.JoinFormFragment_no_nickname, 0).show();
            return;
        }
        if(z.isNotVailidNicknameLength(s1)) {
            Toast.makeText(this, Z0.ProfileSetting_short_nickname, 0).show();
            return;
        }
        if(s.equals(s1)) {
            Toast.makeText(this, Z0.MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST, 0).show();
            return;
        }
        this.v.resetProfile(this.r, s1);
    }

    @Override  // android.app.Activity
    public void setIntent(Intent intent0) {
        super.setIntent(intent0);
        this.h();
    }
}

