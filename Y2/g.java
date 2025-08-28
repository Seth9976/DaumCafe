package Y2;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import com.daimajia.swipe.SwipeLayout;

public final class g extends GestureDetector.SimpleOnGestureListener {
    public final SwipeLayout b;

    public g(SwipeLayout swipeLayout0) {
        this.b = swipeLayout0;
        super();
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onDoubleTap(MotionEvent motionEvent0) {
        this.b.getClass();
        return true;
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent0) {
        SwipeLayout swipeLayout0 = this.b;
        if(swipeLayout0.o && swipeLayout0.g(motionEvent0)) {
            swipeLayout0.close();
        }
        return super.onSingleTapUp(motionEvent0);
    }
}

