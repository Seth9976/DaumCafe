package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.a;
import U7.p;
import androidx.compose.animation.A;
import androidx.compose.animation.x;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafeTooltipPopupKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.TooltipAlignment;

public final class f implements p {
    public final int b;
    public final boolean c;
    public final long d;
    public final a e;
    public final p f;
    public final int g;
    public final int h;
    public final Object i;
    public final Object j;
    public final Object k;

    public f(w w0, boolean z, long v, FavoriteState favoriteState0, a a0, p p0, p p1, int v1, int v2) {
        this.b = 0;
        super();
        this.i = w0;
        this.c = z;
        this.d = v;
        this.j = favoriteState0;
        this.e = a0;
        this.f = p0;
        this.k = p1;
        this.g = v1;
        this.h = v2;
    }

    public f(boolean z, x x0, A a0, long v, TooltipAlignment tooltipAlignment0, a a1, p p0, int v1, int v2) {
        this.b = 1;
        super();
        this.c = z;
        this.i = x0;
        this.j = a0;
        this.d = v;
        this.k = tooltipAlignment0;
        this.e = a1;
        this.f = p0;
        this.g = v1;
        this.h = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            CafeTooltipPopupKt.CafeAnimatedTooltipPopup-4kj-_NE(this.c, ((x)this.i), ((A)this.j), this.d, ((TooltipAlignment)this.k), this.e, this.f, ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        CafeFavoriteKt.CafeFavoriteDropdownMenu(((w)this.i), this.c, this.d, ((FavoriteState)this.j), this.e, this.f, ((p)this.k), ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
        return L.INSTANCE;
    }
}

