package net.daum.android.cafe.activity.setting.history.article;

import androidx.activity.G;

public final class c extends G {
    public final HistoryArticleFragment a;

    public c(HistoryArticleFragment historyArticleFragment0) {
        this.a = historyArticleFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        HistoryArticleFragment.access$closeFragment(this.a);
    }
}

