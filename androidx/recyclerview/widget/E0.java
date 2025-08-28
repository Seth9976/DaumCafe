package androidx.recyclerview.widget;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;

public final class e0 implements j1 {
    public final o0 a;

    public e0(o0 o00) {
        super();
        this.a = o00;
    }

    @Override  // androidx.recyclerview.widget.j1
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        o0 o00 = this.a;
        o00.x.onTouchEvent(motionEvent0);
        int v = motionEvent0.getActionMasked();
        m0 m00 = null;
        if(v == 0) {
            o00.l = motionEvent0.getPointerId(0);
            o00.d = motionEvent0.getX();
            o00.e = motionEvent0.getY();
            VelocityTracker velocityTracker0 = o00.t;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
            }
            o00.t = VelocityTracker.obtain();
            if(o00.c == null) {
                ArrayList arrayList0 = o00.p;
                if(!arrayList0.isEmpty()) {
                    View view0 = o00.e(motionEvent0);
                    for(int v1 = arrayList0.size() - 1; v1 >= 0; --v1) {
                        m0 m01 = (m0)arrayList0.get(v1);
                        if(m01.f.itemView == view0) {
                            m00 = m01;
                            break;
                        }
                    }
                }
                if(m00 != null) {
                    o00.d -= m00.j;
                    o00.e -= m00.k;
                    z1 z10 = m00.f;
                    o00.d(z10, true);
                    if(o00.a.remove(z10.itemView)) {
                        o00.m.clearView(o00.r, z10);
                    }
                    o00.j(z10, m00.g);
                    o00.k(motionEvent0, o00.o, 0);
                }
            }
        }
        else if(v == 1 || v == 3) {
            o00.l = -1;
            o00.j(null, 0);
        }
        else {
            int v2 = o00.l;
            if(v2 != -1) {
                int v3 = motionEvent0.findPointerIndex(v2);
                if(v3 >= 0) {
                    o00.b(motionEvent0, v, v3);
                }
            }
        }
        VelocityTracker velocityTracker1 = o00.t;
        if(velocityTracker1 != null) {
            velocityTracker1.addMovement(motionEvent0);
        }
        return o00.c != null;
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
        if(!z) {
            return;
        }
        this.a.j(null, 0);
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        o0 o00 = this.a;
        o00.x.onTouchEvent(motionEvent0);
        VelocityTracker velocityTracker0 = o00.t;
        if(velocityTracker0 != null) {
            velocityTracker0.addMovement(motionEvent0);
        }
        if(o00.l == -1) {
            return;
        }
        int v = motionEvent0.getActionMasked();
        int v1 = motionEvent0.findPointerIndex(o00.l);
        if(v1 >= 0) {
            o00.b(motionEvent0, v, v1);
        }
        int v2 = 0;
        z1 z10 = o00.c;
        if(z10 == null) {
            return;
        }
        switch(v) {
            case 1: {
                o00.j(null, 0);
                o00.l = -1;
                return;
            }
            case 2: {
                if(v1 >= 0) {
                    o00.k(motionEvent0, o00.o, v1);
                    o00.h(z10);
                    o00.r.removeCallbacks(o00.s);
                    o00.s.run();
                    o00.r.invalidate();
                    return;
                }
                break;
            }
            case 3: {
                VelocityTracker velocityTracker1 = o00.t;
                if(velocityTracker1 != null) {
                    velocityTracker1.clear();
                }
                o00.j(null, 0);
                o00.l = -1;
                return;
            }
            case 6: {
                int v3 = motionEvent0.getActionIndex();
                if(motionEvent0.getPointerId(v3) == o00.l) {
                    if(v3 == 0) {
                        v2 = 1;
                    }
                    o00.l = motionEvent0.getPointerId(v2);
                    o00.k(motionEvent0, o00.o, v3);
                    return;
                }
                break;
            }
        }
    }
}

