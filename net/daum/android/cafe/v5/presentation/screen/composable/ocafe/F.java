package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.ui.text.a0;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class f implements l {
    public final boolean b;
    public final int c;
    public final D0 d;

    public f(boolean z, int v, D0 d00) {
        super();
        this.b = z;
        this.c = v;
        this.d = d00;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((a0)object0), "textLayoutResult");
        if(this.b) {
            int v = ((a0)object0).getLineCount() < this.c ? 0 : g0.A.getHeight-impl(((a0)object0).getSize-YbymL2g()) / ((a0)object0).getLineCount() * this.c;
            this.d.setValue(v);
        }
        return L.INSTANCE;
    }
}

