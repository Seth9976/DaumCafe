package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import kotlin.jvm.internal.A;

public final class e extends e1 {
    public final f c;

    public e(f f0) {
        A.checkNotNullParameter(f0, "animationInfo");
        super();
        this.c = f0;
    }

    public final f getAnimationInfo() {
        return this.c;
    }

    @Override  // androidx.fragment.app.e1
    public void onCancel(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        j1 j10 = this.c.getOperation();
        View view0 = j10.getFragment().mView;
        view0.clearAnimation();
        viewGroup0.endViewTransition(view0);
        this.c.getOperation().completeEffect(this);
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animation from operation " + j10 + " has been cancelled.");
        }
    }

    @Override  // androidx.fragment.app.e1
    public void onCommit(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        f f0 = this.c;
        if(f0.isVisibilityUnchanged()) {
            f0.getOperation().completeEffect(this);
            return;
        }
        Context context0 = viewGroup0.getContext();
        j1 j10 = f0.getOperation();
        View view0 = j10.getFragment().mView;
        A.checkNotNullExpressionValue(context0, "context");
        P p0 = f0.getAnimation(context0);
        if(p0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation0 = p0.animation;
        if(animation0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if(j10.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
            view0.startAnimation(animation0);
            f0.getOperation().completeEffect(this);
            return;
        }
        viewGroup0.startViewTransition(view0);
        Q q0 = new Q(animation0, viewGroup0, view0);
        q0.setAnimationListener(new d(j10, viewGroup0, view0, this));
        view0.startAnimation(q0);
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animation from operation " + j10 + " has started.");
        }
    }
}

