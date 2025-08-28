package net.daum.android.cafe.activity.myfeed.subscribe.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\rH\u0002J\u0010\u0010\u0016\u001A\u00020\u00142\u0006\u0010\u0017\u001A\u00020\u0018H\u0016J\u0010\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u0017\u001A\u00020\u0018H\u0002R\u000E\u0010\u000B\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u0016\u0010\u000F\u001A\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/widget/PopularNestedScrollableHost;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "touchSlop", "initialX", "", "initialY", "child", "Landroid/view/View;", "getChild", "()Landroid/view/View;", "canChildScroll", "", "delta", "onInterceptTouchEvent", "e", "Landroid/view/MotionEvent;", "handleInterceptTouchEvent", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularNestedScrollableHost extends FrameLayout {
    public static final int $stable = 8;
    public final int b;
    public float c;
    public float d;

    public PopularNestedScrollableHost(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 0, 14, null);
    }

    public PopularNestedScrollableHost(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 0, 12, null);
    }

    public PopularNestedScrollableHost(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, v, 0, 8, null);
    }

    public PopularNestedScrollableHost(Context context0, AttributeSet attributeSet0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, v1);
        this.b = ViewConfiguration.get(context0).getScaledTouchSlop();
    }

    public PopularNestedScrollableHost(Context context0, AttributeSet attributeSet0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(context0, attributeSet0, v, v1);
    }

    private final View getChild() {
        return this.getChildCount() <= 0 ? null : this.getChildAt(0);
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        A.checkNotNullParameter(motionEvent0, "e");
        View view0 = this.getChild();
        if((view0 == null ? false : view0.canScrollHorizontally(1))) {
        label_5:
            switch(motionEvent0.getAction()) {
                case 0: {
                    this.c = motionEvent0.getX();
                    this.d = motionEvent0.getY();
                    this.getParent().requestDisallowInterceptTouchEvent(true);
                    return super.onInterceptTouchEvent(motionEvent0);
                }
                case 2: {
                    float f = motionEvent0.getX() - this.c;
                    float f1 = Math.abs(f);
                    float f2 = Math.abs(motionEvent0.getY() - this.d);
                    float f3 = (float)this.b;
                    if(f1 * 0.5f > f3 || f2 * 1.0f > f3) {
                        if(f2 * 1.0f > f1 * 0.5f) {
                            this.getParent().requestDisallowInterceptTouchEvent(false);
                            return super.onInterceptTouchEvent(motionEvent0);
                        }
                        View view2 = this.getChild();
                        if((view2 == null ? false : view2.canScrollHorizontally(-((int)Math.signum(f))))) {
                            this.getParent().requestDisallowInterceptTouchEvent(true);
                            return super.onInterceptTouchEvent(motionEvent0);
                        }
                        this.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    break;
                }
                default: {
                    return super.onInterceptTouchEvent(motionEvent0);
                }
            }
        }
        else {
            View view1 = this.getChild();
            if((view1 == null ? false : view1.canScrollHorizontally(-1))) {
                goto label_5;
            }
        }
        return super.onInterceptTouchEvent(motionEvent0);
    }
}

