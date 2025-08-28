package com.google.android.material.snackbar;

import O4.b;
import O4.d;
import O4.f;
import P4.a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.G0;
import k5.o;
import s5.w;

public class SnackbarContentLayout extends LinearLayout implements w {
    public TextView b;
    public Button c;
    public final TimeInterpolator d;
    public int e;

    public SnackbarContentLayout(Context context0) {
        this(context0, null);
    }

    public SnackbarContentLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.d = o.resolveThemeInterpolator(context0, b.motionEasingEmphasizedInterpolator, a.FAST_OUT_SLOW_IN_INTERPOLATOR);
    }

    public final boolean a(int v, int v1, int v2) {
        boolean z;
        if(v == this.getOrientation()) {
            z = false;
        }
        else {
            this.setOrientation(v);
            z = true;
        }
        if(this.b.getPaddingTop() == v1 && this.b.getPaddingBottom() == v2) {
            return z;
        }
        TextView textView0 = this.b;
        if(G0.isPaddingRelative(textView0)) {
            G0.setPaddingRelative(textView0, G0.getPaddingStart(textView0), v1, G0.getPaddingEnd(textView0), v2);
            return true;
        }
        textView0.setPadding(textView0.getPaddingLeft(), v1, textView0.getPaddingRight(), v2);
        return true;
    }

    @Override  // s5.w
    public void animateContentIn(int v, int v1) {
        this.b.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimator0 = this.b.animate().alpha(1.0f).setDuration(((long)v1));
        TimeInterpolator timeInterpolator0 = this.d;
        viewPropertyAnimator0.setInterpolator(timeInterpolator0).setStartDelay(((long)v)).start();
        if(this.c.getVisibility() == 0) {
            this.c.setAlpha(0.0f);
            this.c.animate().alpha(1.0f).setDuration(((long)v1)).setInterpolator(timeInterpolator0).setStartDelay(((long)v)).start();
        }
    }

    @Override  // s5.w
    public void animateContentOut(int v, int v1) {
        this.b.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimator0 = this.b.animate().alpha(0.0f).setDuration(((long)v1));
        TimeInterpolator timeInterpolator0 = this.d;
        viewPropertyAnimator0.setInterpolator(timeInterpolator0).setStartDelay(((long)v)).start();
        if(this.c.getVisibility() == 0) {
            this.c.setAlpha(1.0f);
            this.c.animate().alpha(0.0f).setDuration(((long)v1)).setInterpolator(timeInterpolator0).setStartDelay(((long)v)).start();
        }
    }

    public Button getActionView() {
        return this.c;
    }

    public TextView getMessageView() {
        return this.b;
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = (TextView)this.findViewById(f.snackbar_text);
        this.c = (Button)this.findViewById(f.snackbar_action);
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.getOrientation() == 1) {
            return;
        }
        int v2 = this.getResources().getDimensionPixelSize(d.design_snackbar_padding_vertical_2lines);
        int v3 = this.getResources().getDimensionPixelSize(d.design_snackbar_padding_vertical);
        Layout layout0 = this.b.getLayout();
        boolean z = layout0 != null && layout0.getLineCount() > 1;
        if(!z || this.e <= 0 || this.c.getMeasuredWidth() <= this.e) {
            if(!z) {
                v2 = v3;
            }
            if(this.a(0, v2, v2)) {
                super.onMeasure(v, v1);
            }
        }
        else if(this.a(1, v2, v2 - v3)) {
            super.onMeasure(v, v1);
        }
    }

    public void setMaxInlineActionWidth(int v) {
        this.e = v;
    }
}

