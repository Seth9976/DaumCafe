package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.colorspace.i;

public abstract class e0 {
    public static final l0 a;

    static {
        e0.a = f.spring$default(0.0f, 0.0f, null, 7, null);
    }

    public static final Animatable Animatable-8_81llA(long v) {
        b0 b00 = b0.box-impl(v);
        i i0 = b0.getColorSpace-impl(v);
        return new Animatable(b00, ((F0)n.getVectorConverter(b0.Companion).invoke(i0)), null, null, 12, null);
    }

    @kotlin.f
    public static final a2 animateColorAsState-KTwxG1Y(long v, e e0, l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = e0.a;
        }
        if((v2 & 4) != 0) {
            l0 = null;
        }
        return e0.animateColorAsState-euL9pac(v, e0, null, l0, o0, v1 & 0x7E | v1 << 3 & 0x1C00, 4);
    }

    public static final a2 animateColorAsState-euL9pac(long v, e e0, String s, l l0, o o0, int v1, int v2) {
        e e1 = (v2 & 2) == 0 ? e0 : e0.a;
        boolean z = ((s)o0).changed(b0.getColorSpace-impl(v));
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            i i0 = b0.getColorSpace-impl(v);
            object0 = (F0)n.getVectorConverter(b0.Companion).invoke(i0);
            ((s)o0).updateRememberedValue(object0);
        }
        return AnimateAsStateKt.animateValueAsState(b0.box-impl(v), ((F0)object0), e1, null, ((v2 & 4) == 0 ? s : "ColorAnimation"), ((v2 & 8) == 0 ? l0 : null), ((s)o0), v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8);
    }
}

