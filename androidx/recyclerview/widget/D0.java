package androidx.recyclerview.widget;

import android.graphics.Rect;
import androidx.core.view.G0;

public final class d0 implements Runnable {
    public final o0 b;

    public d0(o0 o00) {
        super();
        this.b = o00;
    }

    @Override
    public void run() {
        int v11;
        int v6;
        int v3;
        o0 o00 = this.b;
        if(o00.c != null) {
            long v = System.currentTimeMillis();
            long v1 = o00.B == 0x8000000000000000L ? 0L : v - o00.B;
            f1 f10 = o00.r.getLayoutManager();
            if(o00.A == null) {
                o00.A = new Rect();
            }
            f10.calculateItemDecorationsForChild(o00.c.itemView, o00.A);
            if(f10.canScrollHorizontally()) {
                int v2 = (int)(o00.j + o00.h);
                v3 = v2 - o00.A.left - o00.r.getPaddingLeft();
                float f = o00.h;
                if(f >= 0.0f || v3 >= 0) {
                    if(f > 0.0f) {
                        v3 = o00.c.itemView.getWidth() + v2 + o00.A.right - (o00.r.getWidth() - o00.r.getPaddingRight());
                        if(v3 <= 0) {
                            v3 = 0;
                        }
                    }
                    else {
                        v3 = 0;
                    }
                }
            }
            else {
                v3 = 0;
            }
            if(f10.canScrollVertically()) {
                int v4 = (int)(o00.k + o00.i);
                int v5 = v4 - o00.A.top - o00.r.getPaddingTop();
                float f1 = o00.i;
                if(f1 < 0.0f && v5 < 0) {
                    v6 = v5;
                }
                else if(f1 > 0.0f) {
                    v5 = o00.c.itemView.getHeight() + v4 + o00.A.bottom - (o00.r.getHeight() - o00.r.getPaddingBottom());
                    v6 = v5 > 0 ? v5 : 0;
                }
                else {
                    v6 = 0;
                }
            }
            else {
                v6 = 0;
            }
            if(v3 != 0) {
                RecyclerView recyclerView0 = o00.r;
                int v7 = o00.c.itemView.getWidth();
                int v8 = o00.r.getWidth();
                v3 = o00.m.interpolateOutOfBoundsScroll(recyclerView0, v7, v3, v8, v1);
            }
            if(v6 == 0) {
                v11 = v3;
            }
            else {
                RecyclerView recyclerView1 = o00.r;
                int v9 = o00.c.itemView.getHeight();
                int v10 = o00.r.getHeight();
                v11 = v3;
                v6 = o00.m.interpolateOutOfBoundsScroll(recyclerView1, v9, v6, v10, v1);
            }
            if(v11 == 0 && v6 == 0) {
                o00.B = 0x8000000000000000L;
                return;
            }
            if(o00.B == 0x8000000000000000L) {
                o00.B = v;
            }
            o00.r.scrollBy(v11, v6);
            z1 z10 = o00.c;
            if(z10 != null) {
                o00.h(z10);
            }
            o00.r.removeCallbacks(o00.s);
            G0.postOnAnimation(o00.r, this);
        }
    }
}

