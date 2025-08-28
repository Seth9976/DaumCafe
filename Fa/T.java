package Fa;

import U7.p;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.style.Q;
import cd.l;
import g0.F;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeItem;
import ud.c;
import ud.k;

public final class t implements p {
    public final int b;
    public final String c;

    public t(String s, int v) {
        this.b = v;
        this.c = s;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                long v = c.INSTANCE.getColors(((o)object0), 6).getType1(((o)object0), 0);
                T t0 = T.Companion.getBold();
                TextKt.Text--4IGK_g(this.c, null, v, F.getSp(14), null, t0, k.getRobotoFont(), 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0x1B0C00, 0, 0x1FF92);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((HomeItem)object1), "<unused var>");
                return this.c + "_" + ((int)(((Integer)object0)));
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(this.c, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0, 0, 0x1FFFE);
                return L.INSTANCE;
            }
            case 3: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                int v1 = Q.Companion.getEllipsis-gIe3tQ8();
                TextKt.Text--4IGK_g(this.c, null, 0L, 0L, null, null, null, 0L, null, null, 0L, v1, false, 1, 0, null, null, ((o)object0), 0, 0xC30, 120830);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((l)object1), "<unused var>");
                return this.c + "_" + ((int)(((Integer)object0)));
            }
        }
    }
}

