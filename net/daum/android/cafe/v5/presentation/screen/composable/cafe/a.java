package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.common.V;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.d;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.q;

public final class a implements p {
    public final int b;
    public final w c;
    public final int d;
    public final int e;

    public a(w w0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.d = v;
        this.e = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                b.CafeBottomShadow(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                V.CafeFooterLoadingBar(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                s.NewBadge(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                d.OcafeInitPlaceHolder(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).getClass();
                net.daum.android.cafe.v5.presentation.screen.otable.home.popular.o.b(this.c, ((o)object0), this.d, (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                q.ShotEmptyLayout(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
        }
    }
}

