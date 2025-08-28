package net.daum.android.cafe.v5.presentation.screen.composable.common;

import O.j;
import U7.l;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import g0.e;
import kotlin.jvm.internal.A;

public final class m0 implements q {
    public final long b;

    public m0(long v) {
        super();
        this.b = v;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        ((Integer)object2).intValue();
        A.checkNotNullParameter(((w)object0), "$this$conditional");
        ((s)(((o)object1))).startReplaceGroup(-1105376031);
        e e0 = (e)((s)(((o)object1))).consume(CompositionLocalsKt.getLocalDensity());
        float f = e0.toPx-0680j_4(4.0f);
        long v = j.Offset(e0.toPx-0680j_4(8.0f), e0.toPx-0680j_4(8.0f));
        t t0 = w.Companion;
        long v1 = this.b;
        boolean z = ((s)(((o)object1))).changed(v1);
        boolean z1 = ((s)(((o)object1))).changed(v);
        boolean z2 = ((s)(((o)object1))).changed(f);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new i0(v1, v, f);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        Object object4 = ((w)object0).then(i.drawWithContent(t0, ((l)object3)));
        ((s)(((o)object1))).endReplaceGroup();
        return object4;
    }
}

