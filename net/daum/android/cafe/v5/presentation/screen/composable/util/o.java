package net.daum.android.cafe.v5.presentation.screen.composable.util;

import O.i;
import O.j;
import Z7.B;
import android.view.View;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.input.nestedscroll.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public abstract class o {
    public static final int access$getScrollAxes-k-4lQ0M(long v) {
        int v1 = Math.abs(i.getX-impl(v)) >= 0.5f ? 1 : 0;
        return Math.abs(i.getY-impl(v)) >= 0.5f ? v1 | 2 : v1;
    }

    public static final long access$toOffset-Uv8p0NA(int[] arr_v, long v) {
        float f = Float.compare(i.getX-impl(v), 0.0f) < 0 ? B.coerceAtLeast(((float)arr_v[0]) * -1.0f, i.getX-impl(v)) : B.coerceAtMost(((float)arr_v[0]) * -1.0f, i.getX-impl(v));
        return Float.compare(i.getY-impl(v), 0.0f) < 0 ? j.Offset(f, B.coerceAtLeast(((float)arr_v[1]) * -1.0f, i.getY-impl(v))) : j.Offset(f, B.coerceAtMost(((float)arr_v[1]) * -1.0f, i.getY-impl(v)));
    }

    public static final int access$toViewType-GyEprt8(int v) {
        return !e.equals-impl0(v, e.Companion.getDrag-WNlRxjI());
    }

    public static final float access$toViewVelocity(float f) [...] // Inlined contents

    public static final int composeToViewOffset(float f) {
        return f >= 0.0f ? -((int)(((float)Math.ceil(f)))) : -((int)(((float)Math.floor(f))));
    }

    public static final a rememberCafeNestedScrollInteropConnection(View view0, U7.a a0, androidx.compose.runtime.o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            view0 = (View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView());
        }
        if((v1 & 2) != 0) {
            Object object0 = ((s)o0).rememberedValue();
            if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.composable.ad.e(10);
                ((s)o0).updateRememberedValue(object0);
            }
            a0 = (U7.a)object0;
        }
        boolean z = ((s)o0).changed(view0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object1 = new n(view0, a0);
            ((s)o0).updateRememberedValue(object1);
        }
        return (n)object1;
    }
}

