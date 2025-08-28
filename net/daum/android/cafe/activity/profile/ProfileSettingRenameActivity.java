package net.daum.android.cafe.activity.profile;

import Na.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.profile.view.d;
import net.daum.android.cafe.util.z;

public class ProfileSettingRenameActivity extends a {
    public String r;
    public String s;
    public d t;
    public c u;

    public ProfileSettingRenameActivity() {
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

    public static d0 intent(Context context0) {
        return new d0(context0);
    }

    public void loadProfile() {
        this.u.loadProfile(this.r, this.s, false);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        this.h();
        this.t = d.getInstance(this);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_profile_setting_rename);
        this.t.afterSetContentView();
        this.u = new c(this, new c0(this));
        this.loadProfile();
    }

    @Override  // android.app.Activity
    public void setIntent(Intent intent0) {
        super.setIntent(intent0);
        this.h();
    }

    public void updateName(String s) {
        if(z.isEmpty(s.trim())) {
            Toast.makeText(this, Z0.JoinFormFragment_no_nickname, 0).show();
            return;
        }
        if(z.isNotVailidNicknameLength(s.trim())) {
            Toast.makeText(this, Z0.ProfileSetting_short_nickname, 0).show();
            return;
        }
        this.u.updateProfileNickname(this.r, s);
    }
}

