package net.daum.android.cafe.activity.articleview.article;

import W8.c;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.SpamReportInfo;

public final class m extends c {
    public final Article a;

    public m(Article article0) {
        this.a = article0;
        super();
    }

    @Override  // W8.c
    public SpamReportInfo getSpamInfo() {
        return SpamReportInfo.Companion.fromArticle(this.a);
    }
}

