package androidx.core.splashscreen;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.window.SplashScreenView;
import kotlin.jvm.internal.A;

public final class t {
    public final SplashScreenViewProvider.ViewImpl a;

    public t(Activity activity0) {
        A.checkNotNullParameter(activity0, "ctx");
        super();
        SplashScreenViewProvider.ViewImpl splashScreenViewProvider$ViewImpl0 = Build.VERSION.SDK_INT >= 0x1F ? new s(activity0) : new SplashScreenViewProvider.ViewImpl(activity0);
        splashScreenViewProvider$ViewImpl0.createSplashScreenView();
        this.a = splashScreenViewProvider$ViewImpl0;
    }

    public t(SplashScreenView splashScreenView0, Activity activity0) {
        A.checkNotNullParameter(splashScreenView0, "platformView");
        A.checkNotNullParameter(activity0, "ctx");
        this(activity0);
        ((s)this.a).setPlatformView(splashScreenView0);
    }

    public final long getIconAnimationDurationMillis() {
        return this.a.getIconAnimationDurationMillis();
    }

    public final long getIconAnimationStartMillis() {
        return this.a.getIconAnimationStartMillis();
    }

    public final View getIconView() {
        return this.a.getIconView();
    }

    public final View getView() {
        return this.a.getSplashScreenView();
    }

    public final void remove() {
        this.a.remove();
    }
}

