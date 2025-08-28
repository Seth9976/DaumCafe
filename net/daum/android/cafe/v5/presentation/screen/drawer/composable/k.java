package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.l;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.drawer.g;

public final class k implements l {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((w)object0), "$this$semantics");
            SemanticsPropertiesKt.setContentDescription(((w)object0), ((String)this.c));
            return L.INSTANCE;
        }
        g g0 = new g(((long)(((Long)object0))));
        ((l)this.c).invoke(g0);
        return L.INSTANCE;
    }
}

