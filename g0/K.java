package G0;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.Window;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import java.util.List;

public abstract class k {
    public static Insets C(WindowInsetsAnimationController windowInsetsAnimationController0) {
        return windowInsetsAnimationController0.getShownStateInsets();
    }

    public static int a() {
        return 8;
    }

    public static ApplicationExitInfo f(Object object0) [...] // Inlined contents

    public static Insets g(WindowInsetsAnimationController windowInsetsAnimationController0) {
        return windowInsetsAnimationController0.getCurrentInsets();
    }

    public static WindowInsetsAnimation h(int v, Interpolator interpolator0, long v1) {
        return new WindowInsetsAnimation(v, interpolator0, v1);
    }

    public static WindowInsetsAnimationController i(Object object0) [...] // Inlined contents

    public static List m(ActivityManager activityManager0) {
        return activityManager0.getHistoricalProcessExitReasons(null, 0, 0);
    }

    public static void n() {
    }

    public static void p(Window window0, boolean z) {
        window0.setDecorFitsSystemWindows(z);
    }

    public static void r(WindowInsetsAnimationController windowInsetsAnimationController0, Insets insets0) {
        windowInsetsAnimationController0.setInsetsAndAlpha(insets0, 1.0f, 0.0f);
    }

    public static void s(WindowInsetsAnimationController windowInsetsAnimationController0, boolean z) {
        windowInsetsAnimationController0.finish(z);
    }

    public static void t(WindowInsetsController windowInsetsController0) {
        windowInsetsController0.setSystemBarsBehavior(2);
    }

    public static void u(WindowInsetsController windowInsetsController0, int v) {
        windowInsetsController0.setSystemBarsAppearance(v, 24);
    }

    public static void v(WindowInsetsController windowInsetsController0, int v, CancellationSignal cancellationSignal0, WindowInsetsAnimationControlListener windowInsetsAnimationControlListener0) {
        windowInsetsController0.controlWindowInsetsAnimation(v, -1L, null, cancellationSignal0, windowInsetsAnimationControlListener0);
    }

    public static boolean x(WindowInsetsAnimationController windowInsetsAnimationController0) {
        return windowInsetsAnimationController0.isReady();
    }

    public static Insets y(WindowInsetsAnimationController windowInsetsAnimationController0) {
        return windowInsetsAnimationController0.getHiddenStateInsets();
    }
}

