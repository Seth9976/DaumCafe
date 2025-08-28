package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.p;
import Z.g;
import Z.k;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;

public final class a implements p {
    public final boolean b;
    public final int c;
    public final float d;
    public final U7.a e;
    public final int f;
    public final boolean g;
    public final U7.a h;

    public a(boolean z, int v, float f, U7.a a0, int v1, boolean z1, U7.a a1) {
        super();
        this.b = z;
        this.c = v;
        this.d = f;
        this.e = a0;
        this.f = v1;
        this.g = z1;
        this.h = a1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        long v;
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Painter painter0 = g.painterResource((this.b ? S0.ic_20_comment2 : S0.ic_20_comment), ((o)object0), 0);
        String s = k.stringResource(Z0.OcafeCommentLikeCountLayout_comment, ((o)object0), 0);
        String s1 = x.getFormattedCount(this.c);
        float f = this.d;
        c.a(null, painter0, s, s1, f, 0L, this.e, ((o)object0), 0, 33);
        w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, (this.f < 10000 ? 6.0f : 10.0f), 0.0f, 0.0f, 0.0f, 14, null);
        Painter painter1 = g.painterResource((this.g ? S0.ic_20_like_on : S0.ic_20_like), ((o)object0), 0);
        String s2 = k.stringResource(Z0.OcafeCommentLikeCountLayout_recommend, ((o)object0), 0);
        String s3 = x.getFormattedCount(this.f);
        if(this.g) {
            ((s)(((o)object0))).startReplaceGroup(-2054252105);
            v = ud.c.INSTANCE.getColors(((s)(((o)object0))), 6).getTypeRed(((s)(((o)object0))), 0);
        }
        else {
            ((s)(((o)object0))).startReplaceGroup(-2054250955);
            v = ((k0)((s)(((o)object0))).consume(TextKt.getLocalTextStyle())).getColor-0d7_KjU();
        }
        ((s)(((o)object0))).endReplaceGroup();
        c.a(w0, painter1, s2, s3, f, v, this.h, ((o)object0), 0, 0);
        return L.INSTANCE;
    }
}

