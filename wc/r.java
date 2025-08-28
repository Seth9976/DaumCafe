package Wc;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.H;

public final class r implements p {
    public final int b;
    public final w c;
    public final int d;
    public final int e;
    public final int f;

    public r(w w0, int v, int v1, int v2, int v3) {
        this.b = v3;
        this.c = w0;
        this.d = v;
        this.e = v1;
        this.f = v2;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            H.OcafeRecommendFeedbackLayout(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
            return L.INSTANCE;
        }
        t.HomeTitleEmoji(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
        return L.INSTANCE;
    }
}

