package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;

public final class j implements p {
    public final int b;
    public final w c;
    public final boolean d;
    public final long e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;
    public final h j;

    public j(w w0, long v, FavoriteState favoriteState0, boolean z, p p0, p p1, int v1, int v2) {
        this.b = 0;
        super();
        this.c = w0;
        this.e = v;
        this.h = favoriteState0;
        this.d = z;
        this.i = p0;
        this.j = p1;
        this.f = v1;
        this.g = v2;
    }

    public j(w w0, Painter painter0, String s, boolean z, long v, a a0, int v1, int v2) {
        this.b = 1;
        super();
        this.c = w0;
        this.h = painter0;
        this.i = s;
        this.d = z;
        this.e = v;
        this.j = a0;
        this.f = v1;
        this.g = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            o0.CafeNavigationImageButton-FHprtrg(this.c, ((Painter)this.h), ((String)this.i), this.d, this.e, ((a)this.j), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        CafeFavoriteKt.CafeFavoriteButtonWithPopupMenu(this.c, this.e, ((FavoriteState)this.h), this.d, ((p)this.i), ((p)this.j), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
        return L.INSTANCE;
    }
}

