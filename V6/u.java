package V6;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j1;
import androidx.viewpager.widget.ViewPager;

public final class u implements j1 {
    public final ViewPager a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    public u(ViewPager viewPager0) {
        super();
        this.f = false;
        this.a = viewPager0;
    }

    public final boolean a(float f, float f1) {
        ViewPager viewPager0 = this.a;
        if(viewPager0 != null && viewPager0.getAdapter() != null && viewPager0.getAdapter().getCount() > 0) {
            if(this.d <= 0) {
                int[] arr_v = new int[2];
                viewPager0.getLocationOnScreen(arr_v);
                this.b = arr_v[0];
                this.c = arr_v[1];
                this.d = viewPager0.getWidth();
                this.e = viewPager0.getHeight();
            }
            return f >= ((float)this.b) && f <= ((float)(this.b + this.d)) && (f1 >= ((float)this.c) && f1 <= ((float)(this.c + this.e)));
        }
        return false;
    }

    public boolean isContentViewTouch() {
        return this.f;
    }

    @Override  // androidx.recyclerview.widget.j1
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        try {
            ViewPager viewPager0 = this.a;
            if(motionEvent0.getAction() == 0) {
                this.f = this.a(motionEvent0.getRawX(), motionEvent0.getRawY());
            }
            if(this.f) {
                MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
                motionEvent1.offsetLocation(0.0f, ((float)(-viewPager0.getTop())));
                viewPager0.dispatchTouchEvent(motionEvent1);
                return false;
            }
        }
        catch(Exception unused_ex) {
            return motionEvent0.getAction() == 0 && (this.c > 0 && ((float)this.c) < motionEvent0.getRawY());
        }
        return motionEvent0.getAction() == 0 && (this.c > 0 && ((float)this.c) < motionEvent0.getRawY());
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
    }

    public void reset() {
        this.d = 0;
        this.e = 0;
        this.b = 0;
        this.c = 0;
    }
}

