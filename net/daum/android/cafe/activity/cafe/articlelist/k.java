package net.daum.android.cafe.activity.cafe.articlelist;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class k implements View.OnClickListener {
    public final ArticleListFragment b;

    public k(ArticleListFragment articleListFragment0) {
        super();
        this.b = articleListFragment0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        int v = view0.getId();
        ArticleListFragment articleListFragment0 = this.b;
        if(v == T0.error_layout_button_back) {
            articleListFragment0.E.onBackPressed();
            return;
        }
        if(v == T0.error_layout_button_retry) {
            articleListFragment0.E.onRequestRefresh();
            return;
        }
        if(v == T0.error_layout_button_write) {
            articleListFragment0.m().onClickWrite(articleListFragment0.n().getBoardLiveDataValue());
        }
    }
}

