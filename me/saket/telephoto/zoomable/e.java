package me.saket.telephoto.zoomable;

import O.r;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.A;

public abstract class e {
    public static final Painter scaledToMatch-x_KDEd0(Painter painter0, long v, o o0, int v1) {
        A.checkNotNullParameter(painter0, "$this$scaledToMatch");
        ((s)o0).startReplaceableGroup(0xF15932B8);
        r r0 = r.box-impl(v);
        ((s)o0).startReplaceableGroup(0x1E7B2B64);
        boolean z = ((s)o0).changed(painter0);
        boolean z1 = ((s)o0).changed(r0);
        Object object0 = ((s)o0).rememberedValue();
        if((z1 | z) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new d(painter0, (v == r.Companion.getUnspecified-NH-jbRc() || r.isEmpty-impl(v) || painter0.getIntrinsicSize-NH-jbRc() == r.Companion.getUnspecified-NH-jbRc() ? painter0.getIntrinsicSize-NH-jbRc() : r.times-7Ah8Wj8(painter0.getIntrinsicSize-NH-jbRc(), r.getWidth-impl(painter0.getIntrinsicSize-NH-jbRc()) / r.getWidth-impl(v))), null);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return (d)object0;
    }
}

