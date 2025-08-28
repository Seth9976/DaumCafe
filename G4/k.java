package g4;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;

public final class k extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, a {
    public final PointF b;
    public final PointF c;
    public final j d;
    public final float e;
    public final GestureDetector f;
    public volatile float g;
    public g h;

    public k(Context context0, j j0, float f) {
        super();
        this.b = new PointF();
        this.c = new PointF();
        this.d = j0;
        this.e = f;
        this.f = new GestureDetector(context0, this);
        this.g = 3.141593f;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onDown(MotionEvent motionEvent0) {
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        this.b.set(f, f1);
        return true;
    }

    @Override  // g4.a
    public void onOrientationChange(float[] arr_f, float f) {
        this.g = -f;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        float f2 = (motionEvent1.getX() - this.b.x) / this.e;
        float f3 = (motionEvent1.getY() - this.b.y) / this.e;
        float f4 = motionEvent1.getX();
        float f5 = motionEvent1.getY();
        this.b.set(f4, f5);
        float f6 = (float)Math.cos(this.g);
        float f7 = (float)Math.sin(this.g);
        this.c.x -= f6 * f2 - f7 * f3;
        float f8 = f6 * f3 + f7 * f2 + this.c.y;
        this.c.y = f8;
        this.c.y = Math.max(-45.0f, Math.min(45.0f, f8));
        ((h)this.d).onScrollChange(this.c);
        return true;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent0) {
        return this.h == null ? false : ((f4.j)this.h).onSingleTapUp(motionEvent0);
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        return this.f.onTouchEvent(motionEvent0);
    }

    public void setSingleTapListener(g g0) {
        this.h = g0;
    }
}

