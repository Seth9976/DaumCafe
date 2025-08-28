package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import O.i;
import U7.l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.D0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class m0 implements l {
    public final LazyListState b;
    public final float c;
    public final float d;
    public final float e;
    public final D0 f;

    public m0(LazyListState lazyListState0, float f, float f1, float f2, D0 d00) {
        super();
        this.b = lazyListState0;
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = d00;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((N)object0), "it");
        float f = i.getY-impl(O.positionInRoot(((N)object0)));
        float f1 = i.getY-impl(O.positionInRoot(((N)object0))) + ((float)g0.A.getHeight-impl(((N)object0).getSize-YbymL2g()));
        int v = this.b.getFirstVisibleItemIndex();
        D0 d00 = this.f;
        float f2 = this.c;
        boolean z = false;
        if(v != 0 || ((Boolean)d00.getValue()).booleanValue()) {
            if(f > this.e && f1 < f2) {
                z = true;
            }
        }
        else if(f1 < f2 - this.d) {
            z = true;
        }
        d00.setValue(Boolean.valueOf(z));
        return L.INSTANCE;
    }
}

