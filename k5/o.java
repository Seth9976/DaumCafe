package k5;

import H0.b;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import m5.c;
import x0.l;

public abstract class o {
    public static float a(String[] arr_s, int v) {
        float f = Float.parseFloat(arr_s[v]);
        if(f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
        }
        return f;
    }

    // 去混淆评级： 低(20)
    public static boolean b(String s, String s1) {
        return s.startsWith(s1 + "(") && s.endsWith(")");
    }

    public static int resolveThemeDuration(Context context0, int v, int v1) {
        return c.resolveInteger(context0, v, v1);
    }

    public static TimeInterpolator resolveThemeInterpolator(Context context0, int v, TimeInterpolator timeInterpolator0) {
        TypedValue typedValue0 = new TypedValue();
        if(!context0.getTheme().resolveAttribute(v, typedValue0, true)) {
            return timeInterpolator0;
        }
        if(typedValue0.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String s = String.valueOf(typedValue0.string);
        if(!o.b(s, "cubic-bezier") && !o.b(s, "path")) {
            return AnimationUtils.loadInterpolator(context0, typedValue0.resourceId);
        }
        if(o.b(s, "cubic-bezier")) {
            String[] arr_s = s.substring(13, s.length() - 1).split(",");
            if(arr_s.length != 4) {
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + arr_s.length);
            }
            return b.create(o.a(arr_s, 0), o.a(arr_s, 1), o.a(arr_s, 2), o.a(arr_s, 3));
        }
        if(!o.b(s, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: " + s);
        }
        return b.create(l.createPathFromPathData(s.substring(5, s.length() - 1)));
    }
}

