package Q8;

import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.T;

public final class g extends j {
    public static final int $stable;

    public g() {
        super();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 == null) {
            return;
        }
        new T().goToExternalBrowser(o0, article0);
    }
}

