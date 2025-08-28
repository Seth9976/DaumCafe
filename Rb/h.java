package rb;

import U7.l;
import U7.p;
import kotlin.L;
import net.daum.android.cafe.activity.webbrowser.o;

public final class h implements p {
    public final int b;
    public final o c;
    public final l d;
    public final int e;

    public h(o o0, l l0, int v, int v1) {
        this.b = v1;
        this.c = o0;
        this.d = l0;
        this.e = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            j.WebBrowserBottomTabBar(this.c, this.d, ((androidx.compose.runtime.o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
            return L.INSTANCE;
        }
        j.a(this.c, this.d, ((androidx.compose.runtime.o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
        return L.INSTANCE;
    }
}

