package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.d;
import kotlin.jvm.internal.A;

public final class h extends e1 {
    public final f c;
    public AnimatorSet d;

    public h(f f0) {
        A.checkNotNullParameter(f0, "animatorInfo");
        super();
        this.c = f0;
    }

    public final AnimatorSet getAnimator() {
        return this.d;
    }

    public final f getAnimatorInfo() {
        return this.c;
    }

    @Override  // androidx.fragment.app.e1
    public boolean isSeekingSupported() {
        return true;
    }

    @Override  // androidx.fragment.app.e1
    public void onCancel(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        AnimatorSet animatorSet0 = this.d;
        f f0 = this.c;
        if(animatorSet0 == null) {
            f0.getOperation().completeEffect(this);
            return;
        }
        j1 j10 = f0.getOperation();
        if(j10.isSeeking()) {
            j.INSTANCE.reverse(animatorSet0);
        }
        else {
            animatorSet0.end();
        }
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animator from operation " + j10 + " has been canceled" + (j10.isSeeking() ? " with seeking." : ".") + ' ');
        }
    }

    @Override  // androidx.fragment.app.e1
    public void onCommit(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        f f0 = this.c;
        j1 j10 = f0.getOperation();
        AnimatorSet animatorSet0 = this.d;
        if(animatorSet0 == null) {
            f0.getOperation().completeEffect(this);
            return;
        }
        animatorSet0.start();
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Animator from operation " + j10 + " has started.");
        }
    }

    @Override  // androidx.fragment.app.e1
    public void onProgress(d d0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(d0, "backEvent");
        A.checkNotNullParameter(viewGroup0, "container");
        f f0 = this.c;
        j1 j10 = f0.getOperation();
        AnimatorSet animatorSet0 = this.d;
        if(animatorSet0 == null) {
            f0.getOperation().completeEffect(this);
            return;
        }
        if(Build.VERSION.SDK_INT >= 34 && j10.getFragment().mTransitioning) {
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + j10);
            }
            long v = i.INSTANCE.totalDuration(animatorSet0);
            long v1 = (long)(d0.getProgress() * ((float)v));
            if(Long.compare(v1, 0L) == 0) {
                v1 = 1L;
            }
            if(v1 == v) {
                v1 = v - 1L;
            }
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + v1 + " for Animator " + animatorSet0 + " on operation " + j10);
            }
            j.INSTANCE.setCurrentPlayTime(animatorSet0, v1);
        }
    }

    @Override  // androidx.fragment.app.e1
    public void onStart(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        f f0 = this.c;
        if(f0.isVisibilityUnchanged()) {
            return;
        }
        Context context0 = viewGroup0.getContext();
        A.checkNotNullExpressionValue(context0, "context");
        P p0 = f0.getAnimation(context0);
        this.d = p0 == null ? null : p0.animator;
        j1 j10 = f0.getOperation();
        boolean z = j10.getFinalState() == SpecialEffectsController.Operation.State.GONE;
        View view0 = j10.getFragment().mView;
        viewGroup0.startViewTransition(view0);
        AnimatorSet animatorSet0 = this.d;
        if(animatorSet0 != null) {
            animatorSet0.addListener(new g(viewGroup0, view0, z, j10, this));
        }
        AnimatorSet animatorSet1 = this.d;
        if(animatorSet1 != null) {
            animatorSet1.setTarget(view0);
        }
    }

    public final void setAnimator(AnimatorSet animatorSet0) {
        this.d = animatorSet0;
    }
}

