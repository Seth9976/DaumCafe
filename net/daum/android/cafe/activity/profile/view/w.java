package net.daum.android.cafe.activity.profile.view;

import Ab.b;
import Ab.c;
import Ea.d;
import U7.l;
import com.kakao.keditor.widget.extention.a;
import g9.e;
import kotlin.L;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.ProfileSettingActivity;
import xd.m;

public final class w implements l {
    public final int b;
    public final z c;

    public w(z z0, int v) {
        this.b = v;
        this.c = z0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                z z0 = this.c;
                ProfileSettingActivity profileSettingActivity1 = z0.a;
                if(!z0.e.isGroupMailReceivable() && ((Boolean)object0).booleanValue()) {
                    new m(profileSettingActivity1).setTitle(Z0.ProfileSetting_alert_mail_only_send_to_daummail).setPositiveButton(Z0.ok, new e(29)).show();
                    z0.b.setChecked(false);
                    return L.INSTANCE;
                }
                z0.e.setMailrcvyn((((Boolean)object0).booleanValue() ? "Y" : "N"));
                profileSettingActivity1.getMediator().onRequestChangeUserInfoOpen(z0.e);
                return L.INSTANCE;
            }
            case 1: {
                this.c.e.setMsgrcvyn((((Boolean)object0).booleanValue() ? "Y" : "N"));
                this.c.a.getMediator().onRequestChangeUserInfoOpen(this.c.e);
                return L.INSTANCE;
            }
            default: {
                this.c.getClass();
                d d0 = new d(this.c, 10);
                a a0 = new a(14, this.c, ((Boolean)object0));
                ProfileSettingActivity profileSettingActivity0 = this.c.a;
                if(((Boolean)object0).booleanValue()) {
                    new m(profileSettingActivity0).setTitle(Z0.ProfileSetting_alert_talk_gift_on_title).setPositiveButton(Z0.ok, new x(d0, 1)).setCancelable(false).show();
                    return L.INSTANCE;
                }
                new m(profileSettingActivity0).setTitle(Z0.ProfileSetting_alert_talk_gift_off_title).setMessage(Z0.ProfileSetting_alert_talk_gift_off_description).setPositiveButton(Z0.ok, new x(d0, 0)).setNegativeButton(Z0.cancel, new b(a0, 19)).setOnCancelListener(new c(a0, 4)).show();
                return L.INSTANCE;
            }
        }
    }
}

