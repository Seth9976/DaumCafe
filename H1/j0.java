package H1;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import w0.w;

public abstract class j0 extends I {
    public int J;
    public static final String[] K = null;
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;

    static {
        j0.K = new String[]{"android:visibility:visibility", "android:visibility:parent"};
    }

    public j0() {
        super();
        this.J = 3;
    }

    @SuppressLint({"RestrictedApi"})
    public j0(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.J = 3;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, B.c);
        int v = w.getNamedInt(typedArray0, ((XmlResourceParser)attributeSet0), "transitionVisibilityMode", 0, 0);
        typedArray0.recycle();
        if(v != 0) {
            this.setMode(v);
        }
    }

    @Override  // H1.I
    public void captureEndValues(S s0) {
        j0.p(s0);
    }

    @Override  // H1.I
    public void captureStartValues(S s0) {
        j0.p(s0);
    }

    @Override  // H1.I
    public Animator createAnimator(ViewGroup viewGroup0, S s0, S s1) {
        i0 i00 = j0.q(s0, s1);
        if(i00.a && (i00.e != null || i00.f != null)) {
            return i00.b ? this.onAppear(viewGroup0, s0, i00.c, s1, i00.d) : this.onDisappear(viewGroup0, s0, i00.c, s1, i00.d);
        }
        return null;
    }

    public int getMode() {
        return this.J;
    }

    @Override  // H1.I
    public String[] getTransitionProperties() {
        return j0.K;
    }

    @Override  // H1.I
    public boolean isTransitionRequired(S s0, S s1) {
        if(s0 == null && s1 == null) {
            return false;
        }
        if(s0 != null && s1 != null && s1.values.containsKey("android:visibility:visibility") != s0.values.containsKey("android:visibility:visibility")) {
            return false;
        }
        i0 i00 = j0.q(s0, s1);
        return i00.a && (i00.c == 0 || i00.d == 0);
    }

    public boolean isVisible(S s0) {
        return s0 == null ? false : ((int)(((Integer)s0.values.get("android:visibility:visibility")))) == 0 && ((View)s0.values.get("android:visibility:parent")) != null;
    }

    public Animator onAppear(ViewGroup viewGroup0, S s0, int v, S s1, int v1) {
        if((this.J & 1) == 1 && s1 != null) {
            if(s0 == null) {
                View view0 = (View)s1.view.getParent();
                return j0.q(this.i(view0, false), this.getTransitionValues(view0, false)).a ? null : this.onAppear(viewGroup0, s1.view, null, s1);
            }
            return this.onAppear(viewGroup0, s1.view, s0, s1);
        }
        return null;
    }

    public Animator onAppear(ViewGroup viewGroup0, View view0, S s0, S s1) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup0, S s0, int v, S s1, int v1) {
        int v7;
        ViewGroup viewGroup1;
        Bitmap bitmap0;
        View view5;
        boolean z1;
        View view4;
        View view0 = null;
        if((this.J & 2) != 2) {
            return null;
        }
        if(s0 == null) {
            return null;
        }
        View view1 = s0.view;
        View view2 = s1 == null ? null : s1.view;
        View view3 = (View)view1.getTag(y.save_overlay_view);
        boolean z = true;
        if(view3 == null) {
            if(view2 == null || view2.getParent() == null) {
                if(view2 == null) {
                    view2 = null;
                    view4 = null;
                    z1 = true;
                }
                else {
                    view4 = null;
                    z1 = false;
                }
            }
            else if(v1 == 4 || view1 == view2) {
                view4 = view2;
                z1 = false;
                view2 = null;
            }
            else {
                view2 = null;
                view4 = null;
                z1 = true;
            }
            if(!z1) {
                view5 = view4;
                view3 = view2;
            }
            else if(view1.getParent() == null) {
                view5 = view4;
                view3 = view1;
            }
            else if(view1.getParent() instanceof View) {
                View view6 = (View)view1.getParent();
                if(j0.q(this.getTransitionValues(view6, true), this.i(view6, true)).a) {
                    view5 = view4;
                    int v10 = view6.getId();
                    view3 = view6.getParent() != null || v10 == -1 || viewGroup0.findViewById(v10) == null || !this.w ? view2 : view1;
                }
                else {
                    Matrix matrix0 = new Matrix();
                    matrix0.setTranslate(((float)(-view6.getScrollX())), ((float)(-view6.getScrollY())));
                    Z.a.transformMatrixToGlobal(view1, matrix0);
                    Z.a.transformMatrixToLocal(viewGroup0, matrix0);
                    RectF rectF0 = new RectF(0.0f, 0.0f, ((float)view1.getWidth()), ((float)view1.getHeight()));
                    matrix0.mapRect(rectF0);
                    int v2 = Math.round(rectF0.left);
                    int v3 = Math.round(rectF0.top);
                    int v4 = Math.round(rectF0.right);
                    int v5 = Math.round(rectF0.bottom);
                    ImageView imageView0 = new ImageView(view1.getContext());
                    imageView0.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    boolean z2 = view1.isAttachedToWindow();
                    boolean z3 = viewGroup0 == null ? false : viewGroup0.isAttachedToWindow();
                    if(z2) {
                        view5 = view4;
                        v7 = 0;
                        viewGroup1 = null;
                    label_59:
                        int v8 = Math.round(rectF0.width());
                        int v9 = Math.round(rectF0.height());
                        if(v8 <= 0 || v9 <= 0) {
                            bitmap0 = null;
                        }
                        else {
                            float f = Math.min(1.0f, 1048576.0f / ((float)(v8 * v9)));
                            matrix0.postTranslate(-rectF0.left, -rectF0.top);
                            matrix0.postScale(f, f);
                            Picture picture0 = new Picture();
                            Canvas canvas0 = picture0.beginRecording(Math.round(((float)v8) * f), Math.round(((float)v9) * f));
                            canvas0.concat(matrix0);
                            view1.draw(canvas0);
                            picture0.endRecording();
                            bitmap0 = Bitmap.createBitmap(picture0);
                        }
                        if(!z2) {
                            viewGroup0.getOverlay().remove(view1);
                            viewGroup1.addView(view1, v7);
                        }
                    }
                    else if(!z3) {
                        view5 = view4;
                        bitmap0 = null;
                    }
                    else {
                        viewGroup1 = (ViewGroup)view1.getParent();
                        int v6 = viewGroup1.indexOfChild(view1);
                        view5 = view4;
                        viewGroup0.getOverlay().add(view1);
                        v7 = v6;
                        goto label_59;
                    }
                    if(bitmap0 != null) {
                        imageView0.setImageBitmap(bitmap0);
                    }
                    imageView0.measure(View.MeasureSpec.makeMeasureSpec(v4 - v2, 0x40000000), View.MeasureSpec.makeMeasureSpec(v5 - v3, 0x40000000));
                    imageView0.layout(v2, v3, v4, v5);
                    view3 = imageView0;
                }
            }
            else {
                view5 = view4;
                view3 = view2;
            }
            view0 = view5;
            z = false;
        }
        if(view3 != null) {
            if(!z) {
                int[] arr_v = (int[])s0.values.get("android:visibility:screenLocation");
                int v11 = arr_v[0];
                int v12 = arr_v[1];
                int[] arr_v1 = new int[2];
                viewGroup0.getLocationOnScreen(arr_v1);
                view3.offsetLeftAndRight(v11 - arr_v1[0] - view3.getLeft());
                view3.offsetTopAndBottom(v12 - arr_v1[1] - view3.getTop());
                new U(viewGroup0).add(view3);
            }
            Animator animator0 = this.onDisappear(viewGroup0, view3, s0, s1);
            if(!z) {
                if(animator0 == null) {
                    new U(viewGroup0).remove(view3);
                    return null;
                }
                view1.setTag(y.save_overlay_view, view3);
                this.addListener(new g0(this, viewGroup0, view3, view1));
            }
            return animator0;
        }
        if(view0 != null) {
            int v13 = view0.getVisibility();
            d0 d00 = Z.a;
            d00.setTransitionVisibility(view0, 0);
            Animator animator1 = this.onDisappear(viewGroup0, view0, s0, s1);
            if(animator1 != null) {
                h0 h00 = new h0(view0, v1);
                animator1.addListener(h00);
                animator1.addPauseListener(h00);
                this.addListener(h00);
                return animator1;
            }
            d00.setTransitionVisibility(view0, v13);
            return null;
        }
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup0, View view0, S s0, S s1) {
        return null;
    }

    public static void p(S s0) {
        Integer integer0 = s0.view.getVisibility();
        s0.values.put("android:visibility:visibility", integer0);
        ViewParent viewParent0 = s0.view.getParent();
        s0.values.put("android:visibility:parent", viewParent0);
        int[] arr_v = new int[2];
        s0.view.getLocationOnScreen(arr_v);
        s0.values.put("android:visibility:screenLocation", arr_v);
    }

    public static i0 q(S s0, S s1) {
        i0 i00 = new i0();  // 初始化器: Ljava/lang/Object;-><init>()V
        i00.a = false;
        i00.b = false;
        if(s0 == null || !s0.values.containsKey("android:visibility:visibility")) {
            i00.c = -1;
            i00.e = null;
        }
        else {
            i00.c = (int)(((Integer)s0.values.get("android:visibility:visibility")));
            i00.e = (ViewGroup)s0.values.get("android:visibility:parent");
        }
        if(s1 == null || !s1.values.containsKey("android:visibility:visibility")) {
            i00.d = -1;
            i00.f = null;
        }
        else {
            i00.d = (int)(((Integer)s1.values.get("android:visibility:visibility")));
            i00.f = (ViewGroup)s1.values.get("android:visibility:parent");
        }
        if(s0 == null || s1 == null) {
            if(s0 == null && i00.d == 0) {
                i00.b = true;
                i00.a = true;
                return i00;
            }
            if(s1 == null && i00.c == 0) {
                i00.b = false;
                i00.a = true;
            }
        }
        else {
            int v = i00.c;
            int v1 = i00.d;
            if(v == v1 && i00.e == i00.f) {
                return i00;
            }
            if(v == v1) {
                if(i00.f == null) {
                    i00.b = false;
                    i00.a = true;
                    return i00;
                }
                if(i00.e == null) {
                    i00.b = true;
                    i00.a = true;
                    return i00;
                }
            }
            else {
                if(v == 0) {
                    i00.b = false;
                    i00.a = true;
                    return i00;
                }
                if(v1 == 0) {
                    i00.b = true;
                    i00.a = true;
                    return i00;
                }
            }
        }
        return i00;
    }

    public void setMode(int v) {
        if((v & -4) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.J = v;
    }
}

