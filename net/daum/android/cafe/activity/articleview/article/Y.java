package net.daum.android.cafe.activity.articleview.article;

import U7.l;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.AppStateSender;

public final class y implements l {
    public final int b;
    public final String c;
    public final ArticleViewModel d;

    public y(String s, ArticleViewModel articleViewModel0, int v) {
        this.b = v;
        this.c = s;
        this.d = articleViewModel0;
        super();
    }

    public y(ArticleViewModel articleViewModel0, String s, int v) {
        this.b = v;
        this.d = articleViewModel0;
        this.c = s;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ArticleViewModel articleViewModel0 = this.d;
        String s = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article1 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article1 == null) {
                    return L.INSTANCE;
                }
                Comment comment1 = ((ArticleViewUiState)object0).getArticleData().getComment(s);
                if(comment1 == null) {
                    return L.INSTANCE;
                }
                List list0 = ((ArticleViewUiState)object0).getArticleData().getComments();
                A.checkNotNullExpressionValue(list0, "getComments(...)");
                articleViewModel0.setEvent(new O(article1, comment1, list0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article2 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article2 == null) {
                    return L.INSTANCE;
                }
                Comment comment2 = ((ArticleViewUiState)object0).getArticleData().getComment(s);
                if(comment2 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new U(article2, comment2));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article3 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article3 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new M(article3, s));
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article4 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article4 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.getClass();
                List list1 = article4.getImageList();
                if(list1 != null) {
                    int v = list1.size();
                    if(v > 100) {
                        StringBuilder stringBuilder0 = a.w("grpCode:", article4.getGrpcode(), ":fldid:", article4.getFldid(), ":dataid:");
                        stringBuilder0.append(article4.getDataidToString());
                        stringBuilder0.append(":imagelength:");
                        stringBuilder0.append(v);
                        AppStateSender.sendLog("ARTICLE_IMAGE_SIZE", stringBuilder0.toString());
                    }
                }
                articleViewModel0.setEvent(new N(s, article4));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "it");
                Article article0 = ((ArticleViewUiState)object0).getArticleData().getArticle();
                if(article0 == null) {
                    return L.INSTANCE;
                }
                Comment comment0 = ((ArticleViewUiState)object0).getArticleData().getComment(s);
                if(comment0 == null) {
                    return L.INSTANCE;
                }
                articleViewModel0.setEvent(new T(((ArticleViewUiState)object0).getViewType(), article0, comment0));
                return L.INSTANCE;
            }
        }
    }
}

