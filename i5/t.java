package i5;

import P4.h;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import androidx.core.view.G0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior;
import com.google.android.material.internal.K;
import q0.b;
import q0.c;
import x5.a;

public final class t extends MaterialButton implements b {
    public final int A;
    public int B;
    public int C;
    public final ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior D;
    public boolean E;
    public boolean F;
    public boolean G;
    public ColorStateList H;
    public int I;
    public int J;
    public static final int K;
    public static final k L;
    public static final l M;
    public static final m N;
    public static final n O;
    public int v;
    public final o w;
    public final o x;
    public final r y;
    public final p z;

    static {
        t.K = O4.k.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
        t.L = new k(Float.class, "width");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        t.M = new l(Float.class, "height");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        t.N = new m(Float.class, "paddingStart");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        t.O = new n(Float.class, "paddingEnd");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
    }

    public t(Context context0) {
        this(context0, null);
    }

    public t(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.extendedFloatingActionButtonStyle);
    }

    public t(Context context0, AttributeSet attributeSet0, int v) {
        int v1 = t.K;
        super(a.wrap(context0, attributeSet0, v, v1), attributeSet0, v);
        this.v = 0;
        i5.a a0 = new i5.a();  // 初始化器: Ljava/lang/Object;-><init>()V
        r r0 = new r(this, a0);
        this.y = r0;
        p p0 = new p(this, a0);
        this.z = p0;
        this.E = true;
        this.F = false;
        this.G = false;
        Context context1 = this.getContext();
        this.D = new ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior(context1, attributeSet0);
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, O4.l.ExtendedFloatingActionButton, v, v1, new int[0]);
        h h0 = h.createFromAttribute(context1, typedArray0, O4.l.ExtendedFloatingActionButton_showMotionSpec);
        h h1 = h.createFromAttribute(context1, typedArray0, O4.l.ExtendedFloatingActionButton_hideMotionSpec);
        h h2 = h.createFromAttribute(context1, typedArray0, O4.l.ExtendedFloatingActionButton_extendMotionSpec);
        h h3 = h.createFromAttribute(context1, typedArray0, O4.l.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.A = typedArray0.getDimensionPixelSize(O4.l.ExtendedFloatingActionButton_collapsedSize, -1);
        int v2 = typedArray0.getInt(O4.l.ExtendedFloatingActionButton_extendStrategy, 1);
        this.B = G0.getPaddingStart(this);
        this.C = G0.getPaddingEnd(this);
        i5.a a1 = new i5.a();  // 初始化器: Ljava/lang/Object;-><init>()V
        g g0 = new g(this);
        i5.h h4 = new i5.h(this, g0);
        i i0 = new i(this, h4, g0);
        if(v2 != 1) {
            g0 = v2 == 2 ? h4 : i0;
        }
        o o0 = new o(this, a1, g0, true);
        this.x = o0;
        o o1 = new o(this, a1, new f(this), false);
        this.w = o1;
        r0.setMotionSpec(h0);
        p0.setMotionSpec(h1);
        o0.setMotionSpec(h2);
        o1.setMotionSpec(h3);
        typedArray0.recycle();
        this.setShapeAppearanceModel(q5.p.builder(context1, attributeSet0, v, v1, q5.p.PILL).build());
        this.H = this.getTextColors();
    }

    public void addOnExtendAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.x.addAnimationListener(animator$AnimatorListener0);
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.z.addAnimationListener(animator$AnimatorListener0);
    }

    public void addOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.y.addAnimationListener(animator$AnimatorListener0);
    }

    public void addOnShrinkAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.w.addAnimationListener(animator$AnimatorListener0);
    }

    public final void e(int v, q q0) {
        r r0;
        switch(v) {
            case 0: {
                r0 = this.y;
                break;
            }
            case 1: {
                r0 = this.z;
                break;
            }
            case 2: {
                r0 = this.w;
                break;
            }
            default: {
                if(v != 3) {
                    throw new IllegalStateException("Unknown strategy type: " + v);
                }
                r0 = this.x;
                break;
            }
        }
        if(r0.shouldCancel()) {
            return;
        }
        if((G0.isLaidOut(this) || !(this.getVisibility() == 0 ? this.v != 1 : this.v == 2) && this.G) && !this.isInEditMode()) {
            if(v == 2) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
                if(viewGroup$LayoutParams0 == null) {
                    this.I = this.getWidth();
                    this.J = this.getHeight();
                }
                else {
                    this.I = viewGroup$LayoutParams0.width;
                    this.J = viewGroup$LayoutParams0.height;
                }
            }
            this.measure(0, 0);
            AnimatorSet animatorSet0 = r0.createAnimator();
            animatorSet0.addListener(new j(r0, q0));
            for(Object object0: r0.getListeners()) {
                animatorSet0.addListener(((Animator.AnimatorListener)object0));
            }
            animatorSet0.start();
            return;
        }
        r0.performNow();
        r0.onChange(q0);
    }

    public void extend() {
        this.e(3, null);
    }

    public void extend(q q0) {
        this.e(3, q0);
    }

    public final void f(ColorStateList colorStateList0) {
        super.setTextColor(colorStateList0);
    }

    @Override  // q0.b
    public c getBehavior() {
        return this.D;
    }

    public int getCollapsedPadding() {
        return (this.getCollapsedSize() - this.getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        return this.A >= 0 ? this.A : Math.min(G0.getPaddingStart(this), G0.getPaddingEnd(this)) * 2 + this.getIconSize();
    }

    public h getExtendMotionSpec() {
        return this.x.getMotionSpec();
    }

    public h getHideMotionSpec() {
        return this.z.getMotionSpec();
    }

    public h getShowMotionSpec() {
        return this.y.getMotionSpec();
    }

    public h getShrinkMotionSpec() {
        return this.w.getMotionSpec();
    }

    public void hide() {
        this.e(1, null);
    }

    public void hide(q q0) {
        this.e(1, q0);
    }

    public final boolean isExtended() {
        return this.E;
    }

    @Override  // com.google.android.material.button.MaterialButton
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.E && TextUtils.isEmpty(this.getText()) && this.getIcon() != null) {
            this.E = false;
            this.w.performNow();
        }
    }

    public void removeOnExtendAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.x.removeAnimationListener(animator$AnimatorListener0);
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.z.removeAnimationListener(animator$AnimatorListener0);
    }

    public void removeOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.y.removeAnimationListener(animator$AnimatorListener0);
    }

    public void removeOnShrinkAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.w.removeAnimationListener(animator$AnimatorListener0);
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.G = z;
    }

    public void setExtendMotionSpec(h h0) {
        this.x.setMotionSpec(h0);
    }

    public void setExtendMotionSpecResource(int v) {
        this.setExtendMotionSpec(h.createFromResource(this.getContext(), v));
    }

    public void setExtended(boolean z) {
        if(this.E == z) {
            return;
        }
        o o0 = z ? this.x : this.w;
        if(o0.shouldCancel()) {
            return;
        }
        o0.performNow();
    }

    public void setHideMotionSpec(h h0) {
        this.z.setMotionSpec(h0);
    }

    public void setHideMotionSpecResource(int v) {
        this.setHideMotionSpec(h.createFromResource(this.getContext(), v));
    }

    @Override  // android.widget.TextView
    public void setPadding(int v, int v1, int v2, int v3) {
        super.setPadding(v, v1, v2, v3);
        if(this.E && !this.F) {
            this.B = G0.getPaddingStart(this);
            this.C = G0.getPaddingEnd(this);
        }
    }

    @Override  // android.widget.TextView
    public void setPaddingRelative(int v, int v1, int v2, int v3) {
        super.setPaddingRelative(v, v1, v2, v3);
        if(this.E && !this.F) {
            this.B = v;
            this.C = v2;
        }
    }

    public void setShowMotionSpec(h h0) {
        this.y.setMotionSpec(h0);
    }

    public void setShowMotionSpecResource(int v) {
        this.setShowMotionSpec(h.createFromResource(this.getContext(), v));
    }

    public void setShrinkMotionSpec(h h0) {
        this.w.setMotionSpec(h0);
    }

    public void setShrinkMotionSpecResource(int v) {
        this.setShrinkMotionSpec(h.createFromResource(this.getContext(), v));
    }

    @Override  // android.widget.TextView
    public void setTextColor(int v) {
        super.setTextColor(v);
        this.H = this.getTextColors();
    }

    @Override  // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList0) {
        super.setTextColor(colorStateList0);
        this.H = this.getTextColors();
    }

    public void show() {
        this.e(0, null);
    }

    public void show(q q0) {
        this.e(0, q0);
    }

    public void shrink() {
        this.e(2, null);
    }

    public void shrink(q q0) {
        this.e(2, q0);
    }
}

