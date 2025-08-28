package Fa;

import U7.q;
import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public l(s s0) {
        super();
    }

    public final m create(ViewGroup viewGroup0, q q0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(q0, "item");
        Context context0 = viewGroup0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        return new m(new ComposeView(context0, null, 0, 6, null), q0);
    }
}

