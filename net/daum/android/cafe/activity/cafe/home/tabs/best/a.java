package net.daum.android.cafe.activity.cafe.home.tabs.best;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import kotlin.jvm.internal.A;

public final class a implements Runnable {
    public final int b;
    public final RecyclerView c;
    public final int d;

    public a(RecyclerView recyclerView0, int v, int v1) {
        this.b = v1;
        this.c = recyclerView0;
        this.d = v;
        super();
    }

    @Override
    public final void run() {
        int v = this.d;
        RecyclerView recyclerView0 = this.c;
        switch(this.b) {
            case 0: {
                f1 f11 = recyclerView0.getLayoutManager();
                A.checkNotNull(f11, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if(((LinearLayoutManager)f11).findLastVisibleItemPosition() == v && ((LinearLayoutManager)f11).findLastCompletelyVisibleItemPosition() != v) {
                    recyclerView0.scrollToPosition(v);
                }
                return;
            }
            case 1: {
                f1 f12 = recyclerView0.getLayoutManager();
                A.checkNotNull(f12, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if(((LinearLayoutManager)f12).findLastVisibleItemPosition() == v && ((LinearLayoutManager)f12).findLastCompletelyVisibleItemPosition() != v) {
                    recyclerView0.scrollToPosition(v);
                }
                return;
            }
            case 2: {
                f1 f13 = recyclerView0.getLayoutManager();
                A.checkNotNull(f13, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if(((LinearLayoutManager)f13).findLastVisibleItemPosition() == v && ((LinearLayoutManager)f13).findLastCompletelyVisibleItemPosition() != v) {
                    recyclerView0.scrollToPosition(v);
                }
                return;
            }
            default: {
                f1 f10 = recyclerView0.getLayoutManager();
                A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if(((LinearLayoutManager)f10).findLastVisibleItemPosition() == v && ((LinearLayoutManager)f10).findLastCompletelyVisibleItemPosition() != v) {
                    recyclerView0.scrollToPosition(v);
                }
            }
        }
    }
}

