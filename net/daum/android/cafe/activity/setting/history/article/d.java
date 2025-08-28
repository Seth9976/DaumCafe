package net.daum.android.cafe.activity.setting.history.article;

import A7.a;
import G7.j;

public final class d implements a {
    public final int b;
    public final HistoryArticleFragment c;
    public final int d;

    public d(HistoryArticleFragment historyArticleFragment0, int v, int v1) {
        this.b = v1;
        this.c = historyArticleFragment0;
        this.d = v;
        super();
    }

    @Override  // A7.a
    public final void run() {
        if(this.b != 0) {
            HistoryArticleFragment.access$getViewModel(this.c).deleteReadArticle(this.d);
            return;
        }
        v7.a.fromAction(new d(this.c, this.d, 1)).subscribeOn(j.io()).subscribe();
    }
}

