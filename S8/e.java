package S8;

import U8.l;
import androidx.fragment.app.A0;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.x0;
import pb.d;

public final class e extends f {
    public static final int $stable;

    public e() {
        super();
    }

    @Override  // S8.f
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(l0, "listener");
        if(article0 == null) {
            return;
        }
        if(article0.getHidden()) {
            x0.showToast(o0, Z0.ShareArticleExecutor_toast_share_hidden_article);
            return;
        }
        d d0 = d.Companion.newInstance().setShareDialogResultListener(new S8.d(o0, article0));
        A0 a00 = o0.getSupportFragmentManager();
        A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
        d0.show(a00, d.TAG);
    }
}

