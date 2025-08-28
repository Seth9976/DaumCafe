package com.google.android.material.transformation;

import P4.c;
import P4.e;
import P4.i;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import b5.b;
import b5.h;
import b5.j;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import j5.a;
import java.util.ArrayList;
import y5.d;
import y5.f;
import y5.g;

@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect d;
    public final RectF e;
    public final RectF f;
    public final int[] g;
    public float h;
    public float i;

    public FabTransformationBehavior() {
        super();
        this.d = new Rect();
        this.e = new RectF();
        this.f = new RectF();
        this.g = new int[2];
    }

    public FabTransformationBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.d = new Rect();
        this.e = new RectF();
        this.f = new RectF();
        this.g = new int[2];
    }

    @Override  // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet b(View view0, View view1, boolean z, boolean z1) {
        ObjectAnimator objectAnimator9;
        ObjectAnimator objectAnimator8;
        ArrayList arrayList4;
        j j2;
        ArrayList arrayList5;
        Animator animator0;
        ArrayList arrayList3;
        ObjectAnimator objectAnimator7;
        ObjectAnimator objectAnimator4;
        ObjectAnimator objectAnimator3;
        ArrayList arrayList2;
        ObjectAnimator objectAnimator0;
        g g0 = this.h(view1.getContext(), z);
        if(z) {
            this.h = view0.getTranslationX();
            this.i = view0.getTranslationY();
        }
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        float f = G0.getElevation(view1) - G0.getElevation(view0);
        if(z) {
            if(!z1) {
                view1.setTranslationZ(-f);
            }
            objectAnimator0 = ObjectAnimator.ofFloat(view1, View.TRANSLATION_Z, new float[]{0.0f});
        }
        else {
            objectAnimator0 = ObjectAnimator.ofFloat(view1, View.TRANSLATION_Z, new float[]{-f});
        }
        g0.timings.getTiming("elevation").apply(objectAnimator0);
        arrayList0.add(objectAnimator0);
        RectF rectF0 = this.e;
        float f1 = this.d(view0, view1, g0.positioning);
        float f2 = this.e(view0, view1, g0.positioning);
        Pair pair0 = FabTransformationBehavior.c(f1, f2, z, g0);
        i i0 = (i)pair0.first;
        i i1 = (i)pair0.second;
        RectF rectF1 = this.f;
        Rect rect0 = this.d;
        if(z) {
            if(!z1) {
                view1.setTranslationX(-f1);
                view1.setTranslationY(-f2);
            }
            arrayList2 = arrayList1;
            ObjectAnimator objectAnimator1 = ObjectAnimator.ofFloat(view1, View.TRANSLATION_X, new float[]{0.0f});
            ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat(view1, View.TRANSLATION_Y, new float[]{0.0f});
            float f3 = FabTransformationBehavior.f(g0, i0, -f1);
            float f4 = FabTransformationBehavior.f(g0, i1, -f2);
            view1.getWindowVisibleDisplayFrame(rect0);
            rectF0.set(rect0);
            this.g(view1, rectF1);
            rectF1.offset(f3, f4);
            rectF1.intersect(rectF0);
            rectF0.set(rectF1);
            objectAnimator3 = objectAnimator2;
            objectAnimator4 = objectAnimator1;
        }
        else {
            arrayList2 = arrayList1;
            objectAnimator4 = ObjectAnimator.ofFloat(view1, View.TRANSLATION_X, new float[]{-f1});
            objectAnimator3 = ObjectAnimator.ofFloat(view1, View.TRANSLATION_Y, new float[]{-f2});
        }
        i0.apply(objectAnimator4);
        i1.apply(objectAnimator3);
        arrayList0.add(objectAnimator4);
        arrayList0.add(objectAnimator3);
        float f5 = rectF0.width();
        float f6 = rectF0.height();
        float f7 = this.d(view0, view1, g0.positioning);
        float f8 = this.e(view0, view1, g0.positioning);
        Pair pair1 = FabTransformationBehavior.c(f7, f8, z, g0);
        i i2 = (i)pair1.first;
        i i3 = (i)pair1.second;
        Property property0 = View.TRANSLATION_X;
        if(!z) {
            f7 = this.h;
        }
        ObjectAnimator objectAnimator5 = ObjectAnimator.ofFloat(view0, property0, new float[]{f7});
        Property property1 = View.TRANSLATION_Y;
        if(!z) {
            f8 = this.i;
        }
        ObjectAnimator objectAnimator6 = ObjectAnimator.ofFloat(view0, property1, new float[]{f8});
        i2.apply(objectAnimator5);
        i3.apply(objectAnimator6);
        arrayList0.add(objectAnimator5);
        arrayList0.add(objectAnimator6);
        if(!(view1 instanceof j) || !(view0 instanceof ImageView)) {
            arrayList3 = arrayList2;
        }
        else {
            Drawable drawable0 = ((ImageView)view0).getDrawable();
            if(drawable0 == null) {
                arrayList3 = arrayList2;
            }
            else {
                drawable0.mutate();
                if(z) {
                    if(!z1) {
                        drawable0.setAlpha(0xFF);
                    }
                    objectAnimator7 = ObjectAnimator.ofInt(drawable0, e.DRAWABLE_ALPHA_COMPAT, new int[]{0});
                }
                else {
                    objectAnimator7 = ObjectAnimator.ofInt(drawable0, e.DRAWABLE_ALPHA_COMPAT, new int[]{0xFF});
                }
                objectAnimator7.addUpdateListener(new d(view1));
                g0.timings.getTiming("iconFade").apply(objectAnimator7);
                arrayList0.add(objectAnimator7);
                arrayList3 = arrayList2;
                arrayList3.add(new y5.e(((j)view1), drawable0));
            }
        }
        if(view1 instanceof j) {
            P4.j j0 = g0.positioning;
            this.g(view0, rectF0);
            rectF0.offset(this.h, this.i);
            this.g(view1, rectF1);
            rectF1.offset(-this.d(view0, view1, j0), 0.0f);
            float f9 = rectF0.centerX() - rectF1.left;
            P4.j j1 = g0.positioning;
            this.g(view0, rectF0);
            rectF0.offset(this.h, this.i);
            this.g(view1, rectF1);
            rectF1.offset(0.0f, -this.e(view0, view1, j1));
            float f10 = rectF0.centerY() - rectF1.top;
            ((FloatingActionButton)view0).getContentRect(rect0);
            float f11 = ((float)rect0.width()) / 2.0f;
            i i4 = g0.timings.getTiming("expansion");
            if(z) {
                if(!z1) {
                    ((j)view1).setRevealInfo(new b5.i(f9, f10, f11));
                }
                if(z1) {
                    f11 = ((j)view1).getRevealInfo().radius;
                }
                animator0 = b.createCircularReveal(((j)view1), f9, f10, a.distanceToFurthestCorner(f9, f10, 0.0f, 0.0f, f5, f6));
                animator0.addListener(new f(((j)view1)));
                long v = i4.getDelay();
                if(v > 0L) {
                    Animator animator1 = ViewAnimationUtils.createCircularReveal(view1, ((int)f9), ((int)f10), f11, f11);
                    animator1.setStartDelay(0L);
                    animator1.setDuration(v);
                    arrayList0.add(animator1);
                }
                arrayList5 = arrayList3;
                j2 = (j)view1;
            }
            else {
                float f12 = ((j)view1).getRevealInfo().radius;
                animator0 = b.createCircularReveal(((j)view1), f9, f10, f11);
                long v1 = i4.getDelay();
                arrayList5 = arrayList3;
                j2 = (j)view1;
                if(v1 > 0L) {
                    Animator animator2 = ViewAnimationUtils.createCircularReveal(view1, ((int)f9), ((int)f10), f12, f12);
                    animator2.setStartDelay(0L);
                    animator2.setDuration(v1);
                    arrayList0.add(animator2);
                }
                long v2 = g0.timings.getTotalDuration();
                long v3 = i4.getDelay() + i4.getDuration();
                if(v3 < v2) {
                    Animator animator3 = ViewAnimationUtils.createCircularReveal(view1, ((int)f9), ((int)f10), f11, f11);
                    animator3.setStartDelay(v3);
                    animator3.setDuration(v2 - v3);
                    arrayList0.add(animator3);
                }
            }
            i4.apply(animator0);
            arrayList0.add(animator0);
            arrayList4 = arrayList5;
            arrayList4.add(b.createCircularRevealListener(j2));
        }
        else {
            arrayList4 = arrayList3;
        }
        if(view1 instanceof j) {
            ColorStateList colorStateList0 = G0.getBackgroundTintList(view0);
            int v4 = colorStateList0 == null ? 0 : colorStateList0.getColorForState(view0.getDrawableState(), colorStateList0.getDefaultColor());
            if(z) {
                if(!z1) {
                    ((j)view1).setCircularRevealScrimColor(v4);
                }
                objectAnimator8 = ObjectAnimator.ofInt(((j)view1), h.CIRCULAR_REVEAL_SCRIM_COLOR, new int[]{0xFFFFFF & v4});
            }
            else {
                objectAnimator8 = ObjectAnimator.ofInt(((j)view1), h.CIRCULAR_REVEAL_SCRIM_COLOR, new int[]{v4});
            }
            objectAnimator8.setEvaluator(c.getInstance());
            g0.timings.getTiming("color").apply(objectAnimator8);
            arrayList0.add(objectAnimator8);
        }
        if(view1 instanceof ViewGroup && (!(view1 instanceof j) || b5.e.STRATEGY != 0)) {
            View view2 = view1.findViewById(O4.f.mtrl_child_content_container);
            ViewGroup viewGroup0 = null;
            if(view2 == null) {
                if(view1 instanceof y5.j || view1 instanceof y5.i) {
                    View view3 = ((ViewGroup)view1).getChildAt(0);
                    if(view3 instanceof ViewGroup) {
                        viewGroup0 = (ViewGroup)view3;
                    }
                }
                else if(view1 instanceof ViewGroup) {
                    viewGroup0 = (ViewGroup)view1;
                }
            }
            else if(view2 instanceof ViewGroup) {
                viewGroup0 = (ViewGroup)view2;
            }
            if(viewGroup0 != null) {
                if(z) {
                    if(!z1) {
                        P4.d.CHILDREN_ALPHA.set(viewGroup0, 0.0f);
                    }
                    objectAnimator9 = ObjectAnimator.ofFloat(viewGroup0, P4.d.CHILDREN_ALPHA, new float[]{1.0f});
                }
                else {
                    objectAnimator9 = ObjectAnimator.ofFloat(viewGroup0, P4.d.CHILDREN_ALPHA, new float[]{0.0f});
                }
                g0.timings.getTiming("contentFade").apply(objectAnimator9);
                arrayList0.add(objectAnimator9);
            }
        }
        AnimatorSet animatorSet0 = new AnimatorSet();
        P4.b.playTogether(animatorSet0, arrayList0);
        animatorSet0.addListener(new y5.c(view1, view0, z));
        int v5 = arrayList4.size();
        for(int v6 = 0; v6 < v5; ++v6) {
            animatorSet0.addListener(((Animator.AnimatorListener)arrayList4.get(v6)));
        }
        return animatorSet0;
    }

    public static Pair c(float f, float f1, boolean z, g g0) {
        if(f != 0.0f) {
            int v = Float.compare(f1, 0.0f);
            if(v != 0) {
                return (!z || f1 >= 0.0f) && (z || v <= 0) ? new Pair(g0.timings.getTiming("translationXCurveDownwards"), g0.timings.getTiming("translationYCurveDownwards")) : new Pair(g0.timings.getTiming("translationXCurveUpwards"), g0.timings.getTiming("translationYCurveUpwards"));
            }
        }
        return new Pair(g0.timings.getTiming("translationXLinear"), g0.timings.getTiming("translationYLinear"));
    }

    public final float d(View view0, View view1, P4.j j0) {
        RectF rectF0 = this.e;
        RectF rectF1 = this.f;
        this.g(view0, rectF0);
        rectF0.offset(this.h, this.i);
        this.g(view1, rectF1);
        switch(j0.gravity & 7) {
            case 1: {
                return rectF1.centerX() - rectF0.centerX() + j0.xAdjustment;
            }
            case 3: {
                return rectF1.left - rectF0.left + j0.xAdjustment;
            }
            case 5: {
                return rectF1.right - rectF0.right + j0.xAdjustment;
            }
            default: {
                return j0.xAdjustment + 0.0f;
            }
        }
    }

    public final float e(View view0, View view1, P4.j j0) {
        RectF rectF0 = this.e;
        RectF rectF1 = this.f;
        this.g(view0, rectF0);
        rectF0.offset(this.h, this.i);
        this.g(view1, rectF1);
        switch(j0.gravity & 0x70) {
            case 16: {
                return rectF1.centerY() - rectF0.centerY() + j0.yAdjustment;
            }
            case 0x30: {
                return rectF1.top - rectF0.top + j0.yAdjustment;
            }
            case 80: {
                return rectF1.bottom - rectF0.bottom + j0.yAdjustment;
            }
            default: {
                return j0.yAdjustment + 0.0f;
            }
        }
    }

    public static float f(g g0, i i0, float f) {
        i i1 = g0.timings.getTiming("expansion");
        return P4.a.lerp(f, 0.0f, i0.getInterpolator().getInterpolation(((float)(i1.getDuration() + i1.getDelay() + 17L - i0.getDelay())) / ((float)i0.getDuration())));
    }

    public final void g(View view0, RectF rectF0) {
        rectF0.set(0.0f, 0.0f, ((float)view0.getWidth()), ((float)view0.getHeight()));
        view0.getLocationInWindow(this.g);
        rectF0.offsetTo(((float)this.g[0]), ((float)this.g[1]));
        rectF0.offset(((float)(((int)(-view0.getTranslationX())))), ((float)(((int)(-view0.getTranslationY())))));
    }

    public abstract g h(Context arg1, boolean arg2);

    @Override  // com.google.android.material.transformation.ExpandableBehavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        if(view0.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if(view1 instanceof FloatingActionButton) {
            int v = ((FloatingActionButton)view1).getExpandedComponentIdHint();
            return v == 0 || v == view0.getId();
        }
        return false;
    }

    @Override  // q0.c
    public void onAttachedToLayoutParams(q0.f f0) {
        if(f0.dodgeInsetEdges == 0) {
            f0.dodgeInsetEdges = 80;
        }
    }
}

