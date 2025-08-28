package com.kakao.adfit.e;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.ViewAnimator;
import com.kakao.adfit.ads.talk.TalkMediaAdView;
import com.kakao.adfit.c.b;
import com.kakao.adfit.d.q;
import com.kakao.adfit.d.r;
import com.kakao.adfit.n.j;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.s;

public abstract class a extends FrameLayout implements q {
    public static final class com.kakao.adfit.e.a.a {
        private com.kakao.adfit.e.a.a() {
            super();
        }

        public com.kakao.adfit.e.a.a(s s0) {
            this();
        }

        public final View a(View view0, View view1) {
            A.checkNotNullParameter(view0, "parent");
            A.checkNotNullParameter(view1, "targetView");
            if(A.areEqual(view1, view0)) {
                return view1;
            }
            ViewParent viewParent0 = view1.getParent();
            View view2 = viewParent0 instanceof View ? ((View)viewParent0) : null;
            if(view2 == null) {
                return view1;
            }
            while(view2.getBackground() == null) {
                ViewParent viewParent1 = view2.getParent();
                View view3 = viewParent1 instanceof View ? ((View)viewParent1) : null;
                if(view3 == null || A.areEqual(view3, view0)) {
                    break;
                }
                view2 = view3;
            }
            return view2;
        }
    }

    private r a;
    private final b b;
    private final com.kakao.adfit.e.b c;
    private Animator d;
    private boolean e;
    private boolean f;
    private boolean g;
    private WeakReference h;
    private final Drawable i;
    private float j;
    private final com.kakao.adfit.e.a.b k;
    public static final com.kakao.adfit.e.a.a l;

    static {
        a.l = new com.kakao.adfit.e.a.a(null);
    }

