package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.I0;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.Q;

public final class t implements p {
    public final int b;
    public final w c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final h g;
    public final int h;
    public final int i;
    public final Object j;

    public t(X0 x00, w w0, Painter painter0, String s, boolean z, a a0, int v, int v1) {
        this.b = 0;
        super();
        this.j = x00;
        this.c = w0;
        this.d = painter0;
        this.f = s;
        this.e = z;
        this.g = a0;
        this.h = v;
        this.i = v1;
    }

    public t(w w0, Painter painter0, boolean z, String s, I0 i00, a a0, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.d = painter0;
        this.e = z;
        this.f = s;
        this.j = i00;
        this.g = a0;
        this.h = v;
        this.i = v1;
    }

    public t(w w0, String s, w w1, String s1, boolean z, a a0, int v, int v1) {
        this.b = 3;
        super();
        this.c = w0;
        this.f = s;
        this.j = w1;
        this.d = s1;
        this.e = z;
        this.g = a0;
        this.h = v;
        this.i = v1;
    }

    public t(w w0, SideMenuTableInfo sideMenuTableInfo0, boolean z, l l0, p p0, p p1, int v, int v1) {
        this.b = 2;
        super();
        this.c = w0;
        this.j = sideMenuTableInfo0;
        this.e = z;
        this.d = l0;
        this.f = p0;
        this.g = p1;
        this.h = v;
        this.i = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.CafeBottomIconTextButton(((X0)this.j), this.c, ((Painter)this.d), ((String)this.f), this.e, ((a)this.g), ((o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                D.CafeIconButton(this.c, ((Painter)this.d), this.e, ((String)this.f), ((I0)this.j), ((a)this.g), ((o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                s.SideMenuTableItem(this.c, ((SideMenuTableInfo)this.j), this.e, ((l)this.d), ((p)this.f), ((p)this.g), ((o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                Q.EnterConditionTextButton(this.c, ((String)this.f), ((w)this.j), ((String)this.d), this.e, ((a)this.g), ((o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
                return L.INSTANCE;
            }
        }
    }
}

