package a;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.selector.SelectorEvent;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class x extends Lambda implements p {
    public final KandinskyActivity a;
    public final SelectorEvent b;
    public final a c;
    public final int d;

    public x(KandinskyActivity kandinskyActivity0, SelectorEvent selectorEvent0, a a0, int v) {
        this.a = kandinskyActivity0;
        this.b = selectorEvent0;
        this.c = a0;
        this.d = v;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Number)object1).intValue();
        KandinskyActivity.a(this.a, this.b, this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
        return L.INSTANCE;
    }
}

