package net.daum.android.cafe.v5.di;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.push.NotificationDatabase;

public final class v0 implements b {
    public final e a;

    public v0(e e0) {
        super();
        this.a = e0;
    }

    public static v0 create(e e0) {
        return new v0(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public NotificationDatabase get() {
        return v0.providesNotificationDatabase(((Context)this.a.get()));
    }

    public static NotificationDatabase providesNotificationDatabase(Context context0) {
        return (NotificationDatabase)d.checkNotNullFromProvides(s0.INSTANCE.providesNotificationDatabase(context0));
    }
}

