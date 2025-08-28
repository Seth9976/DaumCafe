package hd;

import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import ud.c;
import ud.k;

public final class q implements U7.q {
    public final int b;
    public final String c;
    public final String d;

    public q(String s, String s1, int v) {
        this.b = v;
        this.c = s;
        this.d = s1;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            int v = (int)(((Integer)object2));
            A.checkNotNullParameter(((X0)object0), "$this$OcafeTableCommentBlindItem");
            if((v & 6) == 0) {
                v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
            }
            if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            w w0 = X0.weight$default(((X0)object0), PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, 24.0f, 0.0f, 11, null), 1.0f, false, 2, null);
            long v1 = c.INSTANCE.getColors(((o)object1), 6).getType3(((o)object1), 0);
            TextKt.Text--4IGK_g(this.c, w0, v1, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object1), 0, 0, 0x1FFF8);
            long v2 = c.INSTANCE.getColors(((o)object1), 6).getType3(((o)object1), 0);
            z z0 = z.Companion.getUnderline();
            TextKt.Text--4IGK_g(this.d, null, v2, 0L, null, null, null, 0L, z0, null, 0L, 0, false, 0, 0, null, null, ((o)object1), 0x6000000, 0, 0x1FEFA);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((C)object0), "$this$OcafeShotListItem");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        k0 k00 = k.bold(((k0)((s)(((o)object1))).consume(TextKt.getLocalTextStyle())), A.areEqual(this.c, this.d));
        TextKt.Text--4IGK_g(this.c, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)(((o)object1))), 0, 0, 0xFFFE);
        return L.INSTANCE;
    }
}

