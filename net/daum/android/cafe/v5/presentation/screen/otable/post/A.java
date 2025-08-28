package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.q;
import Z.k;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import ud.c;
import ud.f;

public final class a implements q {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            A.checkNotNullParameter(((X0)object0), "$this$CafeButton");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            TextKt.Text--4IGK_g(k.stringResource(Z0.OtablePostFragment_favorite_guide_popup_positive_button, ((o)object1), 0), null, c.INSTANCE.getColors(((o)object1), 6).getTypeOnlyWhite(((o)object1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(((o)object1), 6).getBody3(), false, ((o)object1), 0, 1), ((o)object1), 0, 0, 0xFFFA);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((X0)object0), "$this$CafeButton");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        String s = k.stringResource(Z0.OtablePostFragment_favorite_guide_popup_negative_button, ((o)object1), 0);
        long v = f.nonScaledSp(14, ((o)object1), 6);
        TextKt.Text--4IGK_g(s, null, c.INSTANCE.getColors(((o)object1), 6).getType1(((o)object1), 0), v, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(((o)object1), 6).getBody3(), false, ((o)object1), 0, 1), ((o)object1), 0, 0, 0xFFF2);
        return L.INSTANCE;
    }
}

