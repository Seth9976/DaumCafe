package bd;

import U7.p;
import Z.k;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.C;
import net.daum.android.cafe.extension.x;
import ud.c;

public final class e implements p {
    public final int b;
    public final int c;
    public final long d;

    public e(int v, int v1, long v2) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        h.a(null, k.stringResource(Z0.OcafeExploreTableActivity_item_guest_count, ((o)object0), 0), x.getFormattedCountWithMax(this.b, 0x98967F), x.unitDividedBy10000(this.b, 0x98967F), ((o)object0), 0, 1);
        w w0 = SizeKt.sizeIn-qDBjuR0$default(w.Companion, 14.0f, 0.0f, 0.0f, 0.0f, 14, null);
        long v = c.INSTANCE.getColors(((o)object0), 6).getLine2(((o)object0), 0);
        TextKt.Text--4IGK_g(k.stringResource(Z0.center_dot, ((o)object0), 0), w0, v, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0x30, 0, 0x1FFF8);
        h.a(null, k.stringResource(Z0.OcafeExploreTableActivity_item_favotie_user_count, ((o)object0), 0), x.getFormattedCountWithMax(this.c, 0x98967F), x.unitDividedBy10000(this.c, 0x98967F), ((o)object0), 0, 1);
        w w1 = SizeKt.sizeIn-qDBjuR0$default(w.Companion, 14.0f, 0.0f, 0.0f, 0.0f, 14, null);
        long v1 = c.INSTANCE.getColors(((o)object0), 6).getLine2(((o)object0), 0);
        TextKt.Text--4IGK_g(k.stringResource(Z0.center_dot, ((o)object0), 0), w1, v1, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0x30, 0, 0x1FFF8);
        h.a(null, k.stringResource(Z0.OcafeExploreTableActivity_item_post_count, ((o)object0), 0), C.getFormattedCountWithMax(this.d, 0x98967FL), null, ((o)object0), 0, 9);
        return L.INSTANCE;
    }
}

