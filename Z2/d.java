package Z2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import com.futuremind.fastscroll.FastScroller;
import java.util.ArrayList;
import java.util.Iterator;

public final class d extends k1 {
    public final FastScroller a;
    public final ArrayList b;
    public int c;

    public d(FastScroller fastScroller0) {
        super();
        this.b = new ArrayList();
        this.c = 0;
        this.a = fastScroller0;
    }

    public final void a(RecyclerView recyclerView0) {
        int v2;
        int v1;
        int v;
        FastScroller fastScroller0 = this.a;
        if(fastScroller0.isVertical()) {
            v = recyclerView0.computeVerticalScrollOffset();
            v1 = recyclerView0.computeVerticalScrollExtent();
            v2 = recyclerView0.computeVerticalScrollRange();
        }
        else {
            v = recyclerView0.computeHorizontalScrollOffset();
            v1 = recyclerView0.computeHorizontalScrollExtent();
            v2 = recyclerView0.computeHorizontalScrollRange();
        }
        float f = ((float)v) / ((float)(v2 - v1));
        fastScroller0.setScrollerPosition(f);
        this.notifyListeners(f);
    }

    public void addScrollerListener(c c0) {
        this.b.add(c0);
    }

    public void notifyListeners(float f) {
        Iterator iterator0 = this.b.iterator();
        if(!iterator0.hasNext()) {
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrollStateChanged(RecyclerView recyclerView0, int v) {
        super.onScrollStateChanged(recyclerView0, v);
        FastScroller fastScroller0 = this.a;
        if(v == 0 && this.c != 0) {
            fastScroller0.getViewProvider().onScrollFinished();
        }
        else if(v != 0 && this.c == 0) {
            fastScroller0.getViewProvider().onScrollStarted();
        }
        this.c = v;
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        if(this.a.e != null && !this.a.m && this.a.c.getChildCount() > 0) {
            this.a(recyclerView0);
        }
    }
}

