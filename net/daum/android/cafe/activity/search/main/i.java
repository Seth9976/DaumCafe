package net.daum.android.cafe.activity.search.main;

import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import ud.c;
import ud.k;

public final class i implements q {
    public final int b;
    public final boolean c;
    public final boolean d;

    public i(int v, boolean z, boolean z1) {
        super();
        this.b = v;
        this.c = z;
        this.d = z1;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        long v;
        A.checkNotNullParameter(((C)object0), "$this$LocalAlignBox");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        String s = String.valueOf(this.b + 1);
        w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 1.0f, 0.0f, 0.0f, 13, null);
        c c0 = c.INSTANCE;
        k0 k00 = k.nonScaledSp(k.bold$default(c0.getTypography(((o)object1), 6).getBody1(), false, 1, null), this.c, ((o)object1), 0, 0);
        t t0 = k.getRobotoFont();
        if(this.d) {
            ((s)(((o)object1))).startReplaceGroup(1173083476);
            v = c0.getColors(((s)(((o)object1))), 6).getTypeRed(((s)(((o)object1))), 0);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(1173160790);
            v = c0.getColors(((s)(((o)object1))), 6).getType1(((s)(((o)object1))), 0);
        }
        ((s)(((o)object1))).endReplaceGroup();
        TextKt.Text--4IGK_g(s, w0, v, 0L, null, null, t0, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((o)object1), 0x180030, 0, 0xFFB8);
        return L.INSTANCE;
    }
}

