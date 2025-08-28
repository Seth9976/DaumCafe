package Vc;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.T;

public final class n0 implements p {
    public final int b;
    public final boolean c;
    public final int d;

    public n0(boolean z, int v, int v1) {
        this.b = v1;
        this.c = z;
        this.d = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            T.HomePlaceholderListItem(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
            return L.INSTANCE;
        }
        o0.HomeTrendTooltipPopup(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
        return L.INSTANCE;
    }
}

