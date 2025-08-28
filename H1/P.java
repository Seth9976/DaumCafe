package H1;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import w0.w;

public final class p extends j0 {
    public static final int IN = 1;
    public static final int OUT = 2;

    public p() {
        super();
    }

    public p(int v) {
        super();
        this.setMode(v);
    }

    @SuppressLint({"RestrictedApi"})
    public p(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, B.d);
        this.setMode(w.getNamedInt(typedArray0, ((XmlResourceParser)attributeSet0), "fadingMode", 0, this.getMode()));
        typedArray0.recycle();
    }

    @Override  // H1.j0
    public void captureStartValues(S s0) {
        super.captureStartValues(s0);
        Float float0 = Z.a.getTransitionAlpha(s0.view);
        s0.values.put("android:fade:transitionAlpha", float0);
    }

    @Override  // H1.j0
    public Animator onAppear(ViewGroup viewGroup0, View view0, S s0, S s1) {
        float f1;
        float f = 0.0f;
        if(s0 == null) {
            f1 = 0.0f;
        }
        else {
            Float float0 = (Float)s0.values.get("android:fade:transitionAlpha");
            f1 = float0 == null ? 0.0f : ((float)float0);
        }
        if(f1 != 1.0f) {
            f = f1;
        }
        return this.r(view0, f, 1.0f);
    }

    @Override  // H1.j0
    public Animator onDisappear(ViewGroup viewGroup0, View view0, S s0, S s1) {
        Z.a.saveNonTransitionAlpha(view0);
        if(s0 != null) {
            Float float0 = (Float)s0.values.get("android:fade:transitionAlpha");
            return float0 == null ? this.r(view0, 1.0f, 0.0f) : this.r(view0, ((float)float0), 0.0f);
        }
        return this.r(view0, 1.0f, 0.0f);
    }

    public final ObjectAnimator r(View view0, float f, float f1) {
        if(f == f1) {
            return null;
        }
        Z.a.setTransitionAlpha(view0, f);
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(view0, Z.b, new float[]{f1});
        objectAnimator0.addListener(new o(view0));
        this.addListener(new n(view0));
        return objectAnimator0;
    }
}

