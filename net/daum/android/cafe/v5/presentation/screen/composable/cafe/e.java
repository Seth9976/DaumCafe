package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.G;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import ud.c;

public final class e implements q {
    public final FavoriteState b;
    public final p c;
    public final long d;
    public final a e;
    public final p f;

    public e(FavoriteState favoriteState0, p p0, long v, a a0, p p1) {
        super();
        this.b = favoriteState0;
        this.c = p0;
        this.d = v;
        this.e = a0;
        this.f = p1;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((G)object0), "$this$CafeDropdownMenu");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        p p0 = this.c;
        boolean z = ((s)(((o)object1))).changed(p0);
        long v = this.d;
        boolean z1 = ((s)(((o)object1))).changed(v);
        FavoriteState favoriteState0 = this.b;
        boolean z2 = ((s)(((o)object1))).changedInstance(favoriteState0);
        a a0 = this.e;
        boolean z3 = ((s)(((o)object1))).changed(a0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z | z1 | z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new g(p0, v, favoriteState0, a0, 0);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        CafeFavoriteKt.a(favoriteState0, ((a)object3), ((s)(((o)object1))), 0);
        K.CafeSimpleLineDivider-aM-cp0Q(null, c.INSTANCE.getColors(((s)(((o)object1))), 6).getLine3(((s)(((o)object1))), 0), 0.0f, ((s)(((o)object1))), 0, 5);
        p p1 = this.f;
        boolean z4 = ((s)(((o)object1))).changed(p1);
        boolean z5 = ((s)(((o)object1))).changed(v);
        boolean z6 = ((s)(((o)object1))).changedInstance(favoriteState0);
        boolean z7 = ((s)(((o)object1))).changed(a0);
        Object object4 = ((s)(((o)object1))).rememberedValue();
        if((z4 | z5 | z6 | z7) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new g(p1, v, favoriteState0, a0, 1);
            ((s)(((o)object1))).updateRememberedValue(object4);
        }
        CafeFavoriteKt.c(favoriteState0, ((a)object4), ((s)(((o)object1))), 0);
        return L.INSTANCE;
    }
}

