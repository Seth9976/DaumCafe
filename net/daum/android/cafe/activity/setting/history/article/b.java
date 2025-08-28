package net.daum.android.cafe.activity.setting.history.article;

import U7.l;
import androidx.fragment.app.O;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.ArticleViewActivity;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class b implements l {
    public final int b;
    public final HistoryArticleFragment c;

    public b(HistoryArticleFragment historyArticleFragment0, int v) {
        this.b = v;
        this.c = historyArticleFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            String s = ((ArticleHistoryItem)object0).getBoardType();
            boolean z = A.areEqual(s, "OPENSEARCH");
            HistoryArticleFragment historyArticleFragment0 = this.c;
            if(z) {
                A.checkNotNull(((ArticleHistoryItem)object0));
                O o0 = historyArticleFragment0.getActivity();
                if(o0 != null) {
                    ArticleMeta articleMeta0 = new ArticleMeta(((ArticleHistoryItem)object0).getGrpcode(), ((ArticleHistoryItem)object0).getFldid(), String.valueOf(((ArticleHistoryItem)object0).getDataid()));
                    o0.startActivity(ArticleViewActivity.Companion.newIntentForSearch(o0, articleMeta0));
                    return L.INSTANCE;
                }
            }
            else if(A.areEqual(s, "POPULAR")) {
                A.checkNotNull(((ArticleHistoryItem)object0));
                O o1 = historyArticleFragment0.getActivity();
                if(o1 != null) {
                    ArticleMeta articleMeta1 = new ArticleMeta(((ArticleHistoryItem)object0).getGrpcode(), ((ArticleHistoryItem)object0).getFldid(), String.valueOf(((ArticleHistoryItem)object0).getDataid()));
                    o1.startActivity(ArticleViewActivity.Companion.newIntentForPopular(o1, articleMeta1));
                    return L.INSTANCE;
                }
            }
            else {
                A.checkNotNull(((ArticleHistoryItem)object0));
                O o2 = historyArticleFragment0.getActivity();
                if(o2 != null) {
                    String s1 = ((ArticleHistoryItem)object0).getGrpcode();
                    String s2 = ((ArticleHistoryItem)object0).getFldid();
                    String s3 = String.valueOf(((ArticleHistoryItem)object0).getDataid());
                    CafeActivity.Companion.startCafeActivity(o2, s1, s2, s3);
                }
            }
            return L.INSTANCE;
        }
        a a0 = this.c.h;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("historyArticleAdapter");
            a0 = null;
        }
        A.checkNotNull(((List)object0));
        a0.setArticleList(((List)object0));
        return L.INSTANCE;
    }
}