    public a(Context context0, AttributeSet attributeSet0, int v) {
        public static final class com.kakao.adfit.e.a.b extends ViewOutlineProvider {
            final a a;

            public com.kakao.adfit.e.a.b(a a0) {
                this.a = a0;
                super();
            }

            @Override  // android.view.ViewOutlineProvider
            public void getOutline(View view0, Outline outline0) {
                A.checkNotNullParameter(view0, "view");
                A.checkNotNullParameter(outline0, "outline");
                outline0.setRoundRect(0, 0, view0.getWidth(), view0.getHeight(), a.a(this.a));
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        b b0 = new b(context0, attributeSet0, v);
        b0.setBackgroundColor(0xFF000000);
        b0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        this.b = b0;
        com.kakao.adfit.e.b b1 = new com.kakao.adfit.e.b(context0, attributeSet0, v);
        b1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        b1.setBackgroundColor(Color.rgb(0xF3, 0xF3, 0xF3));
        this.c = b1;
        this.i = new ColorDrawable(0xFF000000);
        this.k = new com.kakao.adfit.e.a.b(this);
        this.addView(b0);
    }

    public static final float a(a a0) {
        return a0.j;
    }

    private static final void a(int v, int v1, ViewGroup.LayoutParams viewGroup$LayoutParams0, a a0, float f, float f1, Rect rect0, int v2, int v3, View view0, float f2, float f3, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(a0, "this$0");
        A.checkNotNullParameter(view0, "$bizBoardAdView");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
        float f4 = (float)(((Float)object0));
        int v4 = v - ((int)(((float)v1) * f4)) / 2 * 2;
        if(viewGroup$LayoutParams0 != null) {
            viewGroup$LayoutParams0.width = v4 + 2;
            a0.c.setLayoutParams(viewGroup$LayoutParams0);
        }
        b b0 = a0.b;
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = b0.getLayoutParams();
        if(viewGroup$LayoutParams1 == null) {
            viewGroup$LayoutParams1 = null;
        }
        else {
            viewGroup$LayoutParams1.width = v4;
        }
        b0.setLayoutParams(viewGroup$LayoutParams1);
        ImageView imageView0 = a0.getImageView();
        Matrix matrix0 = a0.getImageView().getImageMatrix();
        matrix0.setScale(f2, f2);
        matrix0.postTranslate((((float)v4) - f3 * f2) * 0.5f, 0.0f);
        imageView0.setImageMatrix(matrix0);
        if(a0.j < f) {
            float f5 = (f - f1) * f4 + f1;
            a0.j = f5;
            if(f5 < 0.5f) {
                a0.j = 0.0f;
            }
        }
        if(rect0 != null && v2 > 0) {
            rect0.right = v3 + ((int)(((float)v2) * f4));
            view0.setClipBounds(rect0);
            return;
        }
        a0.setAlpha(1.0f - f4);
    }

    private static final void a(a a0, int v, Ref.BooleanRef ref$BooleanRef0, Rect rect0, int v1, View view0, float f, int v2, int v3, FrameLayout.LayoutParams frameLayout$LayoutParams0, int v4, FrameLayout.LayoutParams frameLayout$LayoutParams1, float f1, float f2, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(a0, "this$0");
        A.checkNotNullParameter(ref$BooleanRef0, "$isFront");
        A.checkNotNullParameter(rect0, "$clipBounds");
        A.checkNotNullParameter(view0, "$bizBoardAdView");
        A.checkNotNullParameter(frameLayout$LayoutParams0, "$fakeBackgroundViewLayoutParams");
        A.checkNotNullParameter(frameLayout$LayoutParams1, "$wrapperLayoutLayoutParams");
        A.checkNotNullParameter(valueAnimator0, "it");
        if(!a0.e && (!a0.f || a0.getPanelLayout().getVisibility() == 0)) {
            Object object0 = valueAnimator0.getAnimatedValue();
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
            float f3 = (float)(((Float)object0));
            int v5 = (int)((1.0f - f3) * ((float)v));
            if(!ref$BooleanRef0.element) {
                int v6 = v5 - v1;
                rect0.right = v6;
                if(v6 > 0) {
                    view0.setClipBounds(rect0);
                }
                else {
                    a0.bringToFront();
                    view0.setClipBounds(null);
                    rect0.right = 0;
                    ref$BooleanRef0.element = true;
                }
            }
            if(f3 < 0.3f) {
                a0.c.setClipBounds(rect0);
                return;
            }
            float f4 = (f3 - 0.3f) / 0.7f;
            if(Float.compare(a0.j, 0.0f) > 0) {
                float f5 = (1.0f - f4) * f;
                a0.j = f5;
                if(f5 < 0.5f) {
                    a0.j = 0.0f;
                }
            }
            int v7 = ((int)(((float)v2) * f4)) / 2 * 2;
            int v8 = v3 + v7;
            if(a0.c.getParent() != null) {
                frameLayout$LayoutParams0.width = v8;
                a0.c.setLayoutParams(frameLayout$LayoutParams0);
                rect0.right = v5 - (v1 - v7 / 2);
                rect0.bottom = a0.c.getHeight();
                if(rect0.right > 0) {
                    a0.c.setClipBounds(rect0);
                }
                else {
                    a0.c.setVisibility(4);
                    try {
                        ViewParent viewParent0 = a0.c.getParent();
                        A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup)viewParent0).removeView(a0.c);
                    }
                    catch(Exception unused_ex) {
                    }
                }
            }
            int v9 = v8 - v4;
            frameLayout$LayoutParams1.width = v9;
            a0.b.setLayoutParams(frameLayout$LayoutParams1);
            ImageView imageView0 = a0.getImageView();
            Matrix matrix0 = a0.getImageView().getImageMatrix();
            matrix0.setScale(f1, f1);
            matrix0.postTranslate((((float)v9) - f2 * f1) * 0.5f, 0.0f);
            imageView0.setImageMatrix(matrix0);
            return;
        }
        a0.e = true;
        Animator animator0 = a0.d;
        if(animator0 != null) {
            animator0.cancel();
        }
    }

