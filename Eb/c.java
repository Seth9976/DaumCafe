package eb;

import net.daum.android.cafe.activity.setting.g0;

public final class c {
    public b a;

    public static c getInstance() {
        return a.a;
    }

    public void notifyReceiveNewMessage() {
        b b0 = this.a;
        if(b0 != null) {
            ((g0)b0).onReceiveNewMessage();
        }
    }

    public void registerPushHandler(b b0) {
        __monitor_enter(this);
        this.a = b0;
        __monitor_exit(this);
    }

    public void unregisterPushHandler() {
        __monitor_enter(this);
        this.a = null;
        __monitor_exit(this);
    }
}

