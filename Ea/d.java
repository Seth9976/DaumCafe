package ea;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import da.b;
import net.daum.android.cafe.activity.image.adapter.viewholder.PinchImageView;

public final class d extends GestureDetector.SimpleOnGestureListener {
    public final PinchImageView b;

    public d(PinchImageView pinchImageView0) {
        this.b = pinchImageView0;
        super();
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onDoubleTap(MotionEvent motionEvent0) {
        PinchImageView pinchImageView0 = this.b;
        if(pinchImageView0.s == null || !pinchImageView0.s.isRunning()) {
            PinchImageView.a(pinchImageView0, motionEvent0.getX(), motionEvent0.getY());
        }
        return true;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        PinchImageView pinchImageView0 = this.b;
        if(pinchImageView0.i == 0 && ((pinchImageView0.s == null || !pinchImageView0.s.isRunning()) && pinchImageView0.d())) {
            pinchImageView0.b();
            e e0 = new e(pinchImageView0, f / 60.0f, f1 / 60.0f);
            pinchImageView0.t = e0;
            e0.start();
        }
        return true;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public void onLongPress(MotionEvent motionEvent0) {
        PinchImageView pinchImageView0 = this.b;
        View.OnLongClickListener view$OnLongClickListener0 = pinchImageView0.e;
        if(view$OnLongClickListener0 != null) {
            view$OnLongClickListener0.onLongClick(pinchImageView0);
        }
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        PinchImageView pinchImageView0 = this.b;
        View.OnClickListener view$OnClickListener0 = pinchImageView0.d;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(pinchImageView0);
        }
        b b0 = pinchImageView0.f;
        if(b0 != null) {
            b0.onSingleTap();
        }
        return true;
    }
}

