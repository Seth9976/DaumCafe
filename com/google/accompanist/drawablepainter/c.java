package com.google.accompanist.drawablepainter;

import O.r;
import O.s;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public abstract class c {
    public static final l a;

    static {
        c.a = n.lazy(LazyThreadSafetyMode.NONE, DrawablePainterKt.MAIN_HANDLER.2.INSTANCE);
    }

    public static final long access$getIntrinsicSize(Drawable drawable0) {
        return drawable0.getIntrinsicWidth() < 0 || drawable0.getIntrinsicHeight() < 0 ? r.Companion.getUnspecified-NH-jbRc() : s.Size(drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight());
    }

    public static final Handler access$getMAIN_HANDLER() {
        return (Handler)c.a.getValue();
    }

    public static final Painter rememberDrawablePainter(Drawable drawable0, o o0, int v) {
        androidx.compose.ui.graphics.painter.c c0;
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x68B6FB29);
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x44FAF204);
        boolean z = ((androidx.compose.runtime.s)o0).changed(drawable0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            if(drawable0 == null) {
                object0 = d.INSTANCE;
            }
            else {
                if(drawable0 instanceof ColorDrawable) {
                    c0 = new androidx.compose.ui.graphics.painter.c(e0.Color(((ColorDrawable)drawable0).getColor()), null);
                }
                else {
                    Drawable drawable1 = drawable0.mutate();
                    A.checkNotNullExpressionValue(drawable1, "mutate(...)");
                    c0 = new DrawablePainter(drawable1);
                }
                object0 = c0;
            }
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return (Painter)object0;
    }
}

