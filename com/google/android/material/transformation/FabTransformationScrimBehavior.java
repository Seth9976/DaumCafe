package com.google.android.material.transformation;

import P4.b;
import P4.i;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import y5.h;

@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    public static final long COLLAPSE_DELAY = 0L;
    public static final long COLLAPSE_DURATION = 150L;
    public static final long EXPAND_DELAY = 75L;
    public static final long EXPAND_DURATION = 150L;
    public final i d;
    public final i e;

    public FabTransformationScrimBehavior() {
        super();
        this.d = new i(75L, 150L);
        this.e = new i(0L, 150L);
    }

    public FabTransformationScrimBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.d = new i(75L, 150L);
        this.e = new i(0L, 150L);
    }

    @Override  // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet b(View view0, View view1, boolean z, boolean z1) {
        ObjectAnimator objectAnimator0;
        ArrayList arrayList0 = new ArrayList();
        new ArrayList();
        i i0 = z ? this.d : this.e;
        if(z) {
            if(!z1) {
                view1.setAlpha(0.0f);
            }
            objectAnimator0 = ObjectAnimator.ofFloat(view1, View.ALPHA, new float[]{1.0f});
        }
        else {
            objectAnimator0 = ObjectAnimator.ofFloat(view1, View.ALPHA, new float[]{0.0f});
        }
        i0.apply(objectAnimator0);
        arrayList0.add(objectAnimator0);
        AnimatorSet animatorSet0 = new AnimatorSet();
        b.playTogether(animatorSet0, arrayList0);
        animatorSet0.addListener(new h(view1, z));
        return animatorSet0;
    }

    @Override  // com.google.android.material.transformation.ExpandableBehavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        return view1 instanceof FloatingActionButton;
    }

    @Override  // q0.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        return super.onTouchEvent(coordinatorLayout0, view0, motionEvent0);
    }
}

