package androidx.core.splashscreen;

import android.app.Activity;
import android.content.res.Resources.Theme;
import android.view.View;
import android.view.ViewGroup;
import android.window.SplashScreenView;
import java.time.Duration;
import java.time.Instant;
import kotlin.jvm.internal.A;

public final class s extends SplashScreenViewProvider.ViewImpl {
    public SplashScreenView platformView;

    public s(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        super(activity0);
    }

    @Override  // androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl
    public void createSplashScreenView() {
    }

    @Override  // androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl
    public long getIconAnimationDurationMillis() {
        Duration duration0 = this.getPlatformView().getIconAnimationDuration();
        return duration0 == null ? 0L : duration0.toMillis();
    }

    @Override  // androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl
    public long getIconAnimationStartMillis() {
        Instant instant0 = this.getPlatformView().getIconAnimationStart();
        return instant0 == null ? 0L : instant0.toEpochMilli();
    }

    @Override  // androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl
    public View getIconView() {
        View view0 = this.getPlatformView().getIconView();
        A.checkNotNull(view0);
        return view0;
    }

    public final SplashScreenView getPlatformView() {
        SplashScreenView splashScreenView0 = this.platformView;
        if(splashScreenView0 != null) {
            return splashScreenView0;
        }
        A.throwUninitializedPropertyAccessException("platformView");
        return null;
    }

    @Override  // androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl
    public ViewGroup getSplashScreenView() {
        return this.getSplashScreenView();
    }

    public SplashScreenView getSplashScreenView() {
        return this.getPlatformView();
    }

    @Override  // androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl
    public void remove() {
        this.getPlatformView().remove();
        Resources.Theme resources$Theme0 = this.getActivity().getTheme();
        A.checkNotNullExpressionValue(resources$Theme0, "activity.theme");
        View view0 = this.getActivity().getWindow().getDecorView();
        A.checkNotNullExpressionValue(view0, "activity.window.decorView");
        u.applyThemesSystemBarAppearance$default(resources$Theme0, view0, null, 4, null);
    }

    public final void setPlatformView(SplashScreenView splashScreenView0) {
        A.checkNotNullParameter(splashScreenView0, "<set-?>");
        this.platformView = splashScreenView0;
    }
}

