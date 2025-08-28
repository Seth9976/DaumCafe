package Xa;

import Ib.t2;
import Ya.a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class n extends Q0 implements a {
    public static final int $stable = 8;
    public List b;
    public int c;

    public n() {
        super();
        this.b = h0.emptyList();
        this.c = -1;
    }

    public static final int access$getSelectedPosition$p(n n0) {
        return n0.c;
    }

    public Integer getData(int v) {
        return (Integer)this.b.get(v);
    }

    @Override  // Ya.a
    public Object getData(int v) {
        return this.getData(v);
    }

    @Override  // Ya.a
    public int getHeaderCount() {
        return 0;
    }

    @Override  // androidx.recyclerview.widget.Q0, Ya.a
    public int getItemCount() {
        return this.b.size();
    }

    public final int getSelectedPosition() {
        return this.c;
    }

    public final int getSelectedValue() {
        return (int)this.getData(this.getSelectedPosition());
    }

    @Override  // Ya.a
    public boolean isFiltered() {
        return false;
    }

    @Override  // Ya.a
    public boolean isNextItemSameType(int v) {
        return false;
    }

    @Override  // Ya.a
    public boolean isPrevItemSameType(int v) {
        return false;
    }

    public void onBindViewHolder(m m0, int v) {
        A.checkNotNullParameter(m0, "holder");
        m0.render(v, this);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((m)z10), v);
    }

    public m onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        t2 t20 = t2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(t20, "inflate(...)");
        return new m(this, t20);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public final void setData(List list0) {
        A.checkNotNullParameter(list0, "data");
        this.b = list0;
    }

    public final void setSelectedPosition(int v) {
        this.c = v;
    }
}

