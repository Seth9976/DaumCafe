package net.daum.android.cafe.schedule.detail.List;

import Ib.Q2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.daum.android.cafe.model.schedule.ScheduleData;

public final class b extends Ld.b {
    public List b;
    public ZonedDateTime c;
    public ZonedDateTime d;
    public boolean e;
    public long f;
    public final a g;

    public b(a a0) {
        super();
        this.b = new ArrayList();
        this.f = -1L;
        this.g = a0;
    }

    @Override  // Ld.b
    public final void bindHolder(Object object0, int v) {
        if(((Supplier)object0) instanceof h) {
            ZonedDateTime zonedDateTime0 = this.d;
            ZonedDateTime zonedDateTime1 = this.c;
            Object object1 = this.b.get(v);
            boolean z = this.e;
            boolean z1 = this.f != -1L && ((long)v) == this.f;
            if(z1) {
                this.f = -1L;
            }
            ((h)(((Supplier)object0))).render(zonedDateTime0, zonedDateTime1, ((ScheduleData)object1), z, z1);
        }
    }

    @Override  // Ld.b
    public final Object createHolder(ViewGroup viewGroup0, int v) {
        return new h(Q2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false), this.g);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size();
    }

    @Override  // Ld.b
    public final View getView(ViewGroup viewGroup0, int v, Object object0) {
        return (View)((Supplier)object0).get();
    }

    public int removeItem(ScheduleData scheduleData0) {
        int v = this.b.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((ScheduleData)this.b.get(v1)).getScheduleId() == scheduleData0.getScheduleId()) {
                this.b.remove(v1);
                this.notifyItemRemoved(v1);
                return this.b.size();
            }
        }
        return this.b.size();
    }

    public void setData(ZonedDateTime zonedDateTime0, ZonedDateTime zonedDateTime1, List list0, boolean z) {
        this.d = zonedDateTime0;
        this.c = zonedDateTime1;
        this.b = list0;
        this.e = z;
    }

    public void setTargetItemPositon(long v) {
        this.f = v;
    }
}

