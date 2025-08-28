package net.daum.android.cafe.activity.setting.history.article;

import net.daum.android.cafe.Z0;

public final class e implements l {
    public final HistoryArticleFragment a;

    public e(HistoryArticleFragment historyArticleFragment0) {
        super();
        this.a = historyArticleFragment0;
    }

    @Override  // net.daum.android.cafe.activity.setting.history.article.l
    public void onClickItem(int v) {
        HistoryArticleFragment.access$getViewModel(this.a).onClickItem(v);
    }

    @Override  // net.daum.android.cafe.activity.setting.history.article.l
    public void onLongClick(int v) {
        int v1 = Z0.HistoryFragment_item_remove;
        int v2 = Z0.delete;
        d d0 = new d(this.a, v, 0);
        HistoryArticleFragment.access$showConfirm(this.a, v1, v2, d0);
    }
}

