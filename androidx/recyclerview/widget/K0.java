package androidx.recyclerview.widget;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.View;

public final class k0 extends GestureDetector.SimpleOnGestureListener {
    public boolean b;
    public final o0 c;

    public k0(o0 o00) {
        this.c = o00;
        super();
        this.b = true;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onDown(MotionEvent motionEvent0) {
        return true;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public void onLongPress(MotionEvent motionEvent0) {
        if(!this.b) {
            return;
        }
        o0 o00 = this.c;
        View view0 = o00.e(motionEvent0);
        if(view0 != null) {
            z1 z10 = o00.r.getChildViewHolder(view0);
            if(z10 == null || !o00.m.hasDragFlag(o00.r, z10)) {
                return;
            }
            int v = motionEvent0.getPointerId(0);
            int v1 = o00.l;
            if(v == v1) {
                int v2 = motionEvent0.findPointerIndex(v1);
                float f = motionEvent0.getX(v2);
                float f1 = motionEvent0.getY(v2);
                o00.d = f;
                o00.e = f1;
                o00.i = 0.0f;
                o00.h = 0.0f;
                if(o00.m.isLongPressDragEnabled()) {
                    o00.j(z10, 2);
                }
            }
        }
    }
}

