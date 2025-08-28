package pa;

import net.daum.android.cafe.activity.myfeed.subscribe.s;
import qa.g;
import ta.h;

public final class t implements h {
    public final u a;
    public final g b;

    public t(u u0, g g0) {
        super();
        this.a = u0;
        this.b = g0;
    }

    @Override  // ta.h
    public void onClickDeleteFromMyFeed() {
        ((s)u.access$getOnClickListener$p(this.a)).onDeleteFromMyFeedClicked(this.b);
    }

    @Override  // ta.h
    public void onClickUnsubscribeFromAllBoard() {
        String s = this.b.getKeywordAllFldId();
        ((s)u.access$getOnClickListener$p(this.a)).onUnsubscribeKeywordClicked(this.b.getGrpId(), s, this.b.getKeyword());
    }

    @Override  // ta.h
    public void onClickUnsubscribeFromBoard() {
        String s = this.b.getKeywordFldId();
        ((s)u.access$getOnClickListener$p(this.a)).onUnsubscribeKeywordClicked(this.b.getGrpId(), s, this.b.getKeyword());
    }
}

