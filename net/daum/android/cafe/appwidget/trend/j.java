package net.daum.android.cafe.appwidget.trend;

import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.k0;
import androidx.glance.ImageKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.layout.t;
import androidx.glance.layout.v;
import androidx.glance.w;
import androidx.glance.y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.appwidget.composable.d;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import ud.c;
import ud.k;

public final class j implements q {
    public final int b;
    public final boolean c;
    public final Keyword d;

    public j(Keyword homeTrendKeywordItem$Keyword0, int v, boolean z) {
        super();
        this.b = v;
        this.c = z;
        this.d = homeTrendKeywordItem$Keyword0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        ((Integer)object2).intValue();
        A.checkNotNullParameter(((t)object0), "$this$Row");
        w w0 = y.Companion;
        y y0 = v.height-3ABfNKs(v.width-3ABfNKs(w0, 18.0f), 24.0f);
        ImageKt.Image-GCr5PR4(ImageKt.ImageProvider(this.b), "", y0, 0, null, ((o)object1), 0x30, 24);
        if(this.c) {
            ((s)(((o)object1))).startReplaceGroup(0xFCA354FE);
            SpacerKt.Spacer(v.width-3ABfNKs(w0, 4.0f), ((s)(((o)object1))), 0, 0);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(0x974243B1);
        }
        ((s)(((o)object1))).endReplaceGroup();
        long v = c.INSTANCE.getColors(((o)object1), 6).getTypeOnlyWhite(((o)object1), 0);
        k0 k00 = k.bold$default(c.INSTANCE.getTypography(((o)object1), 6).getBody2(), false, 1, null);
        d.CafeGlanceText-ok3c9kE(null, this.d.getTerm(), v, k00, null, null, 1, ((o)object1), 0x180000, 49);
        return L.INSTANCE;
    }
}

