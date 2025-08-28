package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.favorite.FavoriteState;

public final class i implements p {
    public final int b;
    public final FavoriteState c;
    public final a d;
    public final int e;

    public i(FavoriteState favoriteState0, a a0, int v, int v1) {
        this.b = v1;
        this.c = favoriteState0;
        this.d = a0;
        this.e = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            CafeFavoriteKt.c(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
            return L.INSTANCE;
        }
        CafeFavoriteKt.a(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
        return L.INSTANCE;
    }
}

