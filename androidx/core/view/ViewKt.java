package androidx.core.view;

import Ab.k;
import U7.l;
import U7.p;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.r;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;
import kotlin.sequences.v;
import kotlin.sequences.x;

public abstract class ViewKt {
    public static final void doOnAttach(View view0, l l0) {
        if(view0.isAttachedToWindow()) {
            l0.invoke(view0);
            return;
        }
        view0.addOnAttachStateChangeListener(new Q0(view0, l0));
    }

    public static final void doOnDetach(View view0, l l0) {
        if(!view0.isAttachedToWindow()) {
            l0.invoke(view0);
            return;
        }
        view0.addOnAttachStateChangeListener(new R0(view0, l0));
    }

    public static final void doOnLayout(View view0, l l0) {
        if(view0.isLaidOut() && !view0.isLayoutRequested()) {
            l0.invoke(view0);
            return;
        }
        view0.addOnLayoutChangeListener(new S0(l0));
    }

    public static final void doOnNextLayout(View view0, l l0) {
        view0.addOnLayoutChangeListener(new T0(l0));
    }

    public static final e0 doOnPreDraw(View view0, l l0) {
        return e0.add(view0, new U0(l0, view0));
    }

    public static final Bitmap drawToBitmap(View view0, Bitmap.Config bitmap$Config0) {
        if(!view0.isLaidOut()) {
            throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
        }
        Bitmap bitmap0 = Bitmap.createBitmap(view0.getWidth(), view0.getHeight(), bitmap$Config0);
        Canvas canvas0 = new Canvas(bitmap0);
        canvas0.translate(-((float)view0.getScrollX()), -((float)view0.getScrollY()));
        view0.draw(canvas0);
        return bitmap0;
    }

    public static Bitmap drawToBitmap$default(View view0, Bitmap.Config bitmap$Config0, int v, Object object0) {
        if((v & 1) != 0) {
            bitmap$Config0 = Bitmap.Config.ARGB_8888;
        }
        return ViewKt.drawToBitmap(view0, bitmap$Config0);
    }

    public static final t getAllViews(View view0) {
        return x.sequence(new p(view0, null) {
            final View $this_allViews;
            private Object L$0;
            int label;

            {
                this.$this_allViews = view0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.core.view.ViewKt.allViews.1(this.$this_allViews, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((androidx.core.view.ViewKt.allViews.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                v v0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v0 = (v)this.L$0;
                        this.L$0 = v0;
                        this.label = 1;
                        if(v0.yield(this.$this_allViews, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        v0 = (v)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                View view0 = this.$this_allViews;
                if(view0 instanceof ViewGroup) {
                    t t0 = ViewGroupKt.getDescendants(((ViewGroup)view0));
                    this.L$0 = null;
                    this.label = 2;
                    if(v0.yieldAll(t0, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t getAncestors(View view0) {
        return SequencesKt__SequencesKt.generateSequence(view0.getParent(), androidx.core.view.ViewKt.ancestors.1.INSTANCE);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.core.view.ViewKt.ancestors.1 extends FunctionReferenceImpl implements l {
            public static final androidx.core.view.ViewKt.ancestors.1 INSTANCE;

            static {
                androidx.core.view.ViewKt.ancestors.1.INSTANCE = new androidx.core.view.ViewKt.ancestors.1();
            }

            public androidx.core.view.ViewKt.ancestors.1() {
                super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
            }

            public final ViewParent invoke(ViewParent viewParent0) {
                return viewParent0.getParent();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ViewParent)object0));
            }
        }

    }

    public static final int getMarginBottom(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) : null;
        return viewGroup$MarginLayoutParams0 == null ? 0 : viewGroup$MarginLayoutParams0.bottomMargin;
    }

    public static final int getMarginEnd(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).getMarginEnd() : 0;
    }

    public static final int getMarginLeft(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) : null;
        return viewGroup$MarginLayoutParams0 == null ? 0 : viewGroup$MarginLayoutParams0.leftMargin;
    }

    public static final int getMarginRight(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) : null;
        return viewGroup$MarginLayoutParams0 == null ? 0 : viewGroup$MarginLayoutParams0.rightMargin;
    }

    public static final int getMarginStart(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).getMarginStart() : 0;
    }

    public static final int getMarginTop(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) : null;
        return viewGroup$MarginLayoutParams0 == null ? 0 : viewGroup$MarginLayoutParams0.topMargin;
    }

    public static final boolean isGone(View view0) {
        return view0.getVisibility() == 8;
    }

    public static final boolean isInvisible(View view0) {
        return view0.getVisibility() == 4;
    }

    public static final boolean isVisible(View view0) {
        return view0.getVisibility() == 0;
    }

    public static final Runnable postDelayed(View view0, long v, U7.a a0) {
        Runnable runnable0 = new V0(a0);
        view0.postDelayed(runnable0, v);
        return runnable0;
    }

    public static final Runnable postOnAnimationDelayed(View view0, long v, U7.a a0) {
        Runnable runnable0 = new k(a0, 14);
        view0.postOnAnimationDelayed(runnable0, v);
        return runnable0;
    }

    public static final void setGone(View view0, boolean z) {
        view0.setVisibility((z ? 8 : 0));
    }

    public static final void setInvisible(View view0, boolean z) {
        view0.setVisibility((z ? 4 : 0));
    }

    public static final void setPadding(View view0, int v) {
        view0.setPadding(v, v, v, v);
    }

    public static final void setVisible(View view0, boolean z) {
        view0.setVisibility((z ? 0 : 8));
    }

    public static final void updateLayoutParams(View view0, l l0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        l0.invoke(viewGroup$LayoutParams0);
        view0.setLayoutParams(viewGroup$LayoutParams0);
    }

    public static final void updateLayoutParamsTyped(View view0, l l0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        A.reifiedOperationMarker(1, "T");
        l0.invoke(viewGroup$LayoutParams0);
        view0.setLayoutParams(viewGroup$LayoutParams0);
    }

    public static final void updatePadding(View view0, int v, int v1, int v2, int v3) {
        view0.setPadding(v, v1, v2, v3);
    }

    public static void updatePadding$default(View view0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = view0.getPaddingLeft();
        }
        if((v4 & 2) != 0) {
            v1 = view0.getPaddingTop();
        }
        if((v4 & 4) != 0) {
            v2 = view0.getPaddingRight();
        }
        if((v4 & 8) != 0) {
            v3 = view0.getPaddingBottom();
        }
        view0.setPadding(v, v1, v2, v3);
    }

    public static final void updatePaddingRelative(View view0, int v, int v1, int v2, int v3) {
        view0.setPaddingRelative(v, v1, v2, v3);
    }

    public static void updatePaddingRelative$default(View view0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = view0.getPaddingStart();
        }
        if((v4 & 2) != 0) {
            v1 = view0.getPaddingTop();
        }
        if((v4 & 4) != 0) {
            v2 = view0.getPaddingEnd();
        }
        if((v4 & 8) != 0) {
            v3 = view0.getPaddingBottom();
        }
        view0.setPaddingRelative(v, v1, v2, v3);
    }
}

