package Vc;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeNoticeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.N;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.S;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import od.c;
import rb.j;

public final class g implements p {
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;

    public g(w w0, HomeQuickIconType homeQuickIconType0, boolean z, int v) {
        this.b = 4;
        super();
        this.e = w0;
        this.f = homeQuickIconType0;
        this.c = z;
        this.d = v;
    }

    public g(Object object0, boolean z, h h0, int v, int v1) {
        this.b = v1;
        this.e = object0;
        this.c = z;
        this.f = h0;
        this.d = v;
        super();
    }

    public g(boolean z, a a0, a a1, int v) {
        this.b = 1;
        super();
        this.c = z;
        this.e = a0;
        this.f = a1;
        this.d = v;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                m.HomeHeaderContent(((List)this.e), this.c, ((l)this.f), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                na.a.a(this.c, ((a)this.e), ((a)this.f), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                N.c(((HotPlaceArticle)this.e), this.c, ((l)this.f), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                S.HomeNoticeListItem(((HomeNoticeItem)this.e), this.c, ((l)this.f), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).getClass();
                b0.g(((w)this.e), ((HomeQuickIconType)this.f), this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                c.OpenSearchPostBottomTabBar(((String)this.e), this.c, ((l)this.f), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                j.c(((String)this.e), this.c, ((a)this.f), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
        }
    }
}

