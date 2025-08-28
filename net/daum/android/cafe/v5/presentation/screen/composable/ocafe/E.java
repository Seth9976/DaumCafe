package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.ui.text.a0;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;

public final class e implements l {
    public final int b;
    public final l c;
    public final D0 d;

    public e(l l0, D0 d00, int v) {
        this.b = v;
        this.c = l0;
        this.d = d00;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((HomeQuickIconType)object0), "it");
            this.d.setValue(Boolean.FALSE);
            this.c.invoke(((HomeQuickIconType)object0));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((a0)object0), "it");
        this.d.setValue(((a0)object0));
        this.c.invoke(((a0)object0));
        return L.INSTANCE;
    }
}

