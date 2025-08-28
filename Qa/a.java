package qa;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ArticleType;

public final class a {
    public a(s s0) {
        super();
    }

    public final ArticleType from(String s) {
        A.checkNotNullParameter(s, "fldType");
        return A.areEqual(s, "C") ? ArticleType.MEMO : ArticleType.ARTICLE;
    }
}

