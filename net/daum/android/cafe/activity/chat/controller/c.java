package net.daum.android.cafe.activity.chat.controller;

import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;

public final class c implements AbsListView.OnScrollListener {
    public final g b;

    public c(g g0) {
        super();
        this.b = g0;
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScrollStateChanged(AbsListView absListView0, int v) {
        g g0 = this.b;
        if(v == 0) {
            if(g0.e != null && g0.e.getLastVisiblePosition() >= g0.e.getCount() - 1) {
                g0.c(2);
                return;
            }
            if(g0.e == null || g0.e.getFirstVisiblePosition() != 0) {
                g0.c(0);
            }
        }
        else {
            if(v == 2) {
                g0.c(0);
                return;
            }
            if(v == 1 && (g0.d != null && g0.d.getVisibility() == 0)) {
                g0.b(false);
            }
        }
    }
}

