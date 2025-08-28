package net.daum.android.cafe.push;

import B1.d;
import androidx.room.m;
import kotlin.jvm.internal.A;

public final class j extends m {
    public final l a;

    public j(l l0) {
        this.a = l0;
        super();
    }

    @Override  // androidx.room.m
    public final String a() {
        return "INSERT OR REPLACE INTO `NotificationData` (`mId`,`notificationId`,`pushGroup`,`alert`) VALUES (nullif(?, 0),?,?,?)";
    }

    @Override  // androidx.room.m
    public void bind(d d0, Object object0) {
        A.checkNotNullParameter(d0, "statement");
        A.checkNotNullParameter(((f)object0), "entity");
        d0.bindLong(1, ((long)((f)object0).getMId()));
        d0.bindLong(2, ((long)((f)object0).getNotificationId()));
        d0.bindText(3, l.access$get__notificationDataConverters$p(this.a).getPushGroupName(((f)object0).getPushGroup()));
        d0.bindText(4, ((f)object0).getAlert());
    }
}

