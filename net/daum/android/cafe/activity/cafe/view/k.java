package net.daum.android.cafe.activity.cafe.view;

import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.PendingJoinActivity;
import net.daum.android.cafe.model.JoinWaiters;

public final class k {
    public final PendingJoinActivity a;
    public TextView b;

    public k(PendingJoinActivity pendingJoinActivity0) {
        super();
        this.a = pendingJoinActivity0;
    }

    public void afterSetContentView() {
        this.b = (TextView)this.a.findViewById(T0.activity_pending_join_text_member_number);
    }

    public static k getInstance(PendingJoinActivity pendingJoinActivity0) {
        return new k(pendingJoinActivity0);
    }

    public void update(JoinWaiters joinWaiters0) {
        this.b.setText(Integer.toString(joinWaiters0.getTotalSize()));
    }
}

