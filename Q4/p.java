package Q4;

import B0.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;

public abstract class p extends r {
    public o e;
    public OverScroller f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public VelocityTracker k;

    public p() {
        super();
        this.h = -1;
        this.j = -1;
    }

    public p(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.h = -1;
        this.j = -1;
    }

    public boolean c(View view0) {
        return false;
    }

    public int d(View view0) {
        return -view0.getHeight();
    }

    public int e(View view0) {
        return view0.getHeight();
    }

    public void f(CoordinatorLayout coordinatorLayout0, View view0) {
    }

    public int g(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2) {
        int v3 = this.getTopAndBottomOffset();
        if(v1 != 0 && v3 >= v1 && v3 <= v2) {
            int v4 = a.clamp(v, v1, v2);
            if(v3 != v4) {
                this.setTopAndBottomOffset(v4);
                return v3 - v4;
            }
        }
        return 0;
    }

    public final void h(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        this.g(coordinatorLayout0, view0, v, 0x80000000, 0x7FFFFFFF);
    }

    @Override  // q0.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if(this.j < 0) {
            this.j = ViewConfiguration.get(coordinatorLayout0.getContext()).getScaledTouchSlop();
        }
        if(motionEvent0.getActionMasked() == 2 && this.g) {
            int v = this.h;
            if(v == -1) {
                return false;
            }
            int v1 = motionEvent0.findPointerIndex(v);
            if(v1 == -1) {
                return false;
            }
            int v2 = (int)motionEvent0.getY(v1);
            if(Math.abs(v2 - this.i) > this.j) {
                this.i = v2;
                return true;
            }
        }
        if(motionEvent0.getActionMasked() == 0) {
            this.h = -1;
            int v3 = (int)motionEvent0.getX();
            int v4 = (int)motionEvent0.getY();
            boolean z = this.c(view0) && coordinatorLayout0.isPointInChildBounds(view0, v3, v4);
            this.g = z;
            if(z) {
                this.i = v4;
                this.h = motionEvent0.getPointerId(0);
                if(this.k == null) {
                    this.k = VelocityTracker.obtain();
                }
                if(this.f != null && !this.f.isFinished()) {
                    this.f.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker0 = this.k;
        if(velocityTracker0 != null) {
            velocityTracker0.addMovement(motionEvent0);
        }
        return false;
    }

    @Override  // q0.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        boolean z;
        switch(motionEvent0.getActionMasked()) {
            case 1: {
                VelocityTracker velocityTracker0 = this.k;
                if(velocityTracker0 == null) {
                    z = false;
                }
                else {
                    velocityTracker0.addMovement(motionEvent0);
                    this.k.computeCurrentVelocity(1000);
                    float f = this.k.getYVelocity(this.h);
                    int v = this.e(view0);
                    o o0 = this.e;
                    if(o0 != null) {
                        view0.removeCallbacks(o0);
                        this.e = null;
                    }
                    if(this.f == null) {
                        this.f = new OverScroller(view0.getContext());
                    }
                    this.f.fling(0, this.getTopAndBottomOffset(), 0, Math.round(f), 0, 0, -v, 0);
                    if(this.f.computeScrollOffset()) {
                        o o1 = new o(this, coordinatorLayout0, view0);
                        this.e = o1;
                        G0.postOnAnimation(view0, o1);
                    }
                    else {
                        this.f(coordinatorLayout0, view0);
                    }
                    z = true;
                }
                goto label_37;
            }
            case 2: {
                int v1 = motionEvent0.findPointerIndex(this.h);
                if(v1 == -1) {
                    return false;
                }
                int v2 = (int)motionEvent0.getY(v1);
                int v3 = this.i - v2;
                this.i = v2;
                int v4 = this.d(view0);
                this.g(coordinatorLayout0, view0, this.a() - v3, v4, 0);
                z = false;
                break;
            }
            case 3: {
                z = false;
            label_37:
                this.g = false;
                this.h = -1;
                VelocityTracker velocityTracker1 = this.k;
                if(velocityTracker1 != null) {
                    velocityTracker1.recycle();
                    this.k = null;
                }
                break;
            }
            case 6: {
                int v5 = motionEvent0.getActionIndex() == 0 ? 1 : 0;
                this.h = motionEvent0.getPointerId(v5);
                this.i = (int)(motionEvent0.getY(v5) + 0.5f);
                z = false;
                break;
            }
            default: {
                z = false;
            }
        }
        VelocityTracker velocityTracker2 = this.k;
        if(velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent0);
        }
        return this.g || z;
    }
}

