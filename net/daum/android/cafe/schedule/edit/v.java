package net.daum.android.cafe.schedule.edit;

import Ib.p1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.schedule.ScheduleCategory;

public final class v extends Q0 {
    public List b;
    public final ScheduleEditSelectCategoryActivity c;

    public v(ScheduleEditSelectCategoryActivity scheduleEditSelectCategoryActivity0) {
        this.c = scheduleEditSelectCategoryActivity0;
        super();
        this.b = new ArrayList();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((u)z10), v);
    }

    public void onBindViewHolder(u u0, int v) {
        u0.render(((ScheduleCategory)this.b.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public u onCreateViewHolder(ViewGroup viewGroup0, int v) {
        p1 p10 = p1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        return new u(this.c, p10);
    }

    public void setDatas(List list0) {
        this.b = list0;
        this.notifyDataSetChanged();
    }
}

