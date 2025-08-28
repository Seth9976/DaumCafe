package net.daum.android.cafe.activity.cafe.articlelist;

import Id.i;
import android.view.View;
import androidx.fragment.app.A0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import y9.b;

public final class q implements b {
    public final ArticleListFragment a;

    public q(ArticleListFragment articleListFragment0) {
        super();
        this.a = articleListFragment0;
    }

    @Override  // y9.b
    public void onLongClick(View view0, Article article0) {
        if(article0 == null) {
            return;
        }
        t.click$default(Section.memo, Page.article_list, Layer.option_btn, null, null, null, 56, null);
        i i0 = i.newInstance();
        i0.setArticle(article0).setListener(new A9.b(i0, 4, this.a, article0));
        A0 a00 = this.a.getParentFragmentManager();
        A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
        i0.show(a00, i0.getTag());
    }
}

