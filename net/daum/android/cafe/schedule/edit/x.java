package net.daum.android.cafe.schedule.edit;

import Ib.H2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;

public final class x extends Q0 {
    public List b;
    public final ScheduleEditSelectTimeZoneActivity c;

    public x(ScheduleEditSelectTimeZoneActivity scheduleEditSelectTimeZoneActivity0) {
        this.c = scheduleEditSelectTimeZoneActivity0;
        super();
        this.b = new ArrayList();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((y)z10), v);
    }

    public void onBindViewHolder(y y0, int v) {
        y0.render(((ScheduleTimeZone)this.b.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public y onCreateViewHolder(ViewGroup viewGroup0, int v) {
        H2 h20 = H2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        return new y(this.c, h20);
    }

    public void setDatas(List list0) {
        this.b = list0;
        this.notifyDataSetChanged();
    }
}

