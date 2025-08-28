package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import Tb.l;
import U7.p;
import Z.g;
import Z.k;
import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.t;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import java.time.OffsetDateTime;
import java.util.Date;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.K;
import ud.c;

public final class r implements p {
    public final Y0 b;
    public final String c;
    public final long d;
    public final Context e;
    public final OffsetDateTime f;
    public final boolean g;

    public r(Y0 y00, String s, long v, Context context0, OffsetDateTime offsetDateTime0, boolean z) {
        super();
        this.b = y00;
        this.c = s;
        this.d = v;
        this.e = context0;
        this.f = offsetDateTime0;
        this.g = z;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = this.b.weight(w.Companion, 1.0f, false);
        int v = Q.Companion.getEllipsis-gIe3tQ8();
        t t0 = w.Companion;
        TextKt.Text--4IGK_g(this.c, w0, this.d, 0L, null, null, null, 0L, null, null, 0L, v, false, 1, 0, null, null, ((o)object0), 0, 0xC30, 0x1D7F8);
        w w1 = SizeKt.sizeIn-qDBjuR0$default(t0, 12.0f, 0.0f, 0.0f, 0.0f, 14, null);
        long v1 = c.INSTANCE.getColors(((o)object0), 6).getLine2(((o)object0), 0);
        TextKt.Text--4IGK_g(k.stringResource(Z0.center_dot, ((o)object0), 0), w1, v1, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0x30, 0, 0x1FFF8);
        Date date0 = l.toDate(this.f);
        String s = K.formatTimeline(this.e, date0);
        A.checkNotNullExpressionValue(s, "formatTimeline(...)");
        TextKt.Text--4IGK_g(s, null, this.d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, ((o)object0), 0, 0xC00, 0x1DFFA);
        if(this.g) {
            ((s)(((o)object0))).startReplaceGroup(0x93AD19E1);
            w w2 = SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t0, 3.0f, 0.0f, 0.0f, 0.0f, 14, null), 10.0f);
            ImageKt.Image(g.painterResource(S0.badge_56_new, ((s)(((o)object0))), 0), null, w2, null, null, 0.0f, null, ((s)(((o)object0))), 0x1B0, 120);
            ((s)(((o)object0))).endReplaceGroup();
            return L.INSTANCE;
        }
        ((s)(((o)object0))).startReplaceGroup(0x936BA50C);
        ((s)(((o)object0))).endReplaceGroup();
        return L.INSTANCE;
    }
}

