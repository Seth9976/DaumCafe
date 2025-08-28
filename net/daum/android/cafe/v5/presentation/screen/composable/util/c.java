package net.daum.android.cafe.v5.presentation.screen.composable.util;

import U7.l;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.r;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;

public abstract class c {
    public static final w borderBottom(w w0, r r0, o o0, int v) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(r0, "border");
        t t0 = w.Companion;
        boolean z = (v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(r0) || (v & 0x30) == 0x20;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new b(r0, 0);
            ((s)o0).updateRememberedValue(object0);
        }
        return w0.then(PaddingKt.padding-qDBjuR0$default(i.drawBehind(t0, ((l)object0)), 0.0f, 0.0f, 0.0f, r0.getWidth-D9Ej5fM(), 7, null));
    }

    public static final w borderTop(w w0, r r0, o o0, int v) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(r0, "border");
        t t0 = w.Companion;
        boolean z = (v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(r0) || (v & 0x30) == 0x20;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new b(r0, 1);
            ((s)o0).updateRememberedValue(object0);
        }
        return w0.then(PaddingKt.padding-qDBjuR0$default(i.drawBehind(t0, ((l)object0)), 0.0f, r0.getWidth-D9Ej5fM(), 0.0f, 0.0f, 13, null));
    }
}

