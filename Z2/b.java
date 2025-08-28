package Z2;

import a3.c;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import com.futuremind.fastscroll.FastScroller;

public final class b implements View.OnTouchListener {
    public final FastScroller b;

    public b(FastScroller fastScroller0) {
        super();
        this.b = fastScroller0;
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        int v1;
        int v;
        float f;
        FastScroller fastScroller0 = this.b;
        fastScroller0.requestDisallowInterceptTouchEvent(true);
        if(motionEvent0.getAction() == 0) {
            c c0 = fastScroller0.n;
            if(c0 != null) {
                c0.onHandleGrabbed();
            }
            fastScroller0.m = true;
            fastScroller0.o = motionEvent0.getRawX();
            fastScroller0.p = motionEvent0.getRawY();
            fastScroller0.r = motionEvent0.getX();
            fastScroller0.q = motionEvent0.getY();
            return true;
        }
        switch(motionEvent0.getAction()) {
            case 1: {
                fastScroller0.m = false;
                c c1 = fastScroller0.n;
                if(c1 != null) {
                    c1.onHandleReleased();
                }
                fastScroller0.o = 0.0f;
                fastScroller0.p = 0.0f;
                fastScroller0.r = 0.0f;
                fastScroller0.q = 0.0f;
                return true;
            }
            case 2: {
                fastScroller0.m = true;
                if(fastScroller0.isVertical()) {
                    f = motionEvent0.getRawY() - (e.getViewRawY(fastScroller0.e) + fastScroller0.q);
                    v = fastScroller0.getHeight();
                    v1 = fastScroller0.e.getHeight();
                }
                else {
                    f = motionEvent0.getRawX() - (e.getViewRawX(fastScroller0.e) + fastScroller0.r);
                    v = fastScroller0.getWidth();
                    v1 = fastScroller0.e.getWidth();
                }
                float f1 = f / ((float)(v - v1));
                float f2 = motionEvent0.getRawX() - fastScroller0.o;
                float f3 = motionEvent0.getRawY() - fastScroller0.p;
                if(fastScroller0.isVertical()) {
                    if(Math.abs(f3 - ((float)(fastScroller0.e.getHeight() / 2))) > 2.0f) {
                        fastScroller0.setScrollerPosition(f1);
                        FastScroller.a(fastScroller0, f1);
                        return true;
                    }
                }
                else if(Math.abs(f2 - ((float)(fastScroller0.e.getWidth() / 2))) > 2.0f) {
                    fastScroller0.setScrollerPosition(f1);
                    FastScroller.a(fastScroller0, f1);
                }
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

