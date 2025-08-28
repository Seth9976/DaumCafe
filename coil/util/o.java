package coil.util;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import coil.request.b;
import coil.request.l;
import coil.size.ViewSizeResolver;
import coil.size.f;
import coil.size.h;
import j2.d;
import kotlin.NoWhenBranchMatchedException;

public abstract class o {
    public static final b a;

    static {
        o.a = new b(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 0x7FFF, null);
    }

    public static final boolean getAllowInexactSize(l l0) {
        switch(n.$EnumSwitchMapping$0[l0.getPrecision().ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            case 3: {
                return l0.getDefined().getSizeResolver() == null && l0.getSizeResolver() instanceof f || l0.getTarget() instanceof d && l0.getSizeResolver() instanceof ViewSizeResolver && ((j2.b)(((d)l0.getTarget()))).getView() instanceof ImageView && ((j2.b)(((d)l0.getTarget()))).getView() == ((h)(((ViewSizeResolver)l0.getSizeResolver()))).getView();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final b getDEFAULT_REQUEST_OPTIONS() {
        return o.a;
    }

    public static final Drawable getDrawableCompat(l l0, Drawable drawable0, Integer integer0, Drawable drawable1) {
        if(drawable0 == null) {
            if(integer0 != null) {
                return ((int)integer0) == 0 ? null : coil.util.d.getDrawableCompat(l0.getContext(), ((int)integer0));
            }
            return drawable1;
        }
        return drawable0;
    }
}

