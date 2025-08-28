package com.google.android.material.behavior;

import O0.m;
import S4.d;
import S4.e;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import q0.c;

public class SwipeDismissBehavior extends c {
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public static final int SWIPE_DIRECTION_ANY = 2;
    public static final int SWIPE_DIRECTION_END_TO_START = 1;
    public static final int SWIPE_DIRECTION_START_TO_END;
    public m b;
    public e c;
    public boolean d;
    public boolean e;
    public float f;
    public boolean g;
    public int h;
    public float i;
    public float j;
    public float k;
    public final S4.c l;

    public SwipeDismissBehavior() {
        super();
        this.f = 0.0f;
        this.h = 2;
        this.i = 0.5f;
        this.j = 0.0f;
        this.k = 0.5f;
        this.l = new S4.c(this);
    }

    public boolean canSwipeDismissView(View view0) {
        return true;
    }

    public int getDragState() {
        return this.b == null ? 0 : this.b.getViewDragState();
    }

    public e getListener() {
        return this.c;
    }

    @Override  // q0.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        boolean z = this.d;
        int v = motionEvent0.getActionMasked();
        switch(v) {
            case 0: {
                z = coordinatorLayout0.isPointInChildBounds(view0, ((int)motionEvent0.getX()), ((int)motionEvent0.getY()));
                this.d = z;
                break;
            }
            case 1: {
                this.d = false;
                break;
            }
            default: {
                if(v == 3) {
                    this.d = false;
                }
            }
        }
        if(z) {
            if(this.b == null) {
                this.b = this.g ? m.create(coordinatorLayout0, this.f, this.l) : m.create(coordinatorLayout0, this.l);
            }
            return !this.e && this.b.shouldInterceptTouchEvent(motionEvent0);
        }
        return false;
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        boolean z = super.onLayoutChild(coordinatorLayout0, view0, v);
        if(G0.getImportantForAccessibility(view0) == 0) {
            G0.setImportantForAccessibility(view0, 1);
            G0.removeAccessibilityAction(view0, 0x100000);
            if(this.canSwipeDismissView(view0)) {
                d d0 = new d(this);
                G0.replaceAccessibilityAction(view0, G0.m.ACTION_DISMISS, null, d0);
            }
        }
        return z;
    }

    @Override  // q0.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if(this.b != null) {
            if(!this.e || motionEvent0.getActionMasked() != 3) {
                this.b.processTouchEvent(motionEvent0);
            }
            return true;
        }
        return false;
    }

    public void setDragDismissDistance(float f) {
        this.i = Math.min(Math.max(0.0f, f), 1.0f);
    }

    public void setEndAlphaSwipeDistance(float f) {
        this.k = Math.min(Math.max(0.0f, f), 1.0f);
    }

    public void setListener(e e0) {
        this.c = e0;
    }

    public void setSensitivity(float f) {
        this.f = f;
        this.g = true;
    }

    public void setStartAlphaSwipeDistance(float f) {
        this.j = Math.min(Math.max(0.0f, f), 1.0f);
    }

    public void setSwipeDirection(int v) {
        this.h = v;
    }
}

