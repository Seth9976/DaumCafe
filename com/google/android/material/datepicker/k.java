package com.google.android.material.datepicker;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.v1;

public final class k extends a1 {
    public final MaterialCalendar a;

    public k(MaterialCalendar materialCalendar0) {
        this.a = materialCalendar0;
        super();
        G.d(null);
        G.d(null);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void onDraw(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        if(recyclerView0.getAdapter() instanceof I && recyclerView0.getLayoutManager() instanceof GridLayoutManager) {
            I i0 = (I)recyclerView0.getAdapter();
            GridLayoutManager gridLayoutManager0 = (GridLayoutManager)recyclerView0.getLayoutManager();
            this.a.getClass();
            throw null;
        }
    }
}

