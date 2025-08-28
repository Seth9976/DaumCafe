package net.daum.android.cafe.activity.notice.chat;

import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.j1;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;

public final class m extends k1 implements j1 {
    public final c a;
    public int b;
    public float c;

    public m(c c0) {
        A.checkNotNullParameter(c0, "loadMoreListener");
        super();
        this.a = c0;
        this.b = -1;
        this.c = -1.0f;
    }

    public final boolean a(RecyclerView recyclerView0, int v) {
        f1 f10 = recyclerView0.getLayoutManager();
        if(f10 instanceof LinearLayoutManager && v > 0 && ((LinearLayoutManager)f10).getItemCount() - ((LinearLayoutManager)f10).findLastVisibleItemPosition() <= 1) {
            ((o)this.a).onLoadMore();
            return true;
        }
        return false;
    }

    @Override  // androidx.recyclerview.widget.j1
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(recyclerView0, "rv");
        A.checkNotNullParameter(motionEvent0, "event");
        switch(motionEvent0.getAction()) {
            case 0: {
                this.b = motionEvent0.getPointerId(0);
                this.c = motionEvent0.getY(0);
                return false;
            }
            case 1: {
                this.b = -1;
                this.c = -1.0f;
                return false;
            }
            case 2: {
                if(this.b >= 0 && (this.c >= 0.0f && this.a(recyclerView0, ((int)(this.c - motionEvent0.getY(motionEvent0.findPointerIndex(this.b))))))) {
                    this.b = -1;
                    this.c = -1.0f;
                    return false;
                }
                return false;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        if(recyclerView0.getScrollState() == 2) {
            this.a(recyclerView0, v1);
        }
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(recyclerView0, "rv");
        A.checkNotNullParameter(motionEvent0, "e");
    }
}

