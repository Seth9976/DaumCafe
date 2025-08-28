package M2;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import m.a;
import u0.h;
import w0.t;

public abstract class e {
    public static volatile boolean a = true;

    public static Drawable a(Context context0, Context context1, int v, Resources.Theme resources$Theme0) {
        if(e.a) {
            try {
                return e.b(context1, v, resources$Theme0);
            }
            catch(NoClassDefFoundError unused_ex) {
            }
            catch(IllegalStateException illegalStateException0) {
                goto label_5;
            }
            catch(Resources.NotFoundException unused_ex) {
                goto label_8;
            }
            e.a = false;
            goto label_8;
        label_5:
            if(context0.getPackageName().equals(context1.getPackageName())) {
                throw illegalStateException0;
            }
            return h.getDrawable(context1, v);
        }
    label_8:
        if(resources$Theme0 == null) {
            resources$Theme0 = context1.getTheme();
        }
        return t.getDrawable(context1.getResources(), v, resources$Theme0);
    }

    public static Drawable b(Context context0, int v, Resources.Theme resources$Theme0) {
        if(resources$Theme0 != null) {
            p.e e0 = new p.e(context0, resources$Theme0);
            e0.applyOverrideConfiguration(resources$Theme0.getResources().getConfiguration());
            context0 = e0;
        }
        return a.getDrawable(context0, v);
    }

    public static Drawable getDrawable(Context context0, int v, Resources.Theme resources$Theme0) {
        return e.a(context0, context0, v, resources$Theme0);
    }

    public static Drawable getDrawable(Context context0, Context context1, int v) {
        return e.a(context0, context1, v, null);
    }
}

