package Fa;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.internal.s;

public final class z {
    public z(s s0) {
        super();
    }

    public final A create(ViewGroup viewGroup0, Integer integer0, U7.s s0) {
        kotlin.jvm.internal.A.checkNotNullParameter(viewGroup0, "parent");
        kotlin.jvm.internal.A.checkNotNullParameter(s0, "item");
        Context context0 = viewGroup0.getContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "getContext(...)");
        return new A(new ComposeView(context0, null, 0, 6, null), integer0, s0);
    }

    public static A create$default(z z0, ViewGroup viewGroup0, Integer integer0, U7.s s0, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        return z0.create(viewGroup0, integer0, s0);
    }
}

