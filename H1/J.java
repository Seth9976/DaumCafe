package H1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.G0;

public final class j extends AnimatorListenerAdapter {
    public boolean b;
    public final View c;
    public final Rect d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public j(View view0, Rect rect0, int v, int v1, int v2, int v3) {
        this.c = view0;
        this.d = rect0;
        this.e = v;
        this.f = v1;
        this.g = v2;
        this.h = v3;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        this.b = true;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        if(!this.b) {
            G0.setClipBounds(this.c, this.d);
            Z.a(this.c, this.e, this.f, this.g, this.h);
        }
    }
}

