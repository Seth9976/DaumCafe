package net.daum.android.cafe.activity.cafe.view;

import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.PendingJoinActivity;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class m {
    public final PendingJoinActivity a;
    public final l b;

    public m(PendingJoinActivity pendingJoinActivity0) {
        super();
        this.b = new l(this);
        this.a = pendingJoinActivity0;
    }

    public void afterSetContentView() {
        ((CafeLayout)this.a.findViewById(T0.cafe_layout)).setOnClickNavigationBarMenuListener(this.b);
    }

    public static m getInstance(PendingJoinActivity pendingJoinActivity0) {
        return new m(pendingJoinActivity0);
    }
}

