package dd;

import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import ud.c;

public final class a implements q {
    public final int b;
    public final String c;
    public final boolean d;

    public a(String s, boolean z) {
        this.b = 1;
        super();
        this.c = s;
        this.d = z;
    }

    public a(boolean z, String s) {
        this.b = 0;
        super();
        this.d = z;
        this.c = s;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        long v;
        s s0;
        if(this.b != 0) {
            A.checkNotNullParameter(((X0)object0), "$this$CafeSelectableChip");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            if(this.d) {
                s0 = (s)(((o)object1));
                s0.startReplaceGroup(357907432);
                v = c.INSTANCE.getColors(s0, 6).getTypeOnlyWhite(s0, 0);
            }
            else {
                s0 = (s)(((o)object1));
                s0.startReplaceGroup(0x15554060);
                v = c.INSTANCE.getColors(s0, 6).getType1(s0, 0);
            }
            s0.endReplaceGroup();
            TextKt.Text--4IGK_g(this.c, null, v, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object1), 0, 0, 0x1FFFA);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((C)object0), "$this$OcafeTableListItem");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        e.CafeCircleAsyncImage(null, (this.d ? null : this.c), S0.img_placeholder_table_oval_40_40, false, null, null, e.getDefaultImageBorder(((o)object1), 0), ((o)object1), 0x6000, 41);
        return L.INSTANCE;
    }
}

