package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import y5.b;

@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    public AnimatorSet c;

    public ExpandableTransformationBehavior() {
        super();
    }

    public ExpandableTransformationBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    @Override  // com.google.android.material.transformation.ExpandableBehavior
    public void a(View view0, View view1, boolean z, boolean z1) {
        AnimatorSet animatorSet0 = this.c;
        if(animatorSet0 != null) {
            animatorSet0.cancel();
        }
        AnimatorSet animatorSet1 = this.b(view0, view1, z, animatorSet0 != null);
        this.c = animatorSet1;
        animatorSet1.addListener(new b(this));
        this.c.start();
        if(!z1) {
            this.c.end();
        }
    }

    public abstract AnimatorSet b(View arg1, View arg2, boolean arg3, boolean arg4);
}

