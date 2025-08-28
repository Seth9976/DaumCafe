package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.J;

public final class h implements p {
    public final int b;
    public final w c;
    public final boolean d;
    public final Object e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;

    public h(w w0, Painter painter0, String s, boolean z, O0 o00, int v, int v1) {
        this.b = 0;
        super();
        this.c = w0;
        this.h = painter0;
        this.e = s;
        this.d = z;
        this.i = o00;
        this.f = v;
        this.g = v1;
    }

    public h(w w0, Object object0, boolean z, Object object1, Object object2, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.h = object0;
        this.d = z;
        this.e = object1;
        this.i = object2;
        this.f = v;
        this.g = v1;
        super();
    }

    public h(w w0, boolean z, List list0, l l0, l l1, int v, int v1) {
        this.b = 3;
        super();
        this.c = w0;
        this.d = z;
        this.h = list0;
        this.e = l0;
        this.i = l1;
        this.f = v;
        this.g = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                i.CafeBadgedIcon(this.c, ((Painter)this.h), ((String)this.e), this.d, ((O0)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                D.CafeImageButton(this.c, ((y)this.h), this.d, ((String)this.e), ((a)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.drawer.composable.h.SideMenuFilteredList(this.c, ((List)this.h), this.d, ((l)this.e), ((LazyListState)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                J.OcafeRecommendTableGroupItem(this.c, this.d, ((List)this.h), ((l)this.e), ((l)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
        }
    }
}

