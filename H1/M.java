package H1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.G0;
import w0.w;

public final class m extends I {
    public boolean J;
    public static final String[] K;
    public static final d L;
    public static final e M;
    public static final f N;
    public static final g O;
    public static final h P;
    public static final z Q;

    static {
        m.K = new String[]{"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
        c c0 = new c(PointF.class, "boundsOrigin");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        c0.a = new Rect();
        m.L = new d(PointF.class, "topLeft");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        m.M = new e(PointF.class, "bottomRight");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        m.N = new f(PointF.class, "bottomRight");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        m.O = new g(PointF.class, "topLeft");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        m.P = new h(PointF.class, "position");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        m.Q = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public m() {
        super();
        this.J = false;
    }

    @SuppressLint({"RestrictedApi"})
    public m(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.J = false;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, B.b);
        boolean z = w.getNamedBoolean(typedArray0, ((XmlResourceParser)attributeSet0), "resizeClip", 0, false);
        typedArray0.recycle();
        this.setResizeClip(z);
    }

    @Override  // H1.I
    public void captureEndValues(S s0) {
        this.p(s0);
    }

    @Override  // H1.I
    public void captureStartValues(S s0) {
        this.p(s0);
    }

    @Override  // H1.I
    public Animator createAnimator(ViewGroup viewGroup0, S s0, S s1) {
        Animator animator0;
        ObjectAnimator objectAnimator2;
        View view1;
        ObjectAnimator objectAnimator3;
        int v12;
        if(s0 != null && s1 != null && (((ViewGroup)s0.values.get("android:changeBounds:parent")) != null && ((ViewGroup)s1.values.get("android:changeBounds:parent")) != null)) {
            View view0 = s1.view;
            Rect rect0 = (Rect)s0.values.get("android:changeBounds:bounds");
            Rect rect1 = (Rect)s1.values.get("android:changeBounds:bounds");
            int v = rect0.left;
            int v1 = rect1.left;
            int v2 = rect0.top;
            int v3 = rect1.top;
            int v4 = rect0.right;
            int v5 = rect1.right;
            int v6 = rect0.bottom;
            int v7 = rect1.bottom;
            int v8 = v4 - v;
            int v9 = v6 - v2;
            int v10 = v5 - v1;
            int v11 = v7 - v3;
            Rect rect2 = (Rect)s0.values.get("android:changeBounds:clip");
            Rect rect3 = (Rect)s1.values.get("android:changeBounds:clip");
            if((v8 == 0 || v9 == 0) && (v10 == 0 || v11 == 0)) {
                v12 = 0;
            }
            else {
                v12 = v != v1 || v2 != v3 ? 1 : 0;
                if(v4 != v5 || v6 != v7) {
                    ++v12;
                }
            }
            if(rect2 != null && !rect2.equals(rect3) || rect2 == null && rect3 != null) {
                ++v12;
            }
            if(v12 > 0) {
                h h0 = m.P;
                if(this.J) {
                    view1 = view0;
                    Z.a(view1, v, v2, Math.max(v8, v10) + v, Math.max(v9, v11) + v2);
                    objectAnimator2 = v != v1 || v2 != v3 ? ObjectAnimator.ofObject(view1, h0, null, this.getPathMotion().getPath(((float)v), ((float)v2), ((float)v1), ((float)v3))) : null;
                    if(rect2 == null) {
                        rect2 = new Rect(0, 0, v8, v9);
                    }
                    Rect rect4 = rect3 == null ? new Rect(0, 0, v10, v11) : rect3;
                    if(rect2.equals(rect4)) {
                        objectAnimator3 = null;
                    }
                    else {
                        G0.setClipBounds(view1, rect2);
                        objectAnimator3 = ObjectAnimator.ofObject(view1, "clipBounds", m.Q, new Object[]{rect2, rect4});
                        objectAnimator3.addListener(new j(view1, rect3, v1, v3, v5, v7));
                    }
                    if(objectAnimator2 == null) {
                        animator0 = objectAnimator3;
                    }
                    else if(objectAnimator3 == null) {
                        animator0 = objectAnimator2;
                    }
                    else {
                        animator0 = new AnimatorSet();
                        ((AnimatorSet)animator0).playTogether(new Animator[]{objectAnimator2, objectAnimator3});
                    }
                }
                else {
                    view1 = view0;
                    Z.a(view1, v, v2, v4, v6);
                    if(v12 != 2) {
                        if(v != v1 || v2 != v3) {
                            Path path3 = this.getPathMotion().getPath(((float)v), ((float)v2), ((float)v1), ((float)v3));
                            objectAnimator2 = ObjectAnimator.ofObject(view1, m.O, null, path3);
                        }
                        else {
                            Path path2 = this.getPathMotion().getPath(((float)v4), ((float)v6), ((float)v5), ((float)v7));
                            objectAnimator2 = ObjectAnimator.ofObject(view1, m.N, null, path2);
                        }
                        animator0 = objectAnimator2;
                    }
                    else if(v8 == v10 && v9 == v11) {
                        animator0 = ObjectAnimator.ofObject(view1, h0, null, this.getPathMotion().getPath(((float)v), ((float)v2), ((float)v1), ((float)v3)));
                    }
                    else {
                        l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
                        l0.e = view1;
                        Path path0 = this.getPathMotion().getPath(((float)v), ((float)v2), ((float)v1), ((float)v3));
                        ObjectAnimator objectAnimator0 = ObjectAnimator.ofObject(l0, m.L, null, path0);
                        Path path1 = this.getPathMotion().getPath(((float)v4), ((float)v6), ((float)v5), ((float)v7));
                        ObjectAnimator objectAnimator1 = ObjectAnimator.ofObject(l0, m.M, null, path1);
                        AnimatorSet animatorSet0 = new AnimatorSet();
                        animatorSet0.playTogether(new Animator[]{objectAnimator0, objectAnimator1});
                        animatorSet0.addListener(new i(l0));
                        animator0 = animatorSet0;
                    }
                }
                if(view1.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup1 = (ViewGroup)view1.getParent();
                    B.c(viewGroup1, true);
                    this.addListener(new k(viewGroup1));
                }
                return animator0;
            }
        }
        return null;
    }

    public boolean getResizeClip() {
        return this.J;
    }

    @Override  // H1.I
    public String[] getTransitionProperties() {
        return m.K;
    }

    public final void p(S s0) {
        View view0 = s0.view;
        if(G0.isLaidOut(view0) || view0.getWidth() != 0 || view0.getHeight() != 0) {
            Rect rect0 = new Rect(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom());
            s0.values.put("android:changeBounds:bounds", rect0);
            ViewParent viewParent0 = s0.view.getParent();
            s0.values.put("android:changeBounds:parent", viewParent0);
            if(this.J) {
                Rect rect1 = G0.getClipBounds(view0);
                s0.values.put("android:changeBounds:clip", rect1);
            }
        }
    }

    public void setResizeClip(boolean z) {
        this.J = z;
    }
}

