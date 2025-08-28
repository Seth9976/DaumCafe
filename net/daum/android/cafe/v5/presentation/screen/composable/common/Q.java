package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Wc.t;
import Z.k;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import ud.c;

public final class q implements U7.q {
    public final int b;
    public final String c;

    public q(String s, int v) {
        this.b = v;
        this.c = s;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeBottomTabBarButton");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w1 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 1.0f, 0.0f, 0.0f, 13, null);
                TextKt.Text--4IGK_g(this.c, w1, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, ((o)object1), 0x30, 0xC00, 0x1DFFC);
                return L.INSTANCE;
            }
            case 1: {
                int v2 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$HomeTitle");
                if((v2 & 6) == 0) {
                    v2 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v2 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w2 = ((X0)object0).weight(w.Companion, 1.0f, false);
                long v3 = c.INSTANCE.getColors(((o)object1), 6).getTypeRed(((o)object1), 0);
                t.HomeTitleText-cf5BqRc(w2, this.c, v3, null, ((o)object1), 0, 8);
                w w3 = PaddingKt.padding-qDBjuR0$default(w.Companion, 2.0f, 0.0f, 0.0f, 0.0f, 14, null);
                TextKt.Text--4IGK_g(k.stringResource(Z0.popular_posts, ((o)object1), 0), w3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object1), 0x30, 0, 0x1FFFC);
                return L.INSTANCE;
            }
            default: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$HomeTitle");
                if((v & 6) == 0) {
                    v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = PaddingKt.padding-3ABfNKs(((X0)object0).align(w.Companion, g.Companion.getBottom()), 5.0f);
                long v1 = c.INSTANCE.getColors(((o)object1), 6).getType3(((o)object1), 0);
                k0 k00 = ud.k.nonScaledSp(c.INSTANCE.getTypography(((o)object1), 6).getBody5(), false, ((o)object1), 0, 1);
                TextKt.Text--4IGK_g(this.c, w0, v1, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((o)object1), 0, 0, 0xFFF8);
                return L.INSTANCE;
            }
        }
    }
}

