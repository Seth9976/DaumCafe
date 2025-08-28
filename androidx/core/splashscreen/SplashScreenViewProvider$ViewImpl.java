package androidx.core.splashscreen;

import U7.a;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public class SplashScreenViewProvider.ViewImpl {
    public final Activity a;
    public final l b;

    public SplashScreenViewProvider.ViewImpl(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        super();
        this.a = activity0;
        this.b = n.lazy(new a() {
            {
                SplashScreenViewProvider.ViewImpl.this = splashScreenViewProvider$ViewImpl0;
                super(0);
            }

            public final ViewGroup invoke() {
                View view0 = View.inflate(SplashScreenViewProvider.ViewImpl.this.getActivity(), f.splash_screen_view, null);
                if(view0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                }
                return (ViewGroup)view0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public void createSplashScreenView() {
        View view0 = ((ViewGroup)this.a.findViewById(0x1020002)).getRootView();
        ViewGroup viewGroup0 = view0 instanceof ViewGroup ? ((ViewGroup)view0) : null;
        if(viewGroup0 != null) {
            viewGroup0.addView(((ViewGroup)this.b.getValue()));
        }
    }

    public final Activity getActivity() {
        return this.a;
    }

    public long getIconAnimationDurationMillis() {
        return 0L;
    }

    public long getIconAnimationStartMillis() {
        return 0L;
    }

    public View getIconView() {
        View view0 = this.getSplashScreenView().findViewById(e.splashscreen_icon_view);
        A.checkNotNullExpressionValue(view0, "splashScreenView.findVie…d.splashscreen_icon_view)");
        return view0;
    }

    public ViewGroup getSplashScreenView() {
        return (ViewGroup)this.b.getValue();
    }

    public void remove() {
        ViewParent viewParent0 = this.getSplashScreenView().getParent();
        ViewGroup viewGroup0 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
        if(viewGroup0 != null) {
            viewGroup0.removeView(this.getSplashScreenView());
        }
    }
}

