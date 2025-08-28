package Fa;

import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.A;

public final class w implements p {
    public final int b;
    public final androidx.compose.ui.w c;
    public final O0 d;
    public final q e;
    public final int f;
    public final int g;

    public w(androidx.compose.ui.w w0, O0 o00, q q0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.d = o00;
        this.e = q0;
        this.f = v;
        this.g = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            A.OcafeTableCommentBlindItem(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        y.PopularCardRow(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
        return L.INSTANCE;
    }
}

