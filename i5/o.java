package i5;

import P4.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup.LayoutParams;
import androidx.core.view.G0;

public final class o extends c {
    public final s g;
    public final boolean h;
    public final t i;

    public o(t t0, a a0, s s0, boolean z) {
        this.i = t0;
        super(t0, a0);
        this.g = s0;
        this.h = z;
    }

    @Override  // i5.c
    public AnimatorSet createAnimator() {
        h h0 = this.getCurrentMotionSpec();
        boolean z = h0.hasPropertyValues("width");
        s s0 = this.g;
        t t0 = this.i;
        if(z) {
            PropertyValuesHolder[] arr_propertyValuesHolder = h0.getPropertyValues("width");
            arr_propertyValuesHolder[0].setFloatValues(new float[]{((float)t0.getWidth()), ((float)s0.getWidth())});
            h0.setPropertyValues("width", arr_propertyValuesHolder);
        }
        if(h0.hasPropertyValues("height")) {
            PropertyValuesHolder[] arr_propertyValuesHolder1 = h0.getPropertyValues("height");
            arr_propertyValuesHolder1[0].setFloatValues(new float[]{((float)t0.getHeight()), ((float)s0.getHeight())});
            h0.setPropertyValues("height", arr_propertyValuesHolder1);
        }
        if(h0.hasPropertyValues("paddingStart")) {
            PropertyValuesHolder[] arr_propertyValuesHolder2 = h0.getPropertyValues("paddingStart");
            arr_propertyValuesHolder2[0].setFloatValues(new float[]{((float)G0.getPaddingStart(t0)), ((float)s0.getPaddingStart())});
            h0.setPropertyValues("paddingStart", arr_propertyValuesHolder2);
        }
        if(h0.hasPropertyValues("paddingEnd")) {
            PropertyValuesHolder[] arr_propertyValuesHolder3 = h0.getPropertyValues("paddingEnd");
            arr_propertyValuesHolder3[0].setFloatValues(new float[]{((float)G0.getPaddingEnd(t0)), ((float)s0.getPaddingEnd())});
            h0.setPropertyValues("paddingEnd", arr_propertyValuesHolder3);
        }
        if(h0.hasPropertyValues("labelOpacity")) {
            PropertyValuesHolder[] arr_propertyValuesHolder4 = h0.getPropertyValues("labelOpacity");
            float f = 1.0f;
            float f1 = this.h ? 0.0f : 1.0f;
            if(!this.h) {
                f = 0.0f;
            }
            arr_propertyValuesHolder4[0].setFloatValues(new float[]{f1, f});
            h0.setPropertyValues("labelOpacity", arr_propertyValuesHolder4);
        }
        return this.a(h0);
    }

    // 去混淆评级： 低(20)
    @Override  // i5.c
    public int getDefaultMotionSpecResource() {
        return this.h ? O4.a.mtrl_extended_fab_change_size_expand_motion_spec : O4.a.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override  // i5.c
    public void onAnimationEnd() {
        super.onAnimationEnd();
        this.i.F = false;
        this.i.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.i.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            return;
        }
        viewGroup$LayoutParams0.width = this.g.getLayoutParams().width;
        viewGroup$LayoutParams0.height = this.g.getLayoutParams().height;
    }

    @Override  // i5.c
    public void onAnimationStart(Animator animator0) {
        super.onAnimationStart(animator0);
        this.i.E = this.h;
        this.i.F = true;
        this.i.setHorizontallyScrolling(true);
    }

    @Override  // i5.c
    public void onChange(q q0) {
        if(q0 == null) {
            return;
        }
        t t0 = this.i;
        if(this.h) {
            q0.onExtended(t0);
            return;
        }
        q0.onShrunken(t0);
    }

    @Override  // i5.c
    public void performNow() {
        t t0 = this.i;
        boolean z = this.h;
        t0.E = z;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = t0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            return;
        }
        if(!z) {
            t0.I = viewGroup$LayoutParams0.width;
            t0.J = viewGroup$LayoutParams0.height;
        }
        viewGroup$LayoutParams0.width = this.g.getLayoutParams().width;
        viewGroup$LayoutParams0.height = this.g.getLayoutParams().height;
        G0.setPaddingRelative(t0, this.g.getPaddingStart(), t0.getPaddingTop(), this.g.getPaddingEnd(), t0.getPaddingBottom());
        t0.requestLayout();
    }

    @Override  // i5.c
    public boolean shouldCancel() {
        return this.h == this.i.E || this.i.getIcon() == null || TextUtils.isEmpty(this.i.getText());
    }
}

