package ta;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.PopularPagerRecyclerView;

public final class k extends r1 {
    public int a;
    public int b;
    public int c;
    public final PopularPagerRecyclerView d;

    public k(PopularPagerRecyclerView popularPagerRecyclerView0) {
        this.d = popularPagerRecyclerView0;
        super();
        this.a = -1;
    }

    @Override  // androidx.recyclerview.widget.r1
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(recyclerView0, "rv");
        A.checkNotNullParameter(motionEvent0, "e");
        int v = motionEvent0.getActionMasked();
        PopularPagerRecyclerView popularPagerRecyclerView0 = this.d;
        switch(v) {
            case 0: {
                this.a = motionEvent0.getPointerId(0);
                this.b = (int)(motionEvent0.getX() + 0.5f);
                this.c = (int)(motionEvent0.getY() + 0.5f);
                popularPagerRecyclerView0.getParent().requestDisallowInterceptTouchEvent(PopularPagerRecyclerView.access$isDisallowInterceptTouchEvent(popularPagerRecyclerView0));
                return false;
            }
            case 2: {
                int v1 = motionEvent0.findPointerIndex(this.a);
                if(v1 >= 0 && popularPagerRecyclerView0.getScrollState() != 1) {
                    float f = motionEvent0.getX(v1);
                    if(Math.abs(((int)(motionEvent0.getY(v1) + 0.5f)) - this.c) * 2 > Math.abs(((int)(f + 0.5f)) - this.b)) {
                        popularPagerRecyclerView0.getParent().requestDisallowInterceptTouchEvent(false);
                        return false;
                    }
                }
                return false;
            }
            case 1: 
            case 3: {
                popularPagerRecyclerView0.getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            default: {
                return false;
            }
        }
    }
}

