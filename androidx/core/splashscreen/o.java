package androidx.core.splashscreen;

import N5.a;
import android.app.Activity;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.A;

public class o {
    public final Activity a;
    public int b;
    public Integer c;
    public Integer d;
    public Drawable e;
    public boolean f;
    public p g;
    public t h;

    public o(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        super();
        this.a = activity0;
        this.g = new a(26);
    }

    public final void a(Resources.Theme resources$Theme0, TypedValue typedValue0) {
        A.checkNotNullParameter(resources$Theme0, "currentTheme");
        A.checkNotNullParameter(typedValue0, "typedValue");
        if(resources$Theme0.resolveAttribute(b.postSplashScreenTheme, typedValue0, true)) {
            int v = typedValue0.resourceId;
            this.b = v;
            if(v != 0) {
                this.a.setTheme(v);
            }
        }
    }

    public static final t access$getMSplashScreenViewProvider$p(o o0) {
        return o0.h;
    }

    public static final void access$setMSplashScreenViewProvider$p(o o0, t t0) {
        o0.h = t0;
    }

    public final void dispatchOnExitAnimation(t t0) {
        A.checkNotNullParameter(t0, "splashScreenViewProvider");
    }

    public final Activity getActivity() {
        return this.a;
    }

    public final Integer getBackgroundColor() {
        return this.d;
    }

    public final Integer getBackgroundResId() {
        return this.c;
    }

    public final int getFinalThemeId() {
        return this.b;
    }

    public final boolean getHasBackground() {
        return this.f;
    }

    public final Drawable getIcon() {
        return this.e;
    }

    public final p getSplashScreenWaitPredicate() {
        return this.g;
    }

    public void install() {
        TypedValue typedValue0 = new TypedValue();
        Resources.Theme resources$Theme0 = this.a.getTheme();
        boolean z = true;
        if(resources$Theme0.resolveAttribute(b.windowSplashScreenBackground, typedValue0, true)) {
            this.c = typedValue0.resourceId;
            this.d = typedValue0.data;
        }
        if(resources$Theme0.resolveAttribute(b.windowSplashScreenAnimatedIcon, typedValue0, true)) {
            this.e = resources$Theme0.getDrawable(typedValue0.resourceId);
        }
        if(resources$Theme0.resolveAttribute(b.splashScreenIconSize, typedValue0, true)) {
            if(typedValue0.resourceId != c.splashscreen_icon_size_with_background) {
                z = false;
            }
            this.f = z;
        }
        A.checkNotNullExpressionValue(resources$Theme0, "currentTheme");
        this.a(resources$Theme0, typedValue0);
    }

    public final void setBackgroundColor(Integer integer0) {
        this.d = integer0;
    }

    public final void setBackgroundResId(Integer integer0) {
        this.c = integer0;
    }

    public final void setFinalThemeId(int v) {
        this.b = v;
    }

    public final void setHasBackground(boolean z) {
        this.f = z;
    }

    public final void setIcon(Drawable drawable0) {
        this.e = drawable0;
    }

    public void setKeepOnScreenCondition(p p0) {
        A.checkNotNullParameter(p0, "keepOnScreenCondition");
        this.g = p0;
        View view0 = this.a.findViewById(0x1020002);
        view0.getViewTreeObserver().addOnPreDrawListener(new h(this, view0));
    }

    public void setOnExitAnimationListener(q q0) {
        float f;
        A.checkNotNullParameter(q0, "exitAnimationListener");
        Activity activity0 = this.a;
        t t0 = new t(activity0);
        Integer integer0 = this.c;
        Integer integer1 = this.d;
        View view0 = t0.getView();
        if(integer0 != null && ((int)integer0) != 0) {
            view0.setBackgroundResource(((int)integer0));
        }
        else if(integer1 == null) {
            view0.setBackground(activity0.getWindow().getDecorView().getBackground());
        }
        else {
            view0.setBackgroundColor(((int)integer1));
        }
        Drawable drawable0 = this.e;
        if(drawable0 != null) {
            ImageView imageView0 = (ImageView)view0.findViewById(e.splashscreen_icon_view);
            if(this.f) {
                Drawable drawable1 = imageView0.getContext().getDrawable(d.icon_background);
                f = imageView0.getResources().getDimension(c.splashscreen_icon_size_with_background) * 0.666667f;
                if(drawable1 != null) {
                    imageView0.setBackground(new androidx.core.splashscreen.a(drawable1, f));
                }
            }
            else {
                f = imageView0.getResources().getDimension(c.splashscreen_icon_size_no_background) * 0.666667f;
            }
            imageView0.setImageDrawable(new androidx.core.splashscreen.a(drawable0, f));
        }
        view0.addOnLayoutChangeListener(new i(this, t0));
    }

    public final void setSplashScreenWaitPredicate(p p0) {
        A.checkNotNullParameter(p0, "<set-?>");
        this.g = p0;
    }
}

