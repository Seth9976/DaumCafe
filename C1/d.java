package c1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.RemoteViews;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import d1.a;
import d1.c;
import d1.e;
import kotlin.NoWhenBranchMatchedException;

public abstract class d {
    public static final long a;

    static {
        d.a = b0.Companion.getBlack-0d7_KjU();
    }

    public static final ColorStateList a(c c0, Context context0, boolean z) {
        long v = c0.getColor-XeAY9LY(context0, z, true);
        long v1 = c0.getColor-XeAY9LY(context0, z, false);
        return new ColorStateList(new int[][]{d1.d.getCheckedStateSet(), new int[0]}, new int[]{e0.toArgb-8_81llA(v), e0.toArgb-8_81llA(v1)});
    }

    public static final long getCheckableColorProviderFallbackColor() {
        return d.a;
    }

    public static final long getColor(a a0, Context context0, boolean z) {
        b0 b00;
        if(a0 instanceof c) {
            b00 = b0.box-impl(((c)a0).getColor-XeAY9LY(context0, e1.c.isNightMode(context0), z));
            return b00 == null ? d.a : b00.unbox-impl();
        }
        if(!(a0 instanceof e)) {
            throw new NoWhenBranchMatchedException();
        }
        b00 = d1.d.resolveCheckedColor$default(context0, ((e)a0).getResId(), z, null, 8, null);
        return b00 == null ? d.a : b00.unbox-impl();
    }

    public static final void setImageViewColorFilter-mxwnekA(RemoteViews remoteViews0, int v, long v1) {
        C.setImageViewColorFilter(remoteViews0, v, e0.toArgb-8_81llA(v1));
    }

    public static final c1.e toDayNightColorStateList(c c0, Context context0) {
        return new c1.e(d.a(c0, context0, false), d.a(c0, context0, true));
    }
}

