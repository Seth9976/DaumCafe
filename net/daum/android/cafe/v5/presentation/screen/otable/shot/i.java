package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;

public final class i implements p {
    public final int b;
    public final OtableAddShotFragment c;
    public final int d;

    public i(OtableAddShotFragment otableAddShotFragment0, int v, int v1) {
        this.b = v1;
        this.c = otableAddShotFragment0;
        this.d = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        OtableAddShotFragment otableAddShotFragment0 = this.c;
        int v = this.d;
        ((Integer)object1).intValue();
        if(this.b != 0) {
            otableAddShotFragment0.o(((o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
            return L.INSTANCE;
        }
        otableAddShotFragment0.ComposeView(((o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
        return L.INSTANCE;
    }
}

