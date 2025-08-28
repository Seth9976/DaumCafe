package net.daum.android.cafe.activity.cafe.home;

import net.daum.android.cafe.activity.cafe.home.base.CafeHomeEventType;
import v9.s;

public final class y implements s {
    public final FanCafeHomeDelegate a;

    public y(FanCafeHomeDelegate fanCafeHomeDelegate0) {
        super();
        this.a = fanCafeHomeDelegate0;
    }

    @Override  // v9.s
    public void collapse() {
        this.a.setExpand(false);
    }

    @Override  // v9.s
    public void expand() {
        this.a.setExpand(true);
    }

    @Override  // v9.s
    public void reachLimitedHeartCount() {
        FanCafeHomeDelegate.access$getCafeHomeViewModel(this.a).setEvent(CafeHomeEventType.ReachLimitedHeartCount);
    }
}

