package Fa;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Wc.g;
import ad.c;
import android.content.Context;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.s;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.domain.model.CategoryTypeModel;
import net.daum.android.cafe.v5.presentation.model.OcafeBanner;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;
import net.daum.android.cafe.v5.presentation.model.PopularTable;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle;
import net.daum.android.cafe.v5.presentation.screen.composable.common.i;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.N;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.K;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.e;

public final class u implements p {
    public final int b;
    public final Object c;
    public final boolean d;
    public final int e;
    public final int f;
    public final Object g;
    public final Object h;

    public u(int v, HotPlaceArticle homeHotPlaceItem$HotPlaceArticle0, boolean z, l l0, l l1, int v1) {
        this.b = 5;
        super();
        this.e = v;
        this.c = homeHotPlaceItem$HotPlaceArticle0;
        this.d = z;
        this.g = l0;
        this.h = l1;
        this.f = v1;
    }

    public u(w w0, String s, CategoryTypeModel categoryTypeModel0, boolean z, int v, int v1) {
        this.b = 2;
        super();
        this.c = w0;
        this.g = s;
        this.h = categoryTypeModel0;
        this.d = z;
        this.e = v;
        this.f = v1;
    }

    public u(w w0, boolean z, Object object0, h h0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.d = z;
        this.g = object0;
        this.h = h0;
        this.e = v;
        this.f = v1;
        super();
    }

    public u(Object object0, String s, boolean z, Object object1, int v, int v1, int v2) {
        this.b = v2;
        this.c = object0;
        this.g = s;
        this.d = z;
        this.h = object1;
        this.e = v;
        this.f = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                y.PopularCardRowNumber(((w)this.c), ((String)this.g), this.d, ((s)this.h), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                g.HomeButton(((w)this.c), this.d, ((a)this.g), ((q)this.h), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                c.TableExploreTab(((w)this.c), ((String)this.g), ((CategoryTypeModel)this.h), this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                i.CafeBadgedBox(((w)this.c), this.d, ((O0)this.g), ((q)this.h), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 4: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = ((Y0)this.c).alignByBaseline(w.Companion);
                TextKt.Text--4IGK_g(((String)this.g), w0, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0, 0, 0x1FFFC);
                w w1 = ((Y0)this.c).alignByBaseline(w.Companion);
                androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(-863357900, true, new net.daum.android.cafe.appwidget.trend.c(this.e, this.f, 1, ((Context)this.h)), ((o)object0), 54);
                i.CafeBadgedBox(w1, this.d, null, a0, ((o)object0), 0xC00, 4);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                N.e(this.e, ((HotPlaceArticle)this.c), this.d, ((l)this.g), ((l)this.h), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.c.OcafeBannerItem(((w)this.c), this.d, ((OcafeBanner)this.g), ((l)this.h), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object1).intValue();
                e.OcafeMainLabelItem(((w)this.c), this.d, ((OcafeLabel)this.g), ((l)this.h), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                K.OcafeSimpleTableItem(((w)this.c), this.d, ((PopularTable)this.g), ((l)this.h), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
        }
    }
}