    private static final void a(a a0, ViewGroup.LayoutParams viewGroup$LayoutParams0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(a0, "this$0");
        A.checkNotNullParameter(viewGroup$LayoutParams0, "$wrapperLayoutLayoutParams");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        viewGroup$LayoutParams0.height = (int)(((Integer)object0));
        a0.b.setLayoutParams(viewGroup$LayoutParams0);
    }

    private static final void a(a a0, FrameLayout.LayoutParams frameLayout$LayoutParams0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(a0, "this$0");
        A.checkNotNullParameter(frameLayout$LayoutParams0, "$wrapperLayoutLayoutParams");
        A.checkNotNullParameter(valueAnimator0, "it");
        if(!a0.e && (!a0.f || a0.getPanelLayout().getVisibility() == 0)) {
            Object object0 = valueAnimator0.getAnimatedValue();
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
            frameLayout$LayoutParams0.height = (int)(((Integer)object0));
            a0.b.setLayoutParams(frameLayout$LayoutParams0);
            return;
        }
        a0.e = true;
        Animator animator0 = a0.d;
        if(animator0 != null) {
            animator0.cancel();
        }
    }

    @Override  // com.kakao.adfit.d.q
    public boolean a() {
        Animator animator0 = this.d;
        return animator0 != null && (!animator0.isStarted() || animator0.isRunning());
    }

    public static void b(a a0, FrameLayout.LayoutParams frameLayout$LayoutParams0, ValueAnimator valueAnimator0) {
        a.a(a0, frameLayout$LayoutParams0, valueAnimator0);
    }

    public static void d(a a0, ViewGroup.LayoutParams viewGroup$LayoutParams0, ValueAnimator valueAnimator0) {
        a.a(a0, viewGroup$LayoutParams0, valueAnimator0);
    }

    public static void e(a a0, int v, Ref.BooleanRef ref$BooleanRef0, Rect rect0, int v1, View view0, float f, int v2, int v3, FrameLayout.LayoutParams frameLayout$LayoutParams0, FrameLayout.LayoutParams frameLayout$LayoutParams1, float f1, float f2, ValueAnimator valueAnimator0) {
        a.a(a0, v, ref$BooleanRef0, rect0, v1, view0, f, v2, v3, frameLayout$LayoutParams0, 2, frameLayout$LayoutParams1, f1, f2, valueAnimator0);
    }

    public void e() {
        this.h = null;
    }

    public final boolean f() {
        return this.f;
    }

    public final boolean g() {
        return this.e;
    }

    public abstract float getAspectRatio();

    public abstract View getBottomPanelLayout();

    public final Drawable getDefaultImageDrawable() {
        return this.i;
    }

    public abstract ImageView getImageView();

    public abstract View getPanelLayout();

    public final Animator getRunningAnimation() {
        return this.d;
    }

    public final r getViewModel() {
        return this.a;
    }

    public final b getWrapperLayout() {
        return this.b;
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
        if(this.f) {
            this.l();
        }
    }

    public abstract void k();

