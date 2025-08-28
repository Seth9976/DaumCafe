package F9;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.search.g;
import net.daum.android.cafe.activity.cafe.search.j;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleState;
import wd.f;

public final class q implements f {
    public final int a;
    public final t b;

    public q(t t0, int v) {
        this.a = v;
        this.b = t0;
        super();
    }

    @Override  // wd.f
    public final void onItemClick(View view0, int v) {
        if(this.a != 0) {
            t t0 = this.b;
            l l0 = t0.n;
            l l1 = null;
            if(l0 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                l0 = null;
            }
            Article article0 = l0.getItem(v);
            if(article0 != null && !ArticleState.isBlocked(article0.getBbsdepth())) {
                article0.setRownum(v % 20);
                l l2 = t0.n;
                if(l2 == null) {
                    A.throwUninitializedPropertyAccessException("adapter");
                }
                else {
                    l1 = l2;
                }
                article0.setMode(l1.getBoardType());
                ((j)t0.b).requestGoComment(article0);
                t0.b();
            }
            return;
        }
        A.checkNotNullParameter(view0, "view");
        t t1 = this.b;
        l l3 = t1.n;
        l l4 = null;
        if(l3 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l3 = null;
        }
        Article article1 = l3.getItem(v);
        if(article1 != null && !ArticleState.isBlocked(article1.getBbsdepth())) {
            article1.setRownum(v % 20);
            l l5 = t1.n;
            if(l5 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
            }
            else {
                l4 = l5;
            }
            article1.setMode(l4.getBoardType());
            int v1 = view0.getId();
            net.daum.android.cafe.activity.cafe.search.f f0 = t1.b;
            if(v1 == T0.comment_button) {
                ((j)f0).requestGoCommentFromArticle(article1);
                g g0 = t1.d;
                if(t1.f.isBoardArticle()) {
                    g0.clickArticleCommentItem();
                    return;
                }
                g0.clickMemoArticleCommentItem();
                return;
            }
            ((j)f0).requestGoArticle(article1);
            t1.b();
        }
    }
}

