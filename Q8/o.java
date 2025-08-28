package Q8;

import Ab.w;
import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.model.Article;

public final class o extends j {
    public static final int $stable;

    public o() {
        super();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 == null) {
            return;
        }
        w.startWriteArticleActivity(o0, article0.getCafeInfo().getGrpcode(), null, article0, RequestCode.WRITE_ACTIVITY_REPLY.getCode());
    }
}

