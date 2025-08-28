package net.daum.android.cafe.push;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class o {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public o(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = new Intent(context0, NotificationManageReceiver.class);
    }

    public final Intent build() {
        return this.b;
    }

    public final Context getContext() {
        return this.a;
    }

    public final o setActionCancel() {
        String s = this.a.getString(Z0.action_notification_cancel);
        this.b.setAction(s);
        return this;
    }

    public final o setNotificationId(int v) {
        this.b.putExtra("NOTIFICATION_ID", v);
        return this;
    }
}

