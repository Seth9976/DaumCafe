package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.l;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.a;

public final class u implements l {
    public final int b;
    public final Object c;

    public u(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((Y)object0), "it");
            ((a)this.c).setQuery(((Y)object0));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((D)object0), "it");
        Boolean boolean0 = Boolean.valueOf(((D)object0).getHasFocus());
        ((l)this.c).invoke(boolean0);
        return L.INSTANCE;
    }
}

