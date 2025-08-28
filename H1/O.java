package H1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.G0;

public final class o extends AnimatorListenerAdapter {
    public final View b;
    public boolean c;

    public o(View view0) {
        super();
        this.c = false;
        this.b = view0;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        View view0 = this.b;
        Z.a.setTransitionAlpha(view0, 1.0f);
        if(this.c) {
            view0.setLayerType(0, null);
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        View view0 = this.b;
        if(G0.hasOverlappingRendering(view0) && view0.getLayerType() == 0) {
            this.c = true;
            view0.setLayerType(2, null);
        }
    }
}

