package androidx.core.splashscreen;

import T1.a;
import android.app.Activity;
import android.content.res.Resources.Theme;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup.OnHierarchyChangeListener;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import androidx.compose.ui.platform.f1;
import kotlin.jvm.internal.A;
import u4.h0;

public final class n extends o {
    public ViewTreeObserver.OnPreDrawListener i;
    public boolean j;
    public final l k;

    public n(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        super(activity0);
        this.j = true;
        this.k = new l(this, activity0);
    }

    public final boolean computeDecorFitsWindow(SplashScreenView splashScreenView0) {
        A.checkNotNullParameter(splashScreenView0, "child");
        WindowInsets windowInsets0 = f1.e().build();
        A.checkNotNullExpressionValue(windowInsets0, "Builder().build()");
        Rect rect0 = new Rect(0x80000000, 0x80000000, 0x7FFFFFFF, 0x7FFFFFFF);
        return windowInsets0 != h0.b(splashScreenView0).computeSystemWindowInsets(windowInsets0, rect0) || !rect0.isEmpty();
    }

    public final ViewGroup.OnHierarchyChangeListener getHierarchyListener() {
        return this.k;
    }

    public final boolean getMDecorFitWindowInsets() {
        return this.j;
    }

    public final ViewTreeObserver.OnPreDrawListener getPreDrawListener() {
        return this.i;
    }

    @Override  // androidx.core.splashscreen.o
    public void install() {
        Resources.Theme resources$Theme0 = this.getActivity().getTheme();
        A.checkNotNullExpressionValue(resources$Theme0, "activity.theme");
        this.a(resources$Theme0, new TypedValue());
        ((ViewGroup)this.getActivity().getWindow().getDecorView()).setOnHierarchyChangeListener(this.k);
    }

    @Override  // androidx.core.splashscreen.o
    public void setKeepOnScreenCondition(p p0) {
        A.checkNotNullParameter(p0, "keepOnScreenCondition");
        this.setSplashScreenWaitPredicate(p0);
        View view0 = this.getActivity().findViewById(0x1020002);
        ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
        if(this.i != null && viewTreeObserver0.isAlive()) {
            viewTreeObserver0.removeOnPreDrawListener(this.i);
        }
        m m0 = new m(this, view0);
        this.i = m0;
        viewTreeObserver0.addOnPreDrawListener(m0);
    }

    public final void setMDecorFitWindowInsets(boolean z) {
        this.j = z;
    }

    @Override  // androidx.core.splashscreen.o
    public void setOnExitAnimationListener(q q0) {
        A.checkNotNullParameter(q0, "exitAnimationListener");
        a.B(a.r(this.getActivity()), new j(this));
    }

    public final void setPreDrawListener(ViewTreeObserver.OnPreDrawListener viewTreeObserver$OnPreDrawListener0) {
        this.i = viewTreeObserver$OnPreDrawListener0;
    }
}

