package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class k0 implements q {
    public final boolean b;
    public final long c;
    public final long d;
    public final Painter e;
    public final String f;

    public k0(boolean z, long v, long v1, Painter painter0, String s) {
        super();
        this.b = z;
        this.c = v;
        this.d = v1;
        this.e = painter0;
        this.f = s;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((C)object0), "$this$CafeNavigationButton");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        IconKt.Icon-ww6aTOc(this.e, this.f, null, (this.b ? this.c : this.d), ((o)object1), 0, 4);
        return L.INSTANCE;
    }
}

