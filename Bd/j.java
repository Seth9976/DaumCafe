package bd;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;

public final class j implements p {
    public final int b;
    public final w c;
    public final List d;
    public final l e;
    public final int f;
    public final int g;

    public j(w w0, int v, List list0, l l0, int v1) {
        this.b = 2;
        super();
        this.c = w0;
        this.f = v;
        this.d = list0;
        this.e = l0;
        this.g = v1;
    }

    public j(w w0, l l0, List list0, int v, int v1) {
        this.b = 0;
        super();
        this.c = w0;
        this.e = l0;
        this.d = list0;
        this.f = v;
        this.g = v1;
    }

    public j(w w0, List list0, l l0, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.d = list0;
        this.e = l0;
        this.f = v;
        this.g = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                k.OtableExploreNewPosts(this.c, this.e, this.d, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                y.OcafeShortComments(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).getClass();
                b0.b(this.c, this.e, this.d, ((o)object0), this.f, (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)));
                return L.INSTANCE;
            }
        }
    }
}

