package net.daum.android.cafe.push;

import M7.e;
import android.service.notification.StatusBarNotification;
import java.util.Comparator;

public final class d implements Comparator {
    public d() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((StatusBarNotification)object1).getPostTime(), ((StatusBarNotification)object0).getPostTime());
    }
}

