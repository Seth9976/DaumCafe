package net.daum.android.cafe.activity.articleview.article;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class z implements l {
    public final int b;
    public final ArticleViewModel c;

    public z(ArticleViewModel articleViewModel0, int v) {
        this.b = v;
        this.c = articleViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ArticleViewModel articleViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article0 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article0 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new W(article0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article1 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article1 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new S(article1));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                if(((ArticleViewUiState)object0).getArticleData().isNotEmptyStack()) {
                    ArticleMeta articleMeta0 = ((ArticleViewUiState)object0).getArticleData().popArticleMeta();
                    articleViewModel0.getClass();
                    articleViewModel0.withState(new net.daum.android.cafe.activity.articleview.article.A(articleMeta0, articleViewModel0));
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(P.INSTANCE);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article2 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article2 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new c0(article2, ((ArticleViewUiState)object0).isBookmarked()));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article3 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article3 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new Q(article3.getCopy()));
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article4 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article4 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new b0(((ArticleViewUiState)object0).getArticleMeta(), ((ArticleViewUiState)object0).getViewType(), article4));
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                if(((ArticleViewUiState)object0).getViewType().isPopular()) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new Y(((ArticleViewUiState)object0).getArticleData()));
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article5 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article5 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new f0(article5));
                return L.INSTANCE;
            }
            case 8: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article6 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article6 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new a0(((ArticleViewUiState)object0).getViewType(), article6, ((ArticleViewUiState)object0).isNightMode()));
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "$this$setState");
                Object object1 = ArticleViewUiState.copy$default(((ArticleViewUiState)object0), null, null, null, null, null, false, !((ArticleViewUiState)object0).isNightMode(), 0x3F, null);
                articleViewModel0.setEvent(new e0(((ArticleViewUiState)object1).isNightMode()));
                return object1;
            }
            case 10: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article7 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article7 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new V(article7));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                articleViewModel0.setEvent(new Z(((ArticleViewUiState)object0).getArticleMeta()));
                return L.INSTANCE;
            }
        }
    }
}

