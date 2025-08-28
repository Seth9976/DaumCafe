package U0;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;

public final class h implements Runnable {
    public final i b;

    public h(i i0) {
        super();
        this.b = i0;
    }

    @Override
    public void run() {
        int v4;
        View view0;
        i i0 = this.b;
        int v = i0.b.getEdgeSize();
        int v1 = 3;
        int v2 = i0.a;
        DrawerLayout drawerLayout0 = i0.d;
        if(v2 == 3) {
            view0 = drawerLayout0.c(3);
            v4 = (view0 == null ? 0 : -view0.getWidth()) + v;
        }
        else {
            view0 = drawerLayout0.c(5);
            v4 = drawerLayout0.getWidth() - v;
        }
        if(view0 != null && (v2 == 3 && view0.getLeft() < v4 || v2 != 3 && view0.getLeft() > v4) && drawerLayout0.getDrawerLockMode(view0) == 0) {
            f f0 = (f)view0.getLayoutParams();
            i0.b.smoothSlideViewTo(view0, v4, view0.getTop());
            f0.b = true;
            drawerLayout0.invalidate();
            if(v2 == 3) {
                v1 = 5;
            }
            View view1 = drawerLayout0.c(v1);
            if(view1 != null) {
                drawerLayout0.closeDrawer(view1);
            }
            if(!drawerLayout0.s) {
                long v5 = SystemClock.uptimeMillis();
                MotionEvent motionEvent0 = MotionEvent.obtain(v5, v5, 3, 0.0f, 0.0f, 0);
                int v6 = drawerLayout0.getChildCount();
                for(int v3 = 0; v3 < v6; ++v3) {
                    drawerLayout0.getChildAt(v3).dispatchTouchEvent(motionEvent0);
                }
                motionEvent0.recycle();
                drawerLayout0.s = true;
            }
        }
    }
}

