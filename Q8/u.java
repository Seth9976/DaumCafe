package Q8;

import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class u extends j {
    public static final int $stable;

    public u() {
        super();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(l0 != null) {
            l0.updateViewMode();
        }
    }
}

