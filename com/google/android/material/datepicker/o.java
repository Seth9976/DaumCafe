package com.google.android.material.datepicker;

import android.view.View.OnClickListener;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

public final class o implements View.OnClickListener {
    public final A b;
    public final MaterialCalendar c;

    public o(MaterialCalendar materialCalendar0, A a0) {
        super();
        this.c = materialCalendar0;
        this.b = a0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        MaterialCalendar materialCalendar0 = this.c;
        int v = ((LinearLayoutManager)materialCalendar0.j.getLayoutManager()).findFirstVisibleItemPosition();
        if(v + 1 < materialCalendar0.j.getAdapter().getItemCount()) {
            Calendar calendar0 = G.b(this.b.b.b.b);
            calendar0.add(2, v + 1);
            materialCalendar0.f(new Month(calendar0));
        }
    }
}

