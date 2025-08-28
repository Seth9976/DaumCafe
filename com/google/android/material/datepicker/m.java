package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

public final class m extends k1 {
    public final A a;
    public final MaterialButton b;
    public final MaterialCalendar c;

    public m(MaterialCalendar materialCalendar0, A a0, MaterialButton materialButton0) {
        this.c = materialCalendar0;
        this.a = a0;
        this.b = materialButton0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrollStateChanged(RecyclerView recyclerView0, int v) {
        if(v == 0) {
            recyclerView0.announceForAccessibility(this.b.getText());
        }
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        int v2 = v >= 0 ? ((LinearLayoutManager)this.c.j.getLayoutManager()).findLastVisibleItemPosition() : ((LinearLayoutManager)this.c.j.getLayoutManager()).findFirstVisibleItemPosition();
        Calendar calendar0 = G.b(this.a.b.b.b);
        calendar0.add(2, v2);
        this.c.f = new Month(calendar0);
        Calendar calendar1 = G.b(this.a.b.b.b);
        calendar1.add(2, v2);
        String s = new Month(calendar1).c();
        this.b.setText(s);
    }
}

