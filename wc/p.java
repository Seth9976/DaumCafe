package Wc;

import U7.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.u;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.l0;

public final class p implements U7.p {
    public final int b;
    public final w c;
    public final long d;
    public final Object e;
    public final int f;
    public final int g;
    public final Object h;

    public p(w w0, long v, k0 k00, List list0, int v1, int v2) {
        this.b = 1;
        super();
        this.c = w0;
        this.d = v;
        this.e = k00;
        this.h = list0;
        this.f = v1;
        this.g = v2;
    }

    public p(w w0, long v, HomeRecommendTable homeRecommendTable0, l l0, int v1, int v2) {
        this.b = 2;
        super();
        this.c = w0;
        this.d = v;
        this.h = homeRecommendTable0;
        this.e = l0;
        this.f = v1;
        this.g = v2;
    }

    public p(w w0, String s, long v, k0 k00, int v1, int v2) {
        this.b = 0;
        super();
        this.c = w0;
        this.h = s;
        this.d = v;
        this.e = k00;
        this.f = v1;
        this.g = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                t.HomeTitleText-cf5BqRc(this.c, ((String)this.h), this.d, ((k0)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                u.OcafeProfileInfoItem-sW7UJKQ(this.c, this.d, ((k0)this.e), ((List)this.h), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                l0.HomeRecommendTablePageTitle-sW7UJKQ(this.c, this.d, ((HomeRecommendTable)this.h), ((l)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
        }
    }
}

