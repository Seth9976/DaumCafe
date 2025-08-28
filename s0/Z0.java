package s0;

import android.app.Notification.InboxStyle;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

public final class z0 extends I0 {
    public final ArrayList e;

    public z0() {
        super();
        this.e = new ArrayList();
    }

    public z0(q0 q00) {
        super();
        this.e = new ArrayList();
        this.setBuilder(q00);
    }

    @Override  // s0.I0
    public final void a(Bundle bundle0) {
        super.a(bundle0);
        bundle0.remove("android.textLines");
    }

    public z0 addLine(CharSequence charSequence0) {
        if(charSequence0 != null) {
            CharSequence charSequence1 = q0.a(charSequence0);
            this.e.add(charSequence1);
        }
        return this;
    }

    @Override  // s0.I0
    public void apply(E e0) {
        Notification.InboxStyle notification$InboxStyle0 = new Notification.InboxStyle(((S0)e0).getBuilder()).setBigContentTitle(this.b);
        if(this.d) {
            notification$InboxStyle0.setSummaryText(this.c);
        }
        for(Object object0: this.e) {
            notification$InboxStyle0.addLine(((CharSequence)object0));
        }
    }

    @Override  // s0.I0
    public final String d() {
        return "androidx.core.app.NotificationCompat$InboxStyle";
    }

    @Override  // s0.I0
    public final void e(Bundle bundle0) {
        super.e(bundle0);
        ArrayList arrayList0 = this.e;
        arrayList0.clear();
        if(bundle0.containsKey("android.textLines")) {
            Collections.addAll(arrayList0, bundle0.getCharSequenceArray("android.textLines"));
        }
    }

    public z0 setBigContentTitle(CharSequence charSequence0) {
        this.b = q0.a(charSequence0);
        return this;
    }

    public z0 setSummaryText(CharSequence charSequence0) {
        this.c = q0.a(charSequence0);
        this.d = true;
        return this;
    }
}

