package net.daum.android.cafe.activity.articleview.article;

import Id.b;
import Q8.j;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.articleview.article.common.entity.ArticleBottomSheetMenuType;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.model.Article;

public final class s implements b {
    public final ArticleViewFragment a;
    public final boolean b;
    public final Article c;

    public s(ArticleViewFragment articleViewFragment0, Article article0, boolean z) {
        super();
        this.a = articleViewFragment0;
        this.b = z;
        this.c = article0;
    }

    @Override  // Id.b
    public void onClickMenu(ArticleBottomSheetMenuType articleBottomSheetMenuType0) {
        A.checkNotNullParameter(articleBottomSheetMenuType0, "type");
        Layer layer0 = articleBottomSheetMenuType0.getLayer(this.b);
        CafeBaseFragment.clickCode$default(this.a, layer0, null, null, null, 14, null);
        j j0 = j.Companion.newInstance(articleBottomSheetMenuType0);
        O o0 = this.a.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        r r0 = new r(this.a);
        j0.doAction(o0, this.c, r0);
    }
}

