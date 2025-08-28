package androidx.fragment.app;

import Q3.K;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import kotlin.jvm.internal.A;

public final class d implements Animation.AnimationListener {
    public final j1 a;
    public final ViewGroup b;
    public final View c;
    public final e d;

    public d(j1 j10, ViewGroup viewGroup0, View view0, e e0) {
        super();
        this.a = j10;
        this.b = viewGroup0;
        this.c = view0;
        this.d = e0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
        A.checkNotNullParameter(animation0, "animation");
        K k0 = new K(this.b, 3, this.c, this.d);
        this.b.post(k0);
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.a + " has ended.");
        }
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
        A.checkNotNullParameter(animation0, "animation");
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
        A.checkNotNullParameter(animation0, "animation");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.a + " has reached onAnimationStart.");
        }
    }
}

