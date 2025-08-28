package net.daum.android.cafe.activity.cafe.view;

import Gd.h;
import android.widget.LinearLayout;
import android.widget.ListView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.PendingJoinActivity;
import net.daum.android.cafe.activity.cafe.z;
import net.daum.android.cafe.model.JoinWaiters;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.list.PullDownRefreshWrapper;
import vd.b;
import vd.g;
import wd.c;

public final class j implements h {
    public final PendingJoinActivity b;
    public final b c;
    public final m d;
    public final k e;
    public LinearLayout f;
    public PullDownRefreshWrapper g;
    public ListView h;
    public LinearLayout i;
    public ErrorLayout j;
    public c k;

    public j(PendingJoinActivity pendingJoinActivity0) {
        super();
        this.b = pendingJoinActivity0;
        this.c = new b();
        this.d = m.getInstance(pendingJoinActivity0);
        this.e = k.getInstance(pendingJoinActivity0);
    }

    public void afterSetContentView() {
        this.f = (LinearLayout)this.b.findViewById(T0.cafe_layout_content);
        this.j = (ErrorLayout)this.b.findViewById(T0.activity_pending_join_error_layout);
        this.h = (ListView)this.b.findViewById(T0.activity_pending_join_list);
        this.i = (LinearLayout)this.b.findViewById(T0.activity_pending_join_layout_empty);
        this.g = (PullDownRefreshWrapper)this.b.findViewById(T0.activity_pending_join_refresh_list);
        this.d.afterSetContentView();
        this.e.afterSetContentView();
        g g0 = net.daum.android.cafe.activity.cafe.view.h.getBuilder();
        this.c.initialize(this.b, g0);
        this.h.setAdapter(this.c);
        this.g.setPullDownRefreshListListener(this);
        this.j.setOnButtonClickListener(new i(this));
    }

    public static j getInstance(PendingJoinActivity pendingJoinActivity0) {
        return new j(pendingJoinActivity0);
    }

    @Override  // Gd.h
    public void refresh() {
        c c0 = this.k;
        if(c0 != null) {
            ((z)c0).onRequestRefreshData();
        }
    }

    public void setOnRequestRefreshDataListener(c c0) {
        this.k = c0;
    }

    public void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        this.j.show(errorLayoutType0);
        this.f.setVisibility(0);
    }

    public void update(JoinWaiters joinWaiters0) {
        this.f.setVisibility(0);
        this.j.hide();
        this.e.update(joinWaiters0);
        if(joinWaiters0.getTotalSize() == 0) {
            this.i.setVisibility(0);
            this.g.setVisibility(8);
            return;
        }
        this.i.setVisibility(8);
        this.g.setVisibility(0);
        this.g.endLoading();
        this.c.clear();
        this.c.addAll(joinWaiters0.getJoinWaiter());
    }
}

