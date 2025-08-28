package Ca;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.activity.notice.B;

public final class e implements p {
    public final int b;
    public final B c;
    public final a d;
    public final a e;
    public final int f;

    public e(B b0, a a0, a a1, int v, int v1) {
        this.b = v1;
        this.c = b0;
        this.d = a0;
        this.e = a1;
        this.f = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            j.MyNoticeNavigationBar(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        h.MyNoticeBottomBar(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

