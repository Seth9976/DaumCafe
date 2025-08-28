package S8;

import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class c extends f {
    public static final int $stable;

    public c() {
        super();
    }

    @Override  // S8.f
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(l0, "listener");
        l0.showPopupMenu();
    }
}

