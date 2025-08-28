package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import kotlin.jvm.internal.A;

public final class f1 extends j1 {
    public final N0 l;

    public f1(SpecialEffectsController.Operation.State specialEffectsController$Operation$State0, SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact0, N0 n00) {
        A.checkNotNullParameter(specialEffectsController$Operation$State0, "finalState");
        A.checkNotNullParameter(specialEffectsController$Operation$LifecycleImpact0, "lifecycleImpact");
        A.checkNotNullParameter(n00, "fragmentStateManager");
        A.checkNotNullExpressionValue(n00.c, "fragmentStateManager.fragment");
        super(specialEffectsController$Operation$State0, specialEffectsController$Operation$LifecycleImpact0, n00.c);
        this.l = n00;
    }

    @Override  // androidx.fragment.app.j1
    public void complete$fragment_release() {
        super.complete$fragment_release();
        this.getFragment().mTransitioning = false;
        this.l.k();
    }

    @Override  // androidx.fragment.app.j1
    public void onStart() {
        if(this.isStarted()) {
            return;
        }
        super.onStart();
        N0 n00 = this.l;
        if(this.getLifecycleImpact() == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            J j0 = n00.c;
            A.checkNotNullExpressionValue(j0, "fragmentStateManager.fragment");
            View view0 = j0.mView.findFocus();
            if(view0 != null) {
                j0.setFocusedView(view0);
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + view0 + " for Fragment " + j0);
                }
            }
            View view1 = this.getFragment().requireView();
            A.checkNotNullExpressionValue(view1, "this.fragment.requireView()");
            if(view1.getParent() == null) {
                n00.b();
                view1.setAlpha(0.0f);
            }
            if(view1.getAlpha() == 0.0f && view1.getVisibility() == 0) {
                view1.setVisibility(4);
            }
            view1.setAlpha(j0.getPostOnViewCreatedAlpha());
            return;
        }
        if(this.getLifecycleImpact() == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            J j1 = n00.c;
            A.checkNotNullExpressionValue(j1, "fragmentStateManager.fragment");
            View view2 = j1.requireView();
            A.checkNotNullExpressionValue(view2, "fragment.requireView()");
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Clearing focus " + view2.findFocus() + " on view " + view2 + " for Fragment " + j1);
            }
            view2.clearFocus();
        }
    }
}

