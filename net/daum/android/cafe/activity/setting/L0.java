package net.daum.android.cafe.activity.setting;

import G7.j;
import android.content.Context;
import dc.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.setting.SettingManager;
import s0.g1;
import y7.c;

public final class l0 implements a, b0 {
    public static final int $stable = 8;
    public final m0 a;
    public final Context b;
    public int c;

    public l0(m0 m00, Context context0) {
        A.checkNotNullParameter(m00, "view");
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = m00;
        this.b = context0;
    }

    public final void a() {
        if(!LoginFacade.INSTANCE.isLoggedIn()) {
            throw new PushSelfTestable.NotLoginException();
        }
        if(!SettingManager.isPushSetting()) {
            throw new PushSelfTestable.NoPushSettingException();
        }
        if(!g1.from(this.b).areNotificationsEnabled()) {
            throw new PushSelfTestable.SystemNotificationOffException();
        }
        if(NotificationController.INSTANCE.isGeneralChannelBlocked()) {
            throw new PushSelfTestable.GeneralPushSettingException();
        }
        this.a.setTestButton();
    }

    @Override  // dc.a
    public void destroy() {
    }

    @Override  // dc.a
    public void pause() {
    }

    @Override  // dc.a
    public void resume() {
        m0 m00 = this.a;
        m00.resetViews();
        try {
            this.a();
        }
        catch(PushSelfTestable.NotLoginException unused_ex) {
            m00.showNoLoginToastMessage();
        }
        catch(PushSelfTestable.NoPushSettingException unused_ex) {
            m00.showPushOffMessage();
        }
        catch(PushSelfTestable.SystemNotificationOffException unused_ex) {
            m00.showSystemNotificationOffMessage();
        }
        catch(PushSelfTestable.GeneralPushSettingException unused_ex) {
            m00.showGeneralPushOffMessage();
        }
    }

    @Override  // net.daum.android.cafe.activity.setting.b0
    public void test(boolean z) {
        if(!z) {
            this.c = 0;
        }
        ++this.c;
        this.a.startProcess();
        v7.A.just("").subscribeOn(j.io()).map(new i0(new net.daum.android.cafe.activity.setting.a(7))).observeOn(c.mainThread()).subscribe(new F(new j0(this, 0), 3));
    }
}

