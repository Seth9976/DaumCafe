package wb;

import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final e withRootViewOf(View view0) {
        A.checkNotNullParameter(view0, "view");
        View view1 = view0.getRootView();
        A.checkNotNullExpressionValue(view1, "getRootView(...)");
        return new e(view1, null);
    }
}

