package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;

public final class g extends AnimatorListenerAdapter {
    public final ViewGroup b;
    public final View c;
    public final boolean d;
    public final j1 e;
    public final h f;

    public g(ViewGroup viewGroup0, View view0, boolean z, j1 j10, h h0) {
        this.b = viewGroup0;
        this.c = view0;
        this.d = z;
        this.e = j10;
        this.f = h0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        A.checkNotNullParameter(animator0, "anim");
        ViewGroup viewGroup0 = this.b;
        View view0 = this.c;
        viewGroup0.endViewTransition(view0);
        j1 j10 = this.e;
        if(this.d) {
            A.checkNotNullExpressionValue(view0, "viewToAnimate");
            j10.getFinalState().applyState(view0, viewGroup0);
        }
        this.f.getAnimatorInfo().getOperation().completeEffect(this.f);
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animator from operation " + j10 + " has ended.");
        }
    }
}

