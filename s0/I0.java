package s0;

import android.app.Notification.BigTextStyle;
import android.os.Bundle;

public final class i0 extends I0 {
    public CharSequence e;

    public i0() {
        super();
    }

    public i0(q0 q00) {
        super();
        this.setBuilder(q00);
    }

    @Override  // s0.I0
    public final void a(Bundle bundle0) {
        super.a(bundle0);
        bundle0.remove("android.bigText");
    }

    @Override  // s0.I0
    public void addCompatExtras(Bundle bundle0) {
        super.addCompatExtras(bundle0);
    }

    @Override  // s0.I0
    public void apply(E e0) {
        Notification.BigTextStyle notification$BigTextStyle0 = new Notification.BigTextStyle(((S0)e0).getBuilder()).setBigContentTitle(this.b).bigText(this.e);
        if(this.d) {
            notification$BigTextStyle0.setSummaryText(this.c);
        }
    }

    public i0 bigText(CharSequence charSequence0) {
        this.e = q0.a(charSequence0);
        return this;
    }

    @Override  // s0.I0
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }

    @Override  // s0.I0
    public final void e(Bundle bundle0) {
        super.e(bundle0);
        this.e = bundle0.getCharSequence("android.bigText");
    }

    public i0 setBigContentTitle(CharSequence charSequence0) {
        this.b = q0.a(charSequence0);
        return this;
    }

    public i0 setSummaryText(CharSequence charSequence0) {
        this.c = q0.a(charSequence0);
        this.d = true;
        return this;
    }
}

