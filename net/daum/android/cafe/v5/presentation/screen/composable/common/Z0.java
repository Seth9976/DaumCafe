package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import g0.d;
import g0.e;
import java.util.List;

public final class z0 implements p {
    public final i b;
    public final k0 c;
    public final float d;
    public final int e;
    public final boolean f;

    public z0(i i0, k0 k00, float f, int v, boolean z) {
        super();
        this.b = i0;
        this.c = k00;
        this.d = f;
        this.e = v;
        this.f = z;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        ((s)(((o)object0))).startReplaceGroup(0xDA01C98F);
        long v = d.Constraints$default(0, ((int)this.d), 0, 0, 13, null);
        Object object2 = ((s)(((o)object0))).consume(CompositionLocalsKt.getLocalDensity());
        Object object3 = ((s)(((o)object0))).consume(CompositionLocalsKt.getLocalFontFamilyResolver());
        List list0 = this.b.getSpanStyles();
        Object object4 = B.Paragraph-UdtVg6A$default(this.b.getText(), this.c, v, ((e)object2), ((androidx.compose.ui.text.font.s)object3), list0, null, this.e, this.f, 0x40, null);
        ((s)(((o)object0))).endReplaceGroup();
        return object4;
    }
}

