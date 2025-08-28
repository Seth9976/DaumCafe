package net.daum.android.cafe.activity.chat;

import I9.f;
import N9.b;
import N9.c;
import android.os.Bundle;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.util.P;

public class ChatProfileActivity extends a implements b {
    public c r;
    public net.daum.android.cafe.activity.chat.controller.a s;

    public ChatProfileActivity() {
        super();
    }

    public c getChatProfileManager() {
        if(this.r == null) {
            __monitor_enter(this);
            try {
                if(this.r == null) {
                    this.r = new c(this, this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return this.r;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_chat_profile);
        this.r = new c(this, this);
        this.s = new net.daum.android.cafe.activity.chat.controller.a(this, this.findViewById(T0.activity_chat_profile_info_layout), this.getIntent());
    }

    @Override  // N9.b
    public void onFailed(boolean z) {
        if(z) {
            this.s.showNoPermView();
            return;
        }
        P.showCafeAlertDialog(this, Z0.chat_message_request_fail, new f(this));
    }

    @Override  // N9.b
    public void onGetProfileInfo(ProfileModel profileModel0) {
        this.s.renderProfileInfo(profileModel0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onPostCreate(Bundle bundle0) {
        super.onPostCreate(bundle0);
        String s = this.getIntent().getStringExtra("GRP_CODE");
        String s1 = this.getIntent().getStringExtra("TARGET_USER_ID");
        this.s.showProfileInfo(s, s1);
    }
}

