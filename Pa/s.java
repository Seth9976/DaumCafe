package pa;

import qa.g;
import ta.d;

public final class s implements d {
    public final u a;
    public final g b;

    public s(u u0, g g0) {
        super();
        this.a = u0;
        this.b = g0;
    }

    @Override  // ta.d
    public void onClickDeleteFromMyFeed() {
        ((net.daum.android.cafe.activity.myfeed.subscribe.s)u.access$getOnClickListener$p(this.a)).onDeleteFromMyFeedClicked(this.b);
    }

    @Override  // ta.d
    public void onClickUnsubscribe() {
        g g0 = this.b;
        u u0 = this.a;
        switch(r.$EnumSwitchMapping$0[g0.getType().ordinal()]) {
            case 1: {
                ((net.daum.android.cafe.activity.myfeed.subscribe.s)u.access$getOnClickListener$p(u0)).onUnsubscribeHotpleClicked(g0.getGrpId(), g0.getFldId());
                return;
            }
            case 2: {
                ((net.daum.android.cafe.activity.myfeed.subscribe.s)u.access$getOnClickListener$p(u0)).onUnsubscribeBoardClicked(g0.getGrpCode(), g0.getFldId());
                return;
            }
            case 3: {
                ((net.daum.android.cafe.activity.myfeed.subscribe.s)u.access$getOnClickListener$p(u0)).onUnsubscribeFriendClicked(g0.getGrpCode(), g0.getUserId());
            }
        }
    }
}

