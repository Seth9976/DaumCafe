package net.daum.android.cafe.activity.setting.history.article;

import Kb.b;
import Kb.f;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;
import net.daum.android.cafe.login.LoginFacade;

public final class h {
    public static final int $stable = 8;
    public final b a;

    public h(b b0) {
        A.checkNotNullParameter(b0, "articleHistoryDao");
        super();
        this.a = b0;
    }

    public final void addArticle(ArticleHistoryItem articleHistoryItem0) {
        A.checkNotNullParameter(articleHistoryItem0, "recentArticle");
        ((f)this.a).addRecentArticle(articleHistoryItem0);
        String s = LoginFacade.INSTANCE.getUserId();
        ((f)this.a).deleteArticleByLimitCount(s);
    }

    public final void deleteArticle(long v) {
        ((f)this.a).deleteArticle(v);
    }

    public final List getArticleList() {
        String s = LoginFacade.INSTANCE.getUserId();
        return ((f)this.a).getRecentArticleList(s);
    }
}

