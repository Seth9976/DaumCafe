package S8;

import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.ArticleViewType;
import net.daum.android.cafe.activity.share.ShareType;
import net.daum.android.cafe.model.Article;
import pb.c;
import qb.a;

public final class d implements c {
    public final O a;
    public final Article b;

    public d(O o0, Article article0) {
        super();
        this.a = o0;
        this.b = article0;
    }

    @Override  // pb.c
    public void shareArticleTo(ShareType shareType0) {
        A.checkNotNullParameter(shareType0, "shareType");
        new a(this.a, this.b, ArticleViewType.NORMAL, null, null, 24, null).selectPlatform(shareType0);
    }
}

