package net.daum.android.cafe.activity.search.suggest;

import Ib.G2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z1;
import java.util.List;

public final class l extends Q0 {
    public List b;
    public String c;
    public g d;

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return v == 0 ? HolderType.Header.getViewType() : HolderType.Item.getViewType();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        super.onAttachedToRecyclerView(recyclerView0);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        ((k)z10).render((this.b.size() == 0 ? null : ((String)this.b.get(v))));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return new k(this, G2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false));
    }
}

