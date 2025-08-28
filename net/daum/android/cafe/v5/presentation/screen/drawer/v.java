package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.l;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.a;

public final class v implements l {
    public final int b;
    public final a c;
    public final l d;

    public v(a a0, l l0, int v) {
        this.b = v;
        this.c = a0;
        this.d = l0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            boolean z = ((Boolean)object0).booleanValue();
            this.c.setFocus(z);
            f f0 = new f(z);
            this.d.invoke(f0);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((Y)object0), "it");
        if(this.c.isFilterMode()) {
            this.d.invoke(((Y)object0));
        }
        return L.INSTANCE;
    }
}

