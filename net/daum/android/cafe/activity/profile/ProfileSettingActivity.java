package net.daum.android.cafe.activity.profile;

import Na.c;
import Oa.b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.photo.m;
import net.daum.android.cafe.activity.profile.view.i;
import net.daum.android.cafe.uploader.UploadContentType;

public class ProfileSettingActivity extends a {
    public String r;
    public String s;
    public i t;
    public b u;
    public c v;

    public ProfileSettingActivity() {
        super();
    }

    public void deletePhoto() {
        this.v.deleteProfileImage(this.r);
    }

    public String getGrpcode() {
        return this.r;
    }

    public b getMediator() {
        return this.u;
    }

    public String getUserid() {
        return this.s;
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

    public static b0 intent(Context context0) {
        return new b0(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1 && v == RequestCode.GET_PHOTO.getCode()) {
            try {
                String s = (String)intent0.getStringArrayListExtra("RESULT").get(0);
                this.v.setSkipLoadProfileOnce(true);
                this.v.updateProfileImage(this.r, s);
            }
            catch(Exception unused_ex) {
                Toast.makeText(this, Z0.ResizePhotoException_attach_fail, 0).show();
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        this.h();
        this.u = b.getInstance();
        this.t = i.getInstance(this);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_profile_setting);
        this.t.afterSetContentView();
        this.v = new c(this, new Y(this));
        this.u.setOnUpdateProfileFollowAbleListener(new Z(this));
        this.u.setOnRequestChangeUserInfoOpenLevelListener(new a0(this));
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onResume() {
        super.onResume();
        if(!this.v.isSkipLoadProfileOnce()) {
            this.v.loadProfile(this.r, this.s, false);
        }
    }

    @Override  // android.app.Activity
    public void setIntent(Intent intent0) {
        super.setIntent(intent0);
        this.h();
    }

    public void startGetProfilePhoto() {
        m.builder().cropRatio(0.0f).needUpload(this.r, UploadContentType.CAFE_IMAGE, "userProfile").startActivity(this, RequestCode.GET_PHOTO.getCode());
    }
}

