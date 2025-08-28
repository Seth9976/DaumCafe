package net.daum.android.cafe.activity.articleview.article;

import U7.l;
import Yb.f;
import Yb.g;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.U;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.article.ArticlePageInfo;
import od.h;
import od.i;
import od.j;
import od.k;

public final class d implements l {
    public final int b;
    public final Object c;

    public d(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((List)object0), "it");
                ((ArticleViewFragment)object1).m().attachImage(((String)((List)object0).get(0)));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((od.l)object0), "action");
                if(((od.l)object0) instanceof k) {
                    ((ArticleViewFragment)object1).n().visitCafe();
                }
                else if(((od.l)object0) instanceof j) {
                    ((ArticleViewFragment)object1).n().showShareDialog();
                }
                else if(((od.l)object0) instanceof h) {
                    ((ArticleViewFragment)object1).n().showMoreDialog();
                }
                ((ArticleViewFragment)object1).getMainTabBarController().toggleOrGone(A.areEqual(((od.l)object0), i.INSTANCE));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((B)object0), "it");
                ArticleData articleData0 = new ArticleData(new ArticlePageInfo(((ArticleMeta)((ArticleViewFragment)object1).requireParcelable("ARTICLE_META", ArticleMeta.class))));
                ArticleViewType articleViewType0 = (ArticleViewType)((ArticleViewFragment)object1).q.getValue();
                String s = ((ArticleViewFragment)object1).requireArguments().getString("GRPID", "");
                A.checkNotNullExpressionValue(s, "getString(...)");
                return ((U)(((B)object0))).create(articleData0, articleViewType0, s);
            }
            case 3: {
                A.checkNotNullParameter(((g)object0), "it");
                ArticleViewModel.loadArticle$default(((ArticleViewFragment)object1).n(), false, 1, null);
                return L.INSTANCE;
            }
            default: {
                return net.daum.android.cafe.activity.articleview.article.ArticleViewModel.collectLoginState.1.1.invokeSuspend$lambda$0(((f)object1), ((ArticleViewUiState)object0));
            }
        }
    }
}

