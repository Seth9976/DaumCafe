package ud;

import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;

public final class g implements p {
    public final int b;
    public final n c;
    public final p d;

    public g(n n0, p p0, int v) {
        this.b = v;
        this.c = n0;
        this.d = p0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            CompositionLocalKt.CompositionLocalProvider(TiaraSectionKt.getLocalTiaraSection().provides(this.c), b.rememberComposableLambda(0xF886FEBD, true, new Db.b(this.d, 4), ((o)object0), 54), ((o)object0), a1.$stable | 0x30);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        i.CafeTheme(false, false, b.rememberComposableLambda(0x92CC2B7D, true, new g(this.c, this.d, 1), ((o)object0), 54), ((o)object0), 0x180, 3);
        return L.INSTANCE;
    }
}

