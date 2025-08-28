package F9;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.cafe.search.f;

public final class x {
    public x(s s0) {
        super();
    }

    public final y onCreate(ViewGroup viewGroup0, f f0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(f0, "bridge");
        Context context0 = viewGroup0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        return new y(new t(context0, f0, v), null);
    }
}

