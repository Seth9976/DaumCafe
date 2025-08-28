package d1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources.NotFoundException;
import android.util.Log;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import u0.h;

public abstract class d {
    public static final int[] a;
    public static final int[] b;

    static {
        d.a = new int[]{0x10100A0};
        d.b = new int[]{0xFEFEFF60};
    }

    public static final int[] getCheckedStateSet() {
        return d.a;
    }

    public static final int[] getUncheckedStateSet() {
        return d.b;
    }

    public static final b0 resolveCheckedColor(Context context0, int v, boolean z, Boolean boolean0) {
        ColorStateList colorStateList0;
        if(v == 0) {
            return null;
        }
        if(boolean0 != null) {
            Configuration configuration0 = new Configuration();
            configuration0.uiMode = boolean0.booleanValue() ? 0x20 : 16;
            context0 = context0.createConfigurationContext(configuration0);
        }
        try {
            colorStateList0 = h.getColorStateList(context0, v);
        }
        catch(Resources.NotFoundException resources$NotFoundException0) {
            Log.w("GlanceAppWidget", "Could not resolve the checked color", resources$NotFoundException0);
            return null;
        }
        if(colorStateList0 == null) {
            return null;
        }
        return z ? b0.box-impl(e0.Color(colorStateList0.getColorForState(d.a, colorStateList0.getDefaultColor()))) : b0.box-impl(e0.Color(colorStateList0.getColorForState(d.b, colorStateList0.getDefaultColor())));
    }

    public static b0 resolveCheckedColor$default(Context context0, int v, boolean z, Boolean boolean0, int v1, Object object0) {
        if((v1 & 8) != 0) {
            boolean0 = null;
        }
        return d.resolveCheckedColor(context0, v, z, boolean0);
    }
}

