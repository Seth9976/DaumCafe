package net.daum.android.cafe.activity.cafe.articlelist;

import G1.p;
import j9.a;
import k9.d;
import net.daum.android.cafe.util.setting.SettingManager;

public final class u implements a {
    public final ArticleListFragment a;

    public u(ArticleListFragment articleListFragment0) {
        super();
        this.a = articleListFragment0;
    }

    @Override  // j9.a
    public void onBackPressed() {
        this.a.j();
    }

    @Override  // j9.a
    public void onClearHeadContent() {
        this.a.n().onClearHeadContent();
    }

    @Override  // j9.a
    public void onRequestArticlesWith(String s, String s1) {
        this.a.n().onChangedHeadContent(s, s1);
    }

    @Override  // j9.a
    public void onRequestMore() {
        this.a.n().loadMore();
    }

    @Override  // j9.a
    public void onRequestRefresh() {
        ArticleListFragment articleListFragment0 = this.a;
        p p0 = articleListFragment0.z;
        if(p0 != null) {
            p0.setRefreshing(true);
        }
        articleListFragment0.n().loadInit();
    }

    @Override  // j9.a
    public void setNoticeHidden(boolean z) {
        SettingManager.setHideNoticeSetting(z);
        ArticleListFragment articleListFragment0 = this.a;
        d d0 = articleListFragment0.C;
        if(d0 != null) {
            d0.setNoticeHidden(z);
        }
        articleListFragment0.s.setNoticeHidden(z);
    }
}

