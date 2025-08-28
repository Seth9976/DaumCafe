package androidx.core.splashscreen;

import G0.k;
import android.content.res.Resources.Theme;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.Window;
import android.window.SplashScreen.OnExitAnimationListener;
import android.window.SplashScreenView;
import kotlin.jvm.internal.A;

public final class j implements SplashScreen.OnExitAnimationListener {
    public final n a;

    public j(n n0) {
        super();
        this.a = n0;
    }

    @Override  // android.window.SplashScreen$OnExitAnimationListener
    public final void onSplashScreenExit(SplashScreenView splashScreenView0) {
        n n0 = this.a;
        A.checkNotNullParameter(n0, "this$0");
        A.checkNotNullParameter(null, "$exitAnimationListener");
        A.checkNotNullParameter(splashScreenView0, "splashScreenView");
        n0.getClass();
        TypedValue typedValue0 = new TypedValue();
        Resources.Theme resources$Theme0 = n0.getActivity().getTheme();
        Window window0 = n0.getActivity().getWindow();
        boolean z = true;
        if(resources$Theme0.resolveAttribute(0x1010451, typedValue0, true)) {
            window0.setStatusBarColor(typedValue0.data);
        }
        if(resources$Theme0.resolveAttribute(0x1010452, typedValue0, true)) {
            window0.setNavigationBarColor(typedValue0.data);
        }
        if(resources$Theme0.resolveAttribute(0x1010450, typedValue0, true)) {
            if(typedValue0.data == 0) {
                window0.clearFlags(0x80000000);
            }
            else {
                window0.addFlags(0x80000000);
            }
        }
        if(resources$Theme0.resolveAttribute(0x1010605, typedValue0, true)) {
            window0.setNavigationBarContrastEnforced(typedValue0.data != 0);
        }
        if(resources$Theme0.resolveAttribute(0x1010604, typedValue0, true)) {
            if(typedValue0.data == 0) {
                z = false;
            }
            window0.setStatusBarContrastEnforced(z);
        }
        ViewGroup viewGroup0 = (ViewGroup)window0.getDecorView();
        A.checkNotNullExpressionValue(resources$Theme0, "theme");
        u.applyThemesSystemBarAppearance(resources$Theme0, viewGroup0, typedValue0);
        viewGroup0.setOnHierarchyChangeListener(null);
        k.p(window0, n0.j);
        new t(splashScreenView0, n0.getActivity());
        throw null;
    }
}

