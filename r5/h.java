package r5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final class h extends AnimatorListenerAdapter {
    public final SideSheetBehavior b;

    public h(SideSheetBehavior sideSheetBehavior0) {
        this.b = sideSheetBehavior0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        SideSheetBehavior sideSheetBehavior0 = this.b;
        sideSheetBehavior0.a(5);
        if(sideSheetBehavior0.r != null && sideSheetBehavior0.r.get() != null) {
            ((View)sideSheetBehavior0.r.get()).requestLayout();
        }
    }
}

