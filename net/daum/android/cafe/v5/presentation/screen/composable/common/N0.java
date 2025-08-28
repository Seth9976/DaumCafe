package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.time.OffsetDateTime;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.t;

public final class n0 implements p {
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;

    public n0(w w0, long v, String s, OffsetDateTime offsetDateTime0, boolean z, int v1, int v2) {
        this.b = 2;
        super();
        this.h = w0;
        this.d = v;
        this.e = s;
        this.i = offsetDateTime0;
        this.c = z;
        this.f = v1;
        this.g = v2;
    }

    public n0(w w0, boolean z, long v, a a0, q q0, int v1, int v2) {
        this.b = 0;
        super();
        this.h = w0;
        this.c = z;
        this.d = v;
        this.e = a0;
        this.i = q0;
        this.f = v1;
        this.g = v2;
    }

    public n0(boolean z, long v, TooltipAlignment tooltipAlignment0, a a0, p p0, int v1, int v2) {
        this.b = 1;
        super();
        this.c = z;
        this.d = v;
        this.h = tooltipAlignment0;
        this.e = a0;
        this.i = p0;
        this.f = v1;
        this.g = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                o0.CafeNavigationButton-T042LqI(((w)this.h), this.c, this.d, ((a)this.e), ((q)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                CafeTooltipPopupKt.CafeTooltipPopup-1k6DkX8(this.c, this.d, ((TooltipAlignment)this.h), ((a)this.e), ((p)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                t.OcafePostAuthorAndDate-8V94_ZQ(((w)this.h), this.d, ((String)this.e), ((OffsetDateTime)this.i), this.c, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
        }
    }
}

