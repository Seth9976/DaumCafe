package net.daum.android.cafe.appwidget.composable;

import U7.p;
import androidx.compose.runtime.o;
import androidx.glance.y;
import kotlin.L;

public final class a implements p {
    public final y b;
    public final Object c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;

    public a(y y0, Object object0, int v, String s, int v1, int v2, int v3) {
        super();
        this.b = y0;
        this.c = object0;
        this.d = v;
        this.e = s;
        this.f = v1;
        this.g = v2;
        this.h = v3;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        CafeGlanceAsyncImageKt.CafeGlanceAsyncImage-GOa9KEI(this.b, this.c, this.d, this.e, this.f, ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
        return L.INSTANCE;
    }
}

