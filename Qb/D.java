package qb;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.articleview.article.ArticleViewType;
import net.daum.android.cafe.model.Article;

public final class d {
    public d(s s0) {
        super();
    }

    public final h create(Article article0, ArticleViewType articleViewType0, String s, String s1) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(articleViewType0, "viewType");
        switch(c.$EnumSwitchMapping$0[articleViewType0.ordinal()]) {
            case 1: {
                return new e(article0);
            }
            case 2: {
                if(s == null) {
                    s = "";
                }
                if(s1 == null) {
                    s1 = "";
                }
                return new g(article0, s, s1);
            }
            case 3: {
                return new f(article0);
            }
            case 4: {
                if(s1 == null) {
                    s1 = "";
                }
                return new b(article0, s1);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