    public void l() {
        public static final class c extends AnimatorListenerAdapter {
            final a a;
            final float b;

            public c(a a0, float f) {
                this.a = a0;
                this.b = f;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.a.j = this.b;
                if(this.a.c.getParent() != null) {
                    this.a.c.setVisibility(4);
                    try {
                        ViewParent viewParent0 = this.a.c.getParent();
                        A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup)viewParent0).removeView(this.a.c);
                    }
                    catch(Exception unused_ex) {
                    }
                }
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0, boolean z) {
                A.checkNotNullParameter(animator0, "animation");
                if(!this.a.getWrapperLayout().getClipToOutline()) {
                    this.a.getWrapperLayout().setOutlineProvider(this.a.k);
                    this.a.getWrapperLayout().setClipToOutline(true);
                }
            }
        }


        public static final class d extends AnimatorListenerAdapter {
            final a a;

            public d(a a0) {
                this.a = a0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.a.getBottomPanelLayout().setVisibility(8);
            }
        }


        public static final class e extends AnimatorListenerAdapter {
            final a a;

            public e(a a0) {
                this.a = a0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.a.getPanelLayout().setVisibility(8);
            }
        }


        public static final class f extends AnimatorListenerAdapter {
            final a a;
            final float b;
            final ViewGroup.LayoutParams c;

            public f(a a0, float f, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
                this.a = a0;
                this.b = f;
                this.c = viewGroup$LayoutParams0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.a.g = true;
                this.a.setRunningAnimation(null);
                this.c.width = -1;
                this.c.height = -2;
                this.a.getWrapperLayout().setLayoutParams(this.c);
                this.a.getImageView().setScaleType(ImageView.ScaleType.FIT_CENTER);
                r r0 = this.a.getViewModel();
                if(r0 != null) {
                    r0.o();
                }
                this.a.h();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!this.a.g()) {
                    this.a.getImageView().setScaleType(ImageView.ScaleType.MATRIX);
                    ImageView imageView0 = this.a.getImageView();
                    Matrix matrix0 = this.a.getImageView().getImageMatrix();
                    matrix0.setScale(this.b, this.b);
                    imageView0.setImageMatrix(matrix0);
                }
            }
        }

        int v6;
        float f4;
        int v3;
        int v2;
        this.f = true;
        if(!this.g && !this.a()) {
            ViewParent viewParent0 = this.getParent();
            ViewGroup viewGroup0 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
            if(viewGroup0 == null) {
                return;
            }
            com.kakao.adfit.e.a.a a$a0 = a.l;
            WeakReference weakReference0 = this.h;
            if(weakReference0 != null) {
                View view0 = (View)weakReference0.get();
                if(view0 != null) {
                    View view1 = a$a0.a(viewGroup0, view0);
                    if(viewGroup0.isAttachedToWindow() && view1.isAttachedToWindow()) {
                        int v = this.b.getMeasuredWidth();
                        int v1 = this.b.getMeasuredHeight();
                        if(this.e) {
                            v2 = viewGroup0.getWidth() - viewGroup0.getPaddingLeft() - viewGroup0.getPaddingRight();
                            v3 = (int)(((float)v2) / this.getAspectRatio());
                        }
                        else {
                            v2 = v;
                            v3 = v1;
                        }
                        int v4 = view1.getMeasuredWidth();
                        int v5 = view1.getMeasuredHeight();
                        if(v > 0 && v1 > 0 && v2 > 0 && v3 > 0 && v4 > 0 && v5 > 0) {
                            Drawable drawable0 = this.getImageView().getDrawable();
                            if(drawable0 == null) {
                                drawable0 = this.i;
                                this.getImageView().setImageDrawable(drawable0);
                            }
                            float f = (float)drawable0.getIntrinsicWidth();
                            float f1 = Math.min(((float)v2) / f, ((float)v3) / ((float)drawable0.getIntrinsicHeight()));
                            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.b.getLayoutParams();
                            A.checkNotNull(viewGroup$LayoutParams0);
                            ViewGroup.LayoutParams viewGroup$LayoutParams1 = this.c.getLayoutParams();
                            ValueAnimator valueAnimator0 = ValueAnimator.ofInt(new int[]{v1, v5});
                            valueAnimator0.addUpdateListener(new Q4.b(4, this, viewGroup$LayoutParams0));
                            float f2 = this.j;
                            Context context0 = this.getContext();
                            A.checkNotNullExpressionValue(context0, "context");
                            float f3 = j.a(context0, 5.0f);
                            Rect rect0 = view1.getClipBounds();
                            if(rect0 == null) {
                                f4 = f2;
                                v6 = v4;
                            }
                            else {
                                f4 = f2;
                                v6 = rect0.right;
                            }
                            ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                            valueAnimator1.addUpdateListener(new com.kakao.adfit.e.j(v, v - v4, viewGroup$LayoutParams1, this, f3, f4, rect0, v4 - v6, v6, view1, f1, f));
                            valueAnimator1.addListener(new c(this, f3));
                            View view2 = this.getBottomPanelLayout();
                            Property property0 = ViewAnimator.ALPHA;
                            ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(view2, property0, new float[]{1.0f, 0.0f});
                            objectAnimator0.addListener(new d(this));
                            ObjectAnimator objectAnimator1 = ObjectAnimator.ofFloat(this.getPanelLayout(), property0, new float[]{1.0f, 0.0f});
                            objectAnimator1.addListener(new e(this));
                            valueAnimator0.setDuration(700L);
                            valueAnimator1.setStartDelay(600L);
                            valueAnimator1.setDuration(300L);
                            objectAnimator0.setDuration(150L);
                            objectAnimator1.setStartDelay(350L);
                            objectAnimator1.setDuration(150L);
                            AnimatorSet animatorSet0 = new AnimatorSet();
                            animatorSet0.setInterpolator(new AccelerateDecelerateInterpolator());
                            if(this.e) {
                                int v7 = v3 - v5;
                                int v8 = v3 - v1;
                                if(v7 > v8) {
                                    long v9 = valueAnimator0.getDuration();
                                    valueAnimator0.setDuration(v9 - ((long)v8) * v9 / ((long)v7));
                                    valueAnimator1.setStartDelay(Math.max(valueAnimator0.getDuration() - 100L, 0L));
                                    animatorSet0.play(valueAnimator0).with(valueAnimator1);
                                }
                                else {
                                    valueAnimator1.setStartDelay(0L);
                                    animatorSet0.play(valueAnimator1);
                                }
                            }
                            else {
                                animatorSet0.play(valueAnimator0).with(valueAnimator1).with(objectAnimator0).with(objectAnimator1);
                            }
                            animatorSet0.addListener(new f(this, f1, viewGroup$LayoutParams0));
                            this.d = animatorSet0;
                            r r0 = this.a;
                            if(r0 != null) {
                                r0.r();
                            }
                            this.i();
                            animatorSet0.start();
                        }
                    }
                }
            }
        }
    }

    public void m() {
        public static final class g extends AnimatorListenerAdapter {
            final a a;
            final View b;

            public g(a a0, View view0) {
                this.a = a0;
                this.b = view0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!this.a.g()) {
                    try {
                        this.a.getWrapperLayout().removeView(this.b);
                    }
                    catch(Exception unused_ex) {
                    }
                }
            }
        }


        public static final class h extends AnimatorListenerAdapter {
            final a a;
            final FrameLayout.LayoutParams b;

            public h(a a0, FrameLayout.LayoutParams frameLayout$LayoutParams0) {
                this.a = a0;
                this.b = frameLayout$LayoutParams0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!this.a.g()) {
                    this.a.getImageView().setScaleType(ImageView.ScaleType.FIT_CENTER);
                    this.b.width = -1;
                    this.b.height = -2;
                    this.a.getWrapperLayout().setLayoutParams(this.b);
                }
            }
        }


        public static final class i extends AnimatorListenerAdapter {
            final a a;

            public i(a a0) {
                this.a = a0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0, boolean z) {
                A.checkNotNullParameter(animator0, "animation");
                if(this.a.f()) {
                    Animator animator1 = this.a.getRunningAnimation();
                    if(animator1 != null) {
                        animator1.cancel();
                    }
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!this.a.f()) {
                    this.a.getPanelLayout().setVisibility(0);
                }
            }
        }


        public static final class com.kakao.adfit.e.a.j extends AnimatorListenerAdapter {
            final a a;

            public com.kakao.adfit.e.a.j(a a0) {
                this.a = a0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.a.setRunningAnimation(null);
                r r0 = this.a.getViewModel();
                if(r0 != null) {
                    r0.n();
                }
                this.a.j();
            }
        }


        public static final class k extends AnimatorListenerAdapter {
            final a a;
            final Ref.BooleanRef b;
            final View c;
            final FrameLayout.LayoutParams d;
            final float e;

            public k(a a0, Ref.BooleanRef ref$BooleanRef0, View view0, FrameLayout.LayoutParams frameLayout$LayoutParams0, float f) {
                this.a = a0;
                this.b = ref$BooleanRef0;
                this.c = view0;
                this.d = frameLayout$LayoutParams0;
                this.e = f;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(this.a.g()) {
                    return;
                }
                if(!this.b.element) {
                    this.a.bringToFront();
                    this.c.setClipBounds(null);
                    this.b.element = true;
                }
                this.a.j = 0.0f;
                this.a.getWrapperLayout().setClipToOutline(false);
                this.a.getWrapperLayout().setOutlineProvider(null);
                this.d.width = -1;
                this.a.getWrapperLayout().setLayoutParams(this.d);
                ImageView imageView0 = this.a.getImageView();
                Matrix matrix0 = this.a.getImageView().getImageMatrix();
                matrix0.setScale(this.e, this.e);
                imageView0.setImageMatrix(matrix0);
                if(this.a.c.getParent() != null) {
                    this.a.c.setVisibility(4);
                    try {
                        ViewParent viewParent0 = this.a.c.getParent();
                        A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup)viewParent0).removeView(this.a.c);
                    }
                    catch(Exception unused_ex) {
                    }
                }
            }
        }

        if(this.a()) {
            return;
        }
        ViewParent viewParent0 = this.getParent();
        ViewGroup viewGroup0 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
        if(viewGroup0 == null) {
            return;
        }
        com.kakao.adfit.e.a.a a$a0 = a.l;
        WeakReference weakReference0 = this.h;
        if(weakReference0 != null) {
            View view0 = (View)weakReference0.get();
            if(view0 != null) {
                View view1 = a$a0.a(viewGroup0, view0);
                if(viewGroup0.isAttachedToWindow() && view1.isAttachedToWindow()) {
                    int v = view1.getMeasuredWidth();
                    int v1 = view1.getMeasuredHeight();
                    int v2 = viewGroup0.getWidth() - viewGroup0.getPaddingLeft() - viewGroup0.getPaddingRight();
                    int v3 = (int)(((float)v2) / this.getAspectRatio());
                    if(v > 0 && v1 > 0 && v2 > 0 && v3 > 0) {
                        int v4 = v2 - v;
                        Drawable drawable0 = this.getImageView().getDrawable();
                        if(drawable0 == null) {
                            drawable0 = this.i;
                            this.getImageView().setImageDrawable(drawable0);
                        }
                        float f = (float)drawable0.getIntrinsicWidth();
                        float f1 = Math.min(((float)v2) / f, ((float)v3) / ((float)drawable0.getIntrinsicHeight()));
                        this.getImageView().setScaleType(ImageView.ScaleType.MATRIX);
                        ImageView imageView0 = this.getImageView();
                        Matrix matrix0 = this.getImageView().getImageMatrix();
                        matrix0.setScale(f1, f1);
                        matrix0.postTranslate((((float)(v - 2)) - f * f1) * 0.5f, 0.0f);
                        imageView0.setImageMatrix(matrix0);
                        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(v - 2, v1, 17);
                        this.b.setLayoutParams(frameLayout$LayoutParams0);
                        FrameLayout.LayoutParams frameLayout$LayoutParams1 = new FrameLayout.LayoutParams(v, v1, 17);
                        this.c.setLayoutParams(frameLayout$LayoutParams1);
                        this.addView(this.c);
                        viewGroup0.bringChildToFront(view1);
                        View view2 = new View(this.getContext());
                        view2.setAlpha(0.5f);
                        view2.setBackgroundColor(0xFF000000);
                        FrameLayout.LayoutParams frameLayout$LayoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                        this.b.addView(view2, frameLayout$LayoutParams2);
                        Property property0 = ViewAnimator.ALPHA;
                        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(view2, property0, new float[]{0.5f, 0.0f});
                        objectAnimator0.addListener(new g(this, view2));
                        Context context0 = this.getContext();
                        A.checkNotNullExpressionValue(context0, "context");
                        float f2 = j.a(context0, 5.0f);
                        this.j = f2;
                        this.b.setOutlineProvider(this.k);
                        this.b.setClipToOutline(true);
                        this.c.setOutlineProvider(this.k);
                        this.c.setClipToOutline(true);
                        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
                        k a$k0 = new k(this, ref$BooleanRef0, view1, frameLayout$LayoutParams0, f1);
                        Rect rect0 = new Rect();
                        rect0.bottom = v1;
                        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                        valueAnimator0.addUpdateListener(new com.kakao.adfit.e.i(this, v + v4 / 2, ref$BooleanRef0, rect0, v4 / 2, view1, f2, v4, v, frameLayout$LayoutParams1, frameLayout$LayoutParams0, f1, f));
                        valueAnimator0.addListener(a$k0);
                        ValueAnimator valueAnimator1 = ValueAnimator.ofInt(new int[]{v1, v3});
                        valueAnimator1.addUpdateListener(new Q4.b(3, this, frameLayout$LayoutParams0));
                        valueAnimator1.addListener(new h(this, frameLayout$LayoutParams0));
                        ObjectAnimator objectAnimator1 = ObjectAnimator.ofFloat(this.getPanelLayout(), property0, new float[]{0.0f, 1.0f});
                        objectAnimator1.addListener(new i(this));
                        ValueAnimator valueAnimator2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                        objectAnimator0.setDuration(1400L);
                        valueAnimator0.setDuration(700L);
                        valueAnimator1.setStartDelay(700L);
                        valueAnimator1.setDuration(700L);
                        objectAnimator1.setStartDelay(1300L);
                        objectAnimator1.setDuration(300L);
                        valueAnimator2.setDuration(300L);
                        AnimatorSet animatorSet0 = new AnimatorSet();
                        animatorSet0.setInterpolator(new AccelerateDecelerateInterpolator());
                        animatorSet0.play(valueAnimator0).with(valueAnimator1).with(objectAnimator0).with(objectAnimator1);
                        animatorSet0.play(valueAnimator2).after(valueAnimator1);
                        animatorSet0.addListener(new com.kakao.adfit.e.a.j(this));
                        this.d = animatorSet0;
                        r r0 = this.a;
                        if(r0 != null) {
                            r0.x();
                        }
                        this.k();
                        animatorSet0.start();
                    }
                }
            }
        }
    }

    public abstract void setAspectRatio(float arg1);

    public final void setRunningAnimation(Animator animator0) {
        this.d = animator0;
    }

    public void setTargetBizBoardAdView(View view0) {
        Drawable drawable0;
        A.checkNotNullParameter(view0, "v");
        this.h = new WeakReference(view0);
        TalkMediaAdView talkMediaAdView0 = view0 instanceof TalkMediaAdView ? ((TalkMediaAdView)view0) : null;
        if(talkMediaAdView0 == null) {
            drawable0 = null;
        }
        else {
            com.kakao.adfit.e.b b0 = talkMediaAdView0.getFakeBackgroundView();
            drawable0 = b0 == null ? null : b0.getDrawable();
        }
        if(drawable0 != null) {
            this.c.setImageDrawable(drawable0);
            this.c.setBackgroundColor(0);
            return;
        }
        this.c.setImageDrawable(null);
        int v = Color.rgb(0xF3, 0xF3, 0xF3);
        this.c.setBackgroundColor(v);
    }

    public final void setViewModel(r r0) {
        this.a = r0;
    }
}

