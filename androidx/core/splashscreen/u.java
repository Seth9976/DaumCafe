package androidx.core.splashscreen;

import G0.k;
import android.content.res.Resources.Theme;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowInsetsController;
import kotlin.jvm.internal.A;

public final class u {
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void applyThemesSystemBarAppearance(Resources.Theme resources$Theme0, View view0) {
        A.checkNotNullParameter(resources$Theme0, "theme");
        A.checkNotNullParameter(view0, "decor");
        u.applyThemesSystemBarAppearance$default(resources$Theme0, view0, null, 4, null);
    }

    public static final void applyThemesSystemBarAppearance(Resources.Theme resources$Theme0, View view0, TypedValue typedValue0) {
        A.checkNotNullParameter(resources$Theme0, "theme");
        A.checkNotNullParameter(view0, "decor");
        A.checkNotNullParameter(typedValue0, "tv");
        int v = !resources$Theme0.resolveAttribute(0x10104E0, typedValue0, true) || typedValue0.data == 0 ? 0 : 8;
        if(resources$Theme0.resolveAttribute(0x101056C, typedValue0, true) && typedValue0.data != 0) {
            v |= 16;
        }
        WindowInsetsController windowInsetsController0 = k.j(view0);
        A.checkNotNull(windowInsetsController0);
        k.u(windowInsetsController0, v);
    }

    public static void applyThemesSystemBarAppearance$default(Resources.Theme resources$Theme0, View view0, TypedValue typedValue0, int v, Object object0) {
        if((v & 4) != 0) {
            typedValue0 = new TypedValue();
        }
        u.applyThemesSystemBarAppearance(resources$Theme0, view0, typedValue0);
    }
}

