package Z;

import android.content.Context;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import g0.j;

public abstract class h {
    public static final boolean booleanResource(int v, o o0, int v1) {
        return ((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getBoolean(v);
    }

    public static final float dimensionResource(int v, o o0, int v1) {
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        return j.constructor-impl(context0.getResources().getDimension(v) / e0.getDensity());
    }

    public static final int[] integerArrayResource(int v, o o0, int v1) {
        return ((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getIntArray(v);
    }

    public static final int integerResource(int v, o o0, int v1) {
        return ((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getInteger(v);
    }
}

