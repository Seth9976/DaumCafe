package s5;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;

public final class s {
    public l a;

    public s(SwipeDismissBehavior swipeDismissBehavior0) {
        super();
        swipeDismissBehavior0.setStartAlphaSwipeDistance(0.1f);
        swipeDismissBehavior0.setEndAlphaSwipeDistance(0.6f);
        swipeDismissBehavior0.setSwipeDirection(0);
    }

    public boolean canSwipeDismissView(View view0) {
        return view0 instanceof u;
    }

    public void onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        switch(motionEvent0.getActionMasked()) {
            case 0: {
                if(coordinatorLayout0.isPointInChildBounds(view0, ((int)motionEvent0.getX()), ((int)motionEvent0.getY()))) {
                    C.b().pauseTimeout(this.a);
                }
                return;
            }
            case 1: 
            case 3: {
                C.b().restoreTimeoutIfPaused(this.a);
            }
        }
    }

    public void setBaseTransientBottomBar(v v0) {
        this.a = v0.z;
    }
}

